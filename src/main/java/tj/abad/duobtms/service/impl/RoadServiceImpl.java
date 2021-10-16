package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.repository.DriverRepository;
import tj.abad.duobtms.database.repository.IncomeCargoRepository;
import tj.abad.duobtms.database.repository.RoadRepository;
import tj.abad.duobtms.database.repository.TruckRepository;
import tj.abad.duobtms.dto.RoadDto;
import tj.abad.duobtms.exception.EntityNotFoundException;
import tj.abad.duobtms.mapper.RoadMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.RoadIncomeCargosProjection;
import tj.abad.duobtms.response.RoadProjection;
import tj.abad.duobtms.service.RoadService;

@Service
@RequiredArgsConstructor
public class RoadServiceImpl implements RoadService {
    private final RoadMapper roadMapper;
    private final RoadRepository roadRepository;
    private final TruckRepository truckRepository;
    private final DriverRepository driverRepository;
    private final IncomeCargoRepository incomeCargoRepository;


    private Road toEntity(RoadDto roadDto) {
        Road.RoadBuilder road = Road.roadBuilder();

        road.id(roadDto.getId());
        road.createdDate(roadDto.getCreatedDate());
        road.updatedDate(roadDto.getUpdatedDate());
        road.privateTruck(roadDto.isPrivateTruck());
        if (!roadDto.isPrivateTruck()) {
            road.withTrailer(roadDto.isWithTrailer());
        } else {
            road.withTrailer(false);
        }
        road.status(roadDto.isStatus());
        road.departureDate(roadDto.getDepartureDate());
        road.arrivalDate(roadDto.getArrivalDate());
        road.road(roadDto.getRoad());
        road.description(roadDto.getDescription());
        if (!roadDto.isPrivateTruck()) {
            road.driver(driverRepository.findById(roadDto.getDriverId()).orElseThrow(() -> new EntityNotFoundException("Entity with " + roadDto.getDriverId() + "not found")));
            road.truck(truckRepository.findById(roadDto.getTruckId()).orElseThrow(() -> new EntityNotFoundException("Entity with " + roadDto.getTruckId() + "not found")));
        } else {
            road.driver(null);
            road.truck(null);
        }
        road.refuelingOnWay(roadDto.getRefuelingOnWay());
        road.refuelingOnBase(roadDto.getRefuelingOnBase());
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
        road.fuelBalanceBeforeDeparture(roadDto.getFuelBalanceBeforeDeparture());
        road.additionalFuelOutcome(roadDto.getAdditionalFuelOutcome());

        return road.build();
    }

    @Override
    public RoadDto save(RoadDto dto) {
        var road = toEntity(dto);
        return roadMapper.roadToRoadDto(roadRepository.save(road));
    }

    @Override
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
        } else {
            return roadMapper.roadToRoadDto(roadRepository.save(roadMapper.applyCargo(dto, road)));
        }

    }

    @Override
    public void delete(Long roadId) {
        roadRepository.deleteById(roadId);
    }

    @Override
    public Page<RoadProjection> getAll(GetAllRequestParams requestParams) {
        return roadRepository.findAllRoads(requestParams.page());
    }

    @Override
    public RoadProjection getById(Long id) {
        return roadRepository.findRoadById(id);
    }

    @Override
    public Page<RoadIncomeCargosProjection> getAllIncomeCargosById(Long id, GetAllRequestParams requestParams) {
        Page<RoadIncomeCargosProjection> incomeCargos = incomeCargoRepository.findAllByRoadId(id, requestParams.page());
        return incomeCargos;
    }
}
