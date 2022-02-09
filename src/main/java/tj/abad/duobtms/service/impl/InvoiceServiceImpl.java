package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.*;
import tj.abad.duobtms.database.repository.CargoInvoiceRepository;
import tj.abad.duobtms.database.repository.ExchangeRepository;
import tj.abad.duobtms.database.repository.InvoiceRepository;
import tj.abad.duobtms.database.repository.RoadRepository;
import tj.abad.duobtms.request.CreateInvoiceRequest;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.UpdateCargoInvoiceRequest;
import tj.abad.duobtms.request.UpdateInvoiceRequest;
import tj.abad.duobtms.response.InvoiceProjection;
import tj.abad.duobtms.response.RoadForInvoiceProjection;
import tj.abad.duobtms.service.InvoiceService;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class InvoiceServiceImpl implements InvoiceService {
    private final InvoiceRepository invoiceRepository;
    private final CargoInvoiceRepository cargoInvoiceRepository;
    private final RoadRepository roadRepository;
    private final ExchangeRepository exchangeRepository;

    private Invoice createInvoiceEntity(Road road, List<CargoInvoice> cargoInvoices, CreateInvoiceRequest invoiceRequest) {
        var invoiceBuilder = Invoice.invoiceBuilder();
        var currency = exchangeRepository.getByUnit(MoneyUnit.TJS);
        double quantity = cargoInvoices.stream().mapToDouble(CargoInvoice::getQuantity).sum();
        double weight = cargoInvoices.stream().mapToDouble(CargoInvoice::getWeight).sum();
        double totalPrice = cargoInvoices.stream().mapToDouble(CargoInvoice::getTotalPrice).sum();
        double ccPrice = cargoInvoices.stream().mapToDouble(CargoInvoice::getCcPrice).sum();


        invoiceBuilder.road(road);
        invoiceBuilder.provider(invoiceRequest.getProvider());
        invoiceBuilder.receiver(invoiceRequest.getReceiver());
        invoiceBuilder.percent(invoiceRequest.getPercent());
        invoiceBuilder.number(invoiceRequest.getNumber());
        invoiceBuilder.currency(currency.getCurrency());
        invoiceBuilder.description(invoiceRequest.getDescription());
        if (road.getTruck() != null)
            invoiceBuilder.truckNumber(road.getTruck().getNumber());
        if (road.getTruck() != null && road.getTruck().getTrailer() != null)
            invoiceBuilder.trailerNumber(road.getTruck().getTrailer().getNumber());
        if (road.isPrivateTruck())
            invoiceBuilder.trailerNumber(road.getDescription());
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
            var quantity = incomeCargo.getTotalWeight() / customCode.getKgPerPlace();
            var price = (incomeCargo.getTotalWeight() / 1000) * (customCode.getPrice() / quantity) * (invoiceRequest.getPercent() / 100);
            var totalPrice = price * quantity;
            cargoInvoiceBuilder.customCode(customCode);
            cargoInvoiceBuilder.weight(incomeCargo.getTotalWeight());
            cargoInvoiceBuilder.quantity(quantity);
            cargoInvoiceBuilder.price(price);
            cargoInvoiceBuilder.totalPrice(price * quantity);
            cargoInvoiceBuilder.ccPrice(totalPrice * (customCode.getBaseRate() + 18));

            cargoInvoiceList.add(cargoInvoiceBuilder.build());
        });
        return cargoInvoiceList;
    }

    private Invoice updateInvoiceEntity(Invoice invoice, UpdateInvoiceRequest invoiceRequest) {
        invoice.setProvider(invoiceRequest.getProvider());
        invoice.setReceiver(invoiceRequest.getReceiver());
        invoice.setPercent(invoiceRequest.getPercent());
        invoice.setNumber(invoiceRequest.getNumber());
        invoice.setTotalTjs(invoiceRequest.getTotalTjs());
        invoice.setTotalUsd(invoiceRequest.getTotalUsd());
        invoice.setQuantity(invoiceRequest.getQuantity());
        invoice.setWeight(invoiceRequest.getWeight());
        invoice.setCcPriceTjs(invoiceRequest.getCcPriceTjs());
        invoice.setCcPriceUsd(invoiceRequest.getCcPriceUsd());
        invoice.setDescription(invoiceRequest.getDescription());
        return invoice;
    }

    private CargoInvoice updateCargoInvoice(CargoInvoice cargoInvoice, UpdateCargoInvoiceRequest cargoInvoiceRequest) {
        cargoInvoice.setQuantity(cargoInvoiceRequest.getQuantity());
        cargoInvoice.setWeight(cargoInvoiceRequest.getWeight());
        cargoInvoice.setPrice(cargoInvoiceRequest.getPrice());
        cargoInvoice.setTotalPrice(cargoInvoiceRequest.getTotalPrice());
        cargoInvoice.setCcPrice(cargoInvoiceRequest.getCcPrice());
        return cargoInvoice;
    }

    @Override
    public InvoiceProjection create(CreateInvoiceRequest invoiceRequest) {
        Road road = roadRepository.getById(invoiceRequest.getRoadId());
        var cargoInvoiceEntities = createCargoInvoiceEntity(road, invoiceRequest);
        var invoiceEntity = invoiceRepository.save(createInvoiceEntity(road, cargoInvoiceEntities, invoiceRequest));
        cargoInvoiceEntities.forEach(e -> e.setInvoice(invoiceEntity));
        cargoInvoiceRepository.saveAll(cargoInvoiceEntities);
        return invoiceRepository.getInvoice(invoiceEntity.getId());
    }

    @Override
    public InvoiceProjection copy(Long invoiceId) {
        var invoice = invoiceRepository.getById(invoiceId);
        invoice.setId(null);
        invoice.setCopy(true);
        var newInvoice = invoiceRepository.save(invoice);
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

    @Override
    public void getById() {

    }

    @Override
    public Page<InvoiceProjection> getAll(GetAllRequestParams requestParams) {
        return invoiceRepository.findAllByCreatedDateBetween(requestParams.parsedFrom(), requestParams.parsedTo(), requestParams.page());
    }

    @Override
    public List<RoadForInvoiceProjection> getAllRoadsWithoutInvoice() {
        return roadRepository.findAllWithoutInvoice(RoadStatus.ACTIVE);
    }
}
