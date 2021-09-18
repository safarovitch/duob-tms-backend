package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.repository.RoadRepository;
import tj.abad.duobtms.database.repository.TruckRepository;
import tj.abad.duobtms.dto.RoadDto;
import tj.abad.duobtms.mapper.RoadMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.RoadProjection;
import tj.abad.duobtms.service.RoadService;

@Service
@RequiredArgsConstructor
public class RoadServiceImpl implements RoadService {
    @Autowired
    RoadMapper roadMapper;
    @Autowired
    RoadRepository roadRepository;
    @Autowired
    TruckRepository truckRepository;

//    private Road apply(Road road, RoadDto roadDto) {
//        var truck = truckRepository.getById(road.getTruck().getId());
//
//        road.setId(roadDto.getId());
//        road.setCreatedDate(roadDto.getCreatedDate());
//        road.setUpdatedDate(roadDto.getUpdatedDate());
//        road.setPrivateTruck(roadDto.isPrivateTruck());
//        road.setStatus(roadDto.isStatus());
//        road.setRoad(roadDto.getRoad());
//        road.setDescription(roadDto.getDescription());
//        road.setRefuelingOnWay(roadDto.getRefuelingOnWay());
//        road.setRefuelingOnBase(roadDto.getRefuelingOnBase());
//        road.setSpeedometerBefore(roadDto.getSpeedometerBefore());
//        road.setSpeedometerAfter(roadDto.getSpeedometerAfter());
//        road.setTotalKmDeparture(roadDto.getTotalKmDeparture());
//        road.setTotalKmArrival(roadDto.getTotalKmArrival());
//        road.setKmDepartureWithCargo(roadDto.getKmDepartureWithCargo());
//        road.setArrivalCargoWeight(roadDto.getArrivalCargoWeight());
//        road.setDepartureCargoWeight(roadDto.getDepartureCargoWeight());
//        road.setArrivalTrailerCargoWeight(roadDto.getArrivalTrailerCargoWeight());
//        road.setDepartureTrailerCargoWeight(roadDto.getDepartureTrailerCargoWeight());
//        road.setContractPriceUsd(roadDto.getContractPriceUsd());
//        road.setContractPriceTjs(roadDto.getContractPriceTjs());
//        road.setDriverPriceUsd(roadDto.getDriverPriceUsd());
//        road.setDriverPriceTjs(roadDto.getDriverPriceTjs());
//        road.setRoadCostsUsd(roadDto.getRoadCostsUsd());
//        road.setRoadCostsTjs(roadDto.getRoadCostsTjs());
//        road.setRoadPriceUsd(roadDto.getRoadPriceUsd());
//        road.setRoadPriceTjs(roadDto.getRoadPriceTjs());
//        road.setRetentionUsd(roadDto.getRetentionUsd());
//        road.setRetentionTjs(roadDto.getRetentionTjs());
//
//        return road;
//    }

    @Override
    public RoadDto save(RoadDto dto) {
        var road = roadMapper.roadDtoToRoad(dto);
        return roadMapper.roadToRoadDto(roadRepository.save(road));
    }

    @Override
    public RoadDto update(RoadDto dto) {
        var road = roadMapper.apply(dto);
        return roadMapper.roadToRoadDto(roadRepository.save(road));
    }

    @Override
    public void delete(Long roadId) {
        roadRepository.deleteById(roadId);
    }

    @Override
    public Page<RoadProjection> getAll(GetAllRequestParams requestParams) {
        return roadRepository.findAllRoads(requestParams.page());
    }
}
