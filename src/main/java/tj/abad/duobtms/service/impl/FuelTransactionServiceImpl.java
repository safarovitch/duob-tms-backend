package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.User;
import tj.abad.duobtms.database.repository.FuelTransactionRepository;
import tj.abad.duobtms.database.repository.TruckRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.database.specification.FuelTransactionSpecification;
import tj.abad.duobtms.exception.BalanceNotEnoughException;
import tj.abad.duobtms.mapper.FuelTransactionMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.RequestIncomeFuel;
import tj.abad.duobtms.request.RequestOutcomeFuel;
import tj.abad.duobtms.request.RequestTransfusionFuel;
import tj.abad.duobtms.response.FuelBalanceResponse;
import tj.abad.duobtms.response.FuelTransactionResponse;
import tj.abad.duobtms.service.FuelTransactionService;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
@Transactional
public class FuelTransactionServiceImpl implements FuelTransactionService {

    private final FuelTransactionRepository repository;
    private final WarehouseRepository warehouseRepository;
    private final TruckRepository truckRepository;
    private final FuelTransactionMapper mapper;

    @Override
    public void income(RequestIncomeFuel incomeFuel, User employee) {
        var warehouse = warehouseRepository.getById(1L);
        warehouse.setFuelBalance(warehouse.getFuelBalance().add(incomeFuel.getVolume()));
        warehouseRepository.save(warehouse);
        repository.save(mapper.toEntity(incomeFuel, employee));
    }

    @Override
    public void outcome(RequestOutcomeFuel outcomeFuel, User employee) {
        var warehouse = warehouseRepository.getById(1L);
        if (warehouse.getFuelBalance().compareTo(outcomeFuel.getVolume()) < 1) {
            throw new BalanceNotEnoughException(outcomeFuel.getVolume()+" больше чем в складе");
        }
        warehouse.setFuelBalance(warehouse.getFuelBalance().subtract(outcomeFuel.getVolume()));
        var truck = truckRepository.getById(outcomeFuel.getToTruckId());
        truck.setResidueOfTank(truck.getResidueOfTank().add(outcomeFuel.getVolume()));
        truckRepository.save(truck);
        warehouseRepository.save(warehouse);
        repository.save(mapper.toEntity(outcomeFuel, employee));
    }

    @Override
    public void transfusion(RequestTransfusionFuel transfusionFuel, User employee) {
        var fromTruck = truckRepository.getById(transfusionFuel.getFromTruckId());
        var toTruck = truckRepository.getById(transfusionFuel.getToTruckId());
        if (fromTruck.getResidueOfTank().compareTo(transfusionFuel.getVolume()) < 1) {
            throw new BalanceNotEnoughException();
        }
        fromTruck.setResidueOfTank(fromTruck.getResidueOfTank().subtract(transfusionFuel.getVolume()));
        toTruck.setResidueOfTank(toTruck.getResidueOfTank().add(transfusionFuel.getVolume()));
        truckRepository.save(fromTruck);
        truckRepository.save(toTruck);
        repository.save(mapper.toEntity(transfusionFuel, employee));
    }

    @Override
    public Page<FuelTransactionResponse> getFuelTransactions(GetAllRequestParams requestParams, User employee) {
        return repository.findAll(FuelTransactionSpecification.findByRequestParams(requestParams),
                requestParams.page()).map(entity -> mapper.toResponse(entity, employee));
    }

    @Override
    public FuelBalanceResponse getTotalBalance() {
        var fuelTrucks = truckRepository.sumResidueOfTank().orElse(BigDecimal.ZERO)
                .setScale(2, RoundingMode.HALF_EVEN);
        var fuelBalanceWarehouse = warehouseRepository.getById(1L).getFuelBalance()
                .setScale(2, RoundingMode.HALF_EVEN);
        return FuelBalanceResponse.builder()
                .fuelTrucks(fuelTrucks.doubleValue())
                .fuelBalanceWarehouse(fuelBalanceWarehouse.doubleValue())
                .fuelTotal(fuelTrucks.add(fuelBalanceWarehouse).doubleValue())
                .build();
    }
}
