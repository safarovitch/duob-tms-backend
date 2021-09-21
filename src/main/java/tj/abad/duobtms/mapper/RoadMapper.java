package tj.abad.duobtms.mapper;

import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.repository.DriverRepository;
import tj.abad.duobtms.database.repository.TrailerRepository;
import tj.abad.duobtms.database.repository.TruckRepository;
import tj.abad.duobtms.dto.RoadDto;

@Mapper(componentModel = "spring",
        uses = {
                DriverRepository.class,
                TruckRepository.class
        },
        injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class RoadMapper {
    @Autowired
    protected DriverRepository driverRepository;
    @Autowired
    protected TruckRepository truckRepository;

    @Mappings({@Mapping(target = "driver", expression = "java(driverRepository.findById(source.getDriverId()).orElseThrow(() " +
            "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + source.getDriverId() + \"not found\")))"),
            @Mapping(target = "truck", expression = "java(truckRepository.findById(source.getTruckId()).orElseThrow(() " +
                    "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + source.getTruckId() + \"not found\")))")})
    public abstract Road roadDtoToRoad(RoadDto source);

    public abstract RoadDto roadToRoadDto(Road road);

    @Mapping(ignore = true, target = "truck")
    @Mapping(ignore = true, target = "driver")
    @Mapping(ignore = true, target = "refuelingOnWay")
    @Mapping(ignore = true, target = "refuelingOnBase")
    @Mapping(ignore = true, target = "speedometerBefore")
    @Mapping(ignore = true, target = "speedometerAfter")
    @Mapping(ignore = true, target = "totalKmDeparture")
    @Mapping(ignore = true, target = "totalKmArrival")
    @Mapping(ignore = true, target = "kmDepartureWithCargo")
    @Mapping(ignore = true, target = "kmArrivalWithCargo")
    @Mapping(ignore = true, target = "arrivalCargoWeight")
    @Mapping(ignore = true, target = "departureCargoWeight")
    @Mapping(ignore = true, target = "arrivalTrailerCargoWeight")
    @Mapping(ignore = true, target = "departureTrailerCargoWeight")
    @Mapping(ignore = true, target = "contractPriceUsd")
    @Mapping(ignore = true, target = "contractPriceTjs")
    @Mapping(ignore = true, target = "driverPriceUsd")
    @Mapping(ignore = true, target = "driverPriceTjs")
    @Mapping(ignore = true, target = "roadCostsUsd")
    @Mapping(ignore = true, target = "roadCostsTjs")
    @Mapping(ignore = true, target = "roadPriceUsd")
    @Mapping(ignore = true, target = "roadPriceTjs")
    @Mapping(ignore = true, target = "retentionUsd")
    @Mapping(ignore = true, target = "retentionTjs")
    @Mapping(ignore = true, target = "fuelBalanceBeforeDeparture")
    @Mapping(ignore = true, target = "additionalFuelOutcome")
    public abstract Road applyMainInfo(RoadDto roadDto, @MappingTarget Road road);

    @Mapping(ignore = true, target = "truck")
    @Mapping(ignore = true, target = "driver")
    @Mapping(ignore = true, target = "privateTruck")
    @Mapping(ignore = true, target = "withTrailer")
    @Mapping(ignore = true, target = "status")
    @Mapping(ignore = true, target = "departureDate")
    @Mapping(ignore = true, target = "arrivalDate")
    @Mapping(ignore = true, target = "road")
    @Mapping(ignore = true, target = "description")
    @Mapping(ignore = true, target = "speedometerBefore")
    @Mapping(ignore = true, target = "speedometerAfter")
    @Mapping(ignore = true, target = "totalKmDeparture")
    @Mapping(ignore = true, target = "totalKmArrival")
    @Mapping(ignore = true, target = "kmDepartureWithCargo")
    @Mapping(ignore = true, target = "kmArrivalWithCargo")
    @Mapping(ignore = true, target = "arrivalCargoWeight")
    @Mapping(ignore = true, target = "departureCargoWeight")
    @Mapping(ignore = true, target = "arrivalTrailerCargoWeight")
    @Mapping(ignore = true, target = "departureTrailerCargoWeight")
    @Mapping(ignore = true, target = "contractPriceUsd")
    @Mapping(ignore = true, target = "contractPriceTjs")
    @Mapping(ignore = true, target = "driverPriceUsd")
    @Mapping(ignore = true, target = "driverPriceTjs")
    @Mapping(ignore = true, target = "roadCostsUsd")
    @Mapping(ignore = true, target = "roadCostsTjs")
    @Mapping(ignore = true, target = "roadPriceUsd")
    @Mapping(ignore = true, target = "roadPriceTjs")
    @Mapping(ignore = true, target = "retentionUsd")
    @Mapping(ignore = true, target = "retentionTjs")
    public abstract Road applyFuel(RoadDto roadDto, @MappingTarget Road road);

    @Mapping(ignore = true, target = "truck")
    @Mapping(ignore = true, target = "driver")
    @Mapping(ignore = true, target = "privateTruck")
    @Mapping(ignore = true, target = "withTrailer")
    @Mapping(ignore = true, target = "status")
    @Mapping(ignore = true, target = "departureDate")
    @Mapping(ignore = true, target = "arrivalDate")
    @Mapping(ignore = true, target = "road")
    @Mapping(ignore = true, target = "description")
    @Mapping(ignore = true, target = "refuelingOnWay")
    @Mapping(ignore = true, target = "refuelingOnBase")
    @Mapping(ignore = true, target = "speedometerBefore")
    @Mapping(ignore = true, target = "speedometerAfter")
    @Mapping(ignore = true, target = "totalKmDeparture")
    @Mapping(ignore = true, target = "totalKmArrival")
    @Mapping(ignore = true, target = "kmDepartureWithCargo")
    @Mapping(ignore = true, target = "kmArrivalWithCargo")
    @Mapping(ignore = true, target = "arrivalCargoWeight")
    @Mapping(ignore = true, target = "departureCargoWeight")
    @Mapping(ignore = true, target = "arrivalTrailerCargoWeight")
    @Mapping(ignore = true, target = "departureTrailerCargoWeight")
    @Mapping(ignore = true, target = "fuelBalanceBeforeDeparture")
    @Mapping(ignore = true, target = "additionalFuelOutcome")
    public abstract Road applyMoney(RoadDto roadDto, @MappingTarget Road road);

    @Mapping(ignore = true, target = "truck")
    @Mapping(ignore = true, target = "driver")
    @Mapping(ignore = true, target = "privateTruck")
    @Mapping(ignore = true, target = "withTrailer")
    @Mapping(ignore = true, target = "status")
    @Mapping(ignore = true, target = "departureDate")
    @Mapping(ignore = true, target = "arrivalDate")
    @Mapping(ignore = true, target = "road")
    @Mapping(ignore = true, target = "description")
    @Mapping(ignore = true, target = "refuelingOnWay")
    @Mapping(ignore = true, target = "refuelingOnBase")
    @Mapping(ignore = true, target = "contractPriceUsd")
    @Mapping(ignore = true, target = "contractPriceTjs")
    @Mapping(ignore = true, target = "driverPriceUsd")
    @Mapping(ignore = true, target = "driverPriceTjs")
    @Mapping(ignore = true, target = "roadCostsUsd")
    @Mapping(ignore = true, target = "roadCostsTjs")
    @Mapping(ignore = true, target = "roadPriceUsd")
    @Mapping(ignore = true, target = "roadPriceTjs")
    @Mapping(ignore = true, target = "retentionUsd")
    @Mapping(ignore = true, target = "retentionTjs")
    @Mapping(ignore = true, target = "fuelBalanceBeforeDeparture")
    @Mapping(ignore = true, target = "additionalFuelOutcome")
    public abstract Road applyKm(RoadDto roadDto, @MappingTarget Road road);

    @Mapping(ignore = true, target = "truck")
    @Mapping(ignore = true, target = "driver")
    public abstract Road applyCargo(RoadDto roadDto, @MappingTarget Road road);
}