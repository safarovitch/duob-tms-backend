package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.model.RoadStatus;
import tj.abad.duobtms.database.projection.RoadWithBalanceResponse;
import tj.abad.duobtms.database.repository.IncomeCargoRepository;
import tj.abad.duobtms.database.repository.RoadRepository;
import tj.abad.duobtms.database.repository.TruckRepository;
import tj.abad.duobtms.dto.RoadDto;
import tj.abad.duobtms.exception.MoneyOrCargoBalanceOnRoadExistException;
import tj.abad.duobtms.mapper.RoadMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.RoadIncomeCargosProjection;
import tj.abad.duobtms.response.RoadProjection;
import tj.abad.duobtms.response.TotalCargoResponse;
import tj.abad.duobtms.service.RoadService;
import tj.abad.duobtms.utils.RoadUtils;

import javax.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoadServiceImpl implements RoadService {
    private final RoadMapper roadMapper;
    private final RoadRepository roadRepository;
    private final TruckRepository truckRepository;
    private final IncomeCargoRepository incomeCargoRepository;
    private final RoadUtils roadUtils;


    @Override
    public RoadDto save(RoadDto dto) {
        var road = toEntity(dto);
        return roadMapper.roadToRoadDto(roadRepository.save(road));
    }

    @Override
    @Transactional
    public RoadDto update(RoadDto dto, int part) {
        var road = roadRepository.getById(dto.getId());
        if (part == 1) {
            return roadMapper.roadToRoadDto(roadRepository.save(roadMapper.applyMainInfo(dto, road)));
        }
        if (part == 2) {
            return roadMapper.roadToRoadDto(roadRepository.save(roadMapper.applyFuel(dto, road)));
        }
        if (part == 3) {
            return roadMapper.roadToRoadDto(roadRepository.save(roadMapper.applyMoney(dto, road)));
        }
        if (part == 4) {
            return roadMapper.roadToRoadDto(roadRepository.save(roadMapper.applyKm(dto, road)));
        }
        if (part == 5) {
            if (road.getStatus() == RoadStatus.ACTIVE || road.getStatus() == RoadStatus.LOADED)
                road.setStatus(RoadStatus.ARRIVED);
            return roadMapper.roadToRoadDto(roadRepository.save(road));
        } else {
            return roadMapper.roadToRoadDto(roadRepository.save(roadMapper.applyCargo(dto, road)));
        }
    }

    @Override
    public void delete(Long roadId) {
        var entity = roadRepository.findById(roadId)
                .orElseThrow(() -> new EntityNotFoundException("Road with id " + roadId + " not found"));
        entity.setArchived(true);
        entity.setDeleted(true);
        roadRepository.save(entity);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<RoadProjection> getAll(GetAllRequestParams requestParams) {
        return roadRepository.findAllRoads(requestParams.page());
    }

    @Override
    public RoadProjection getById(Long id) {
        return roadRepository.findRoadById(id);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<RoadIncomeCargosProjection> getAllIncomeCargosById(Long id, GetAllRequestParams requestParams) {
        var clientCode = String.valueOf(requestParams.getExtraParams().get("clientCode"));
        var barcode = String.valueOf(requestParams.getExtraParams().get("barcode"));

        if (clientCode != null && barcode != null && !clientCode.equals("") && !barcode.equals("")) {
            return incomeCargoRepository.findAllByRoadIdAndClientCodeAndBarcode(id, clientCode, barcode, requestParams.page());
        } else if (clientCode != null && !clientCode.equals("")) {
            return incomeCargoRepository.findAllByRoadIdAndClientCode(id, clientCode, requestParams.page());
        } else if (barcode != null && !barcode.equals("")) {
            return incomeCargoRepository.findAllByRoadIdAndBarcode(id, barcode, requestParams.page());
        } else return incomeCargoRepository.findAllByRoadId(id, requestParams.page());
    }

    @Transactional(readOnly = true)
    @Override
    public TotalCargoResponse getTotalOfCargo(Long id, GetAllRequestParams requestParams) {
        requestParams.getExtraParams().put("roadId", id);
        return incomeCargoRepository.getTotalOfCargos(requestParams);
    }

    @Transactional(readOnly = true)
    @Override
    public List<RoadWithBalanceResponse> getRoadWithBalance() {
        return roadRepository.findAllByStatus(RoadStatus.ACTIVE);
    }

    @Transactional
    @Override
    public void closeRoad(Long id) throws MoneyOrCargoBalanceOnRoadExistException {
        var road = roadRepository.getById(id);
        var incomeTjs = roadUtils.getIncomeBalanceTjs(road);
        var incomeUsd = roadUtils.getIncomeBalanceUsd(road);
        var outcomeTjs = roadUtils.getOutcomeBalanceTjs(road);
        var outcomeUsd = roadUtils.getOutcomeBalanceUsd(road);
        var fuelBalance = roadUtils.getTankBalanceAfterArrival(road);
        if (road.getCargo().isEmpty() && incomeTjs.doubleValue() == 0.0 && incomeUsd.doubleValue() == 0.0 && outcomeTjs.doubleValue() == 0.0 && outcomeUsd.doubleValue() == 0.0) {
            road.setStatus(RoadStatus.COMPLETED);
            if (!road.isPrivateTruck()) {
                var truck = road.getTruck();
                truck.setResidueOfTank(BigDecimal.valueOf(fuelBalance));
                truckRepository.save(truck);
            }
            road.setArchived(true);
            roadRepository.save(road);
        } else {
            throw new MoneyOrCargoBalanceOnRoadExistException("В рейсе №" + road.getId() + " есть денежный долг или активный груз");
        }
    }

    private Road toEntity(RoadDto roadDto) {
        Road.RoadBuilder road = Road.roadBuilder();
        var truck = truckRepository.findById(roadDto.getTruckId());
        road.id(roadDto.getId());
        road.createdDate(roadDto.getCreatedDate());
        road.updatedDate(roadDto.getUpdatedDate());
        road.privateTruck(roadDto.isPrivateTruck());
        if (!roadDto.isPrivateTruck()) {
            road.withTrailer(roadDto.isWithTrailer());
        } else {
            road.withTrailer(false);
        }
        road.status(RoadStatus.ACTIVE);
        road.departureDate(roadDto.getDepartureDate());
        road.arrivalDate(roadDto.getArrivalDate());
        road.road(roadDto.getRoad());
        road.description(roadDto.getDescription());
        if (!roadDto.isPrivateTruck()) {
            road.truck(truck
                    .orElseThrow(() -> new EntityNotFoundException("Машина " + roadDto.getTruckId() + "не найден")));
        } else {
            road.truck(null);
        }
        road.containerNumber(roadDto.getContainerNumber());
        road.privateTruckNumber(roadDto.getPrivateTruckNumber());
        road.speedometerBefore(roadDto.getSpeedometerBefore());
        road.speedometerAfter(roadDto.getSpeedometerAfter());
        road.totalKmDeparture(roadDto.getTotalKmDeparture());
        road.totalKmArrival(roadDto.getTotalKmArrival());
        road.kmDepartureWithCargo(roadDto.getKmDepartureWithCargo());
        road.kmArrivalWithCargo(roadDto.getKmArrivalWithCargo());
        road.arrivalCargoWeight(roadDto.getArrivalCargoWeight());
        road.departureCargoWeight(roadDto.getDepartureCargoWeight());
        road.arrivalTrailerCargoWeight(roadDto.getArrivalTrailerCargoWeight());
        road.departureTrailerCargoWeight(roadDto.getDepartureTrailerCargoWeight());
        road.contractPriceUsd(roadDto.getContractPriceUsd());
        road.contractPriceTjs(roadDto.getContractPriceTjs());
        road.driverPriceUsd(roadDto.getDriverPriceUsd());
        road.driverPriceTjs(roadDto.getDriverPriceTjs());
        road.roadCostsUsd(roadDto.getRoadCostsUsd());
        road.roadCostsTjs(roadDto.getRoadCostsTjs());
        road.roadPriceUsd(roadDto.getRoadPriceUsd());
        road.roadPriceTjs(roadDto.getRoadPriceTjs());
        road.retentionUsd(roadDto.getRetentionUsd());
        road.retentionTjs(roadDto.getRetentionTjs());
        if (!roadDto.isPrivateTruck()) {
            if (truck.isPresent() && truck.get().getResidueOfTank() != null)
                road.fuelBalanceBeforeDeparture(truck.get().getResidueOfTank().doubleValue());
            else
                road.fuelBalanceBeforeDeparture(0.0);
        } else {
            road.fuelBalanceBeforeDeparture(0.0);
        }
        return road.build();
    }

}
