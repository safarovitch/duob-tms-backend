package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.*;
import tj.abad.duobtms.database.repository.*;
import tj.abad.duobtms.request.CreateInvoiceRequest;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.UpdateCargoInvoiceRequest;
import tj.abad.duobtms.request.UpdateInvoiceRequest;
import tj.abad.duobtms.response.InvoicePersonProjection;
import tj.abad.duobtms.response.InvoiceProjection;
import tj.abad.duobtms.response.RoadForInvoiceProjection;
import tj.abad.duobtms.service.InvoiceService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class InvoiceServiceImpl implements InvoiceService {
    private final InvoiceRepository invoiceRepository;
    private final CargoInvoiceRepository cargoInvoiceRepository;
    private final RoadRepository roadRepository;
    private final ExchangeRepository exchangeRepository;
    private final CustomCodeRepository customCodeRepository;
    private final InvoicePersonRepository invoicePersonRepository;

    @Override
    public InvoiceProjection create(CreateInvoiceRequest invoiceRequest) {
        var road = roadRepository.getById(invoiceRequest.getRoadId());
        var cargoInvoiceEntities = createCargoInvoiceEntity(road, invoiceRequest);
        var invoiceEntity = invoiceRepository.save(createInvoiceEntity(road, cargoInvoiceEntities, invoiceRequest));
        cargoInvoiceEntities.forEach(e -> e.setInvoice(invoiceEntity));
        cargoInvoiceRepository.saveAll(cargoInvoiceEntities);
        return invoiceRepository.getInvoice(invoiceEntity.getId());
    }

    @Override
    public InvoiceProjection copy(Long invoiceId) {
        var invoice = invoiceRepository.getById(invoiceId);
        var newInvoice = invoiceRepository.save(copyEntity(invoice));
        var cargoEntities = invoice.getCargoInvoices();
        cargoEntities.forEach(e -> {
            var ci = copyCargoInvoiceEntity(e);
            ci.setInvoice(newInvoice);
            cargoInvoiceRepository.save(ci);
        });
        return invoiceRepository.getInvoice(newInvoice.getId());
    }

    @Override
    public InvoiceProjection update(UpdateInvoiceRequest invoiceRequest) {
        var invoice = invoiceRepository.getById(invoiceRequest.getId());
        invoiceRepository.save(updateInvoiceEntity(invoice, invoiceRequest));
        invoiceRequest.getCargoInvoiceRequestList().forEach(e -> {
            var cargoInvoice = cargoInvoiceRepository.getById(e.getId());
            cargoInvoiceRepository.save(updateCargoInvoice(cargoInvoice, e));
        });
        return invoiceRepository.getInvoice(invoice.getId());
    }

    public InvoiceProjection getById(Long id) {
        return invoiceRepository.getInvoice(id);
    }

    @Override
    public Optional<Invoice> findById(Long id) {
        return invoiceRepository.findById(id);
    }

    @Override
    public Page<InvoiceProjection> getAll(GetAllRequestParams requestParams) {
        return invoiceRepository.findAllByCreatedDateBetweenOrderByRoadAscUpdatedDateAscCopyAsc(requestParams.parsedFrom(), requestParams.parsedTo(), requestParams.page());
    }

    @Override
    public List<RoadForInvoiceProjection> getAllRoadsWithoutInvoice() {
        return roadRepository.findAllWithoutInvoice(RoadStatus.ACTIVE);
    }

    @Override
    public Page<InvoicePerson> getAllPersons(GetAllRequestParams requestParams) {
        if (requestParams.getType() != null) {
            return invoicePersonRepository.findAll((Specification<InvoicePerson>) (root, query, criteriaBuilder) ->
                    criteriaBuilder.equal(root.get(InvoicePerson_.TYPE), InvoicePersonType.valueOf(requestParams.getType())), requestParams.page());
        } else return invoicePersonRepository.findAll(requestParams.page());
    }

    @Override
    public List<InvoicePersonProjection> findAllForOption() {
        return invoicePersonRepository.findAllBy();
    }

    @Override
    public void createPerson(InvoicePerson person) {
        invoicePersonRepository.save(person);
    }

    @Override
    public void deletePerson(Long id) {
        invoicePersonRepository.deleteById(id);
    }

    private Invoice copyEntity(Invoice oldEntity) {
        var invoiceBuilder = Invoice.invoiceBuilder();
        invoiceBuilder.trailerNumber(oldEntity.getTrailerNumber());
        invoiceBuilder.road(oldEntity.getRoad());
        invoiceBuilder.ccPriceTjs(oldEntity.getCcPriceTjs());
        invoiceBuilder.ccPriceUsd(oldEntity.getCcPriceUsd());
        invoiceBuilder.weight(oldEntity.getWeight());
        invoiceBuilder.totalTjs(oldEntity.getTotalTjs());
        invoiceBuilder.totalUsd(oldEntity.getTotalUsd());
        invoiceBuilder.truckNumber(oldEntity.getTruckNumber());
        invoiceBuilder.description(oldEntity.getDescription());
        invoiceBuilder.currency(oldEntity.getCurrency());
        invoiceBuilder.number(oldEntity.getNumber());
        invoiceBuilder.percent(oldEntity.getPercent());
        invoiceBuilder.receiver(oldEntity.getReceiver());
        invoiceBuilder.provider(oldEntity.getProvider());
        invoiceBuilder.copy(true);
        invoiceBuilder.quantity(oldEntity.getQuantity());
        return invoiceBuilder.build();
    }

    private CargoInvoice copyCargoInvoiceEntity(CargoInvoice oldEntity) {
        var cargoInvoiceBuilder = CargoInvoice.cargoInvoiceBuilder();
        cargoInvoiceBuilder.ccPrice(oldEntity.getCcPrice());
        cargoInvoiceBuilder.totalPrice(oldEntity.getTotalPrice());
        cargoInvoiceBuilder.price(oldEntity.getPrice());
        cargoInvoiceBuilder.quantity(oldEntity.getQuantity());
        cargoInvoiceBuilder.weight(oldEntity.getWeight());
        cargoInvoiceBuilder.customCode(oldEntity.getCustomCode());
        return cargoInvoiceBuilder.build();
    }


    private Invoice createInvoiceEntity(Road road, List<CargoInvoice> cargoInvoices, CreateInvoiceRequest invoiceRequest) {
        var invoiceBuilder = Invoice.invoiceBuilder();
        var currency = exchangeRepository.getByUnit(MoneyUnit.TJS);
        double quantity = cargoInvoices.stream().mapToDouble(CargoInvoice::getQuantity).sum();
        double weight = cargoInvoices.stream().mapToDouble(CargoInvoice::getWeight).sum();
        double totalPrice = cargoInvoices.stream().mapToDouble(CargoInvoice::getTotalPrice).sum();
        double ccPrice = cargoInvoices.stream().mapToDouble(CargoInvoice::getCcPrice).sum();


        invoiceBuilder.road(road);
        invoiceBuilder.provider(invoicePersonRepository.getById(invoiceRequest.getProviderId()));
        invoiceBuilder.receiver(invoicePersonRepository.getById(invoiceRequest.getReceiverId()));
        invoiceBuilder.percent(invoiceRequest.getPercent());
        invoiceBuilder.number(invoiceRequest.getNumber());
        invoiceBuilder.currency(currency.getCurrency());
        invoiceBuilder.description(invoiceRequest.getDescription());
        if (road.getTruck() != null)
            invoiceBuilder.truckNumber(road.getTruck().getNumber());
        if (road.getTruck() != null && road.getTruck().getTrailer() != null)
            invoiceBuilder.trailerNumber(road.getTruck().getTrailer().getNumber());
        if (road.isPrivateTruck())
            invoiceBuilder.trailerNumber(road.getContainerNumber());
        invoiceBuilder.totalUsd(totalPrice);
        invoiceBuilder.totalTjs(totalPrice * currency.getCurrency());
        invoiceBuilder.quantity(quantity);
        invoiceBuilder.weight(weight);
        invoiceBuilder.ccPriceUsd(ccPrice);
        invoiceBuilder.ccPriceTjs(ccPrice * currency.getCurrency());
        return invoiceBuilder.build();
    }

    private List<CargoInvoice> createCargoInvoiceEntity(Road road, CreateInvoiceRequest invoiceRequest) {
        List<CargoInvoice> cargoInvoiceList = new ArrayList<>(List.of());
        road.getCargo().forEach(e -> {
            var cargoInvoiceBuilder = CargoInvoice.cargoInvoiceBuilder();
            var incomeCargo = e.getIncomeCargo();
            var customCode = incomeCargo.getCustomCode();

            var quantity = BigDecimal.valueOf(incomeCargo.getTotalWeight() / customCode.getKgPerPlace())
                    .setScale(0, RoundingMode.CEILING).doubleValue();

            var price = (incomeCargo.getTotalWeight() / 1000) * (customCode.getPrice() / quantity) * (invoiceRequest.getPercent() / 100);
            var totalPrice = price * quantity;
            cargoInvoiceBuilder.customCode(customCode);
            cargoInvoiceBuilder.weight(incomeCargo.getTotalWeight());
            cargoInvoiceBuilder.quantity(quantity);
            cargoInvoiceBuilder.price(price);
            cargoInvoiceBuilder.totalPrice(price * quantity);
            cargoInvoiceBuilder.ccPrice(totalPrice * (customCode.getBaseRate() + 18) / 100);

            cargoInvoiceList.add(cargoInvoiceBuilder.build());
        });

        return new ArrayList<>(cargoInvoiceList.parallelStream()
                .collect(Collectors.toMap(
                        e -> e.getCustomCode(),
                        Function.identity(),
                        (e1, e2) -> CargoInvoice.cargoInvoiceBuilder()
                                .customCode(e1.getCustomCode())
                                .price(e1.getPrice())
                                .weight(e1.getWeight() + e2.getWeight())
                                .quantity(e1.getQuantity() + e2.getQuantity())
                                .totalPrice(e1.getTotalPrice() + e2.getTotalPrice())
                                .ccPrice(e1.getCcPrice() + e2.getCcPrice()).build()
                )).values());

    }

    private Invoice updateInvoiceEntity(Invoice invoice, UpdateInvoiceRequest invoiceRequest) {
        invoice.setProvider(invoicePersonRepository.getById(invoiceRequest.getProviderId()));
        invoice.setReceiver(invoicePersonRepository.getById(invoiceRequest.getReceiverId()));
        invoice.setPercent(invoiceRequest.getPercent());
        invoice.setNumber(invoiceRequest.getNumber());
        invoice.setCurrency(invoiceRequest.getCurrency());
        invoice.setTotalTjs(invoiceRequest.getTotalTjs());
        invoice.setTotalUsd(invoiceRequest.getTotalUsd());
        invoice.setQuantity(invoiceRequest.getQuantity());
        invoice.setWeight(invoiceRequest.getWeight());
        invoice.setCcPriceTjs(invoiceRequest.getCcPriceTjs());
        invoice.setCcPriceUsd(invoiceRequest.getCcPriceUsd());
        invoice.setDescription(invoiceRequest.getDescription());
        invoice.setTruckNumber(invoiceRequest.getTruckNumber());
        invoice.setTrailerNumber(invoiceRequest.getTrailerNumber());
        return invoice;
    }

    private CargoInvoice updateCargoInvoice(CargoInvoice cargoInvoice, UpdateCargoInvoiceRequest cargoInvoiceRequest) {
        cargoInvoice.setQuantity(cargoInvoiceRequest.getQuantity());
        cargoInvoice.setWeight(cargoInvoiceRequest.getWeight());
        cargoInvoice.setCustomCode(customCodeRepository.getById(cargoInvoiceRequest.getCustomCodeId()));
        cargoInvoice.setPrice(cargoInvoiceRequest.getPrice());
        cargoInvoice.setTotalPrice(cargoInvoiceRequest.getTotalPrice());
        cargoInvoice.setCcPrice(cargoInvoiceRequest.getCcPrice());
        return cargoInvoice;
    }

}
