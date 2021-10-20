package tj.abad.duobtms.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tj.abad.duobtms.database.model.Fuel;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.RefuelingType;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.repository.FuelRepository;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class RoadUtils {
    private final FuelRepository fuelRepository;

    public Double total(Double first, Double second) {
        var total = 0.0;
        if (first != null) total += first;
        if (second != null) total += second;
        return total;
    }

    public Double difference(Double first, Double second) {
        var total = 0.0;
        if (first != null) total += first;
        if (second != null) total -= second;
        return total;
    }

    public Double totalContractPrice(Double contractPrice, Double roadCost, Double roadPrice, Double retention, Double driverPrice, Double refuelingOnRoadPrice) {
        var total = 0.0;
        if (contractPrice != null) total += contractPrice;
        if (roadCost != null) total += roadCost;
        if (roadPrice != null) total += roadPrice;
        if (retention != null) total -= retention;
        if (driverPrice != null) total += driverPrice;
        if (refuelingOnRoadPrice != null) total += refuelingOnRoadPrice;
        return total;
    }

    public Double refuelingOnRoadPriceTjs(Long roadId) {
        var total = 0.0;
        var fuels = fuelRepository.getAllByRoadIdAndType(roadId, RefuelingType.ON_ROAD);
        for (Fuel fuel : fuels) {
            if (fuel.getUnit() == MoneyUnit.TJS)
                total += fuel.getTotalPrice();
        }
        return total;
    }

    public Double refuelingOnRoadPriceUsd(Long roadId) {
        var total = 0.0;
        var fuels = fuelRepository.getAllByRoadIdAndType(roadId, RefuelingType.ON_ROAD);
        for (Fuel fuel : fuels) {
            if (fuel.getUnit() == MoneyUnit.USD)
                total += fuel.getTotalPrice();
        }
        return total;
    }

    //FUEL
    public Double refueling(Road road, RefuelingType type) {
        var total = 0.0;
        var fuels = road.getFuels().stream().filter(it -> it.getType() == type).collect(Collectors.toList());
        for (Fuel fuel : fuels) {
            total += fuel.getLiter();
        }
        return total;
    }

    public Double refuelingOnRoad(Road road) {
        return refueling(road, RefuelingType.ON_ROAD);
    }

    public Double refuelingOnBase(Road road) {
        return refueling(road, RefuelingType.ON_BASE);
    }

    public Double additionalRefueling(Road road) {
        return refueling(road, RefuelingType.ADDITIONAL_OUTCOME);
    }

    public Double totalRefueling(Road road) {
        var total = 0.0;
        total += refuelingOnRoad(road);
        total += refuelingOnBase(road);
        if (road.getTruck() != null) total += road.getTruck().getResidueOfTank().doubleValue();

        return total;
    }

    public Double getFuelOutcomeDepartureWithoutCargo(Road road) {
        var total = 0.0;
        if (road.getTruck() != null)
            total = road.getTotalKmDeparture() * road.getTruck().getType().getShippingNormWithoutCargo();
        return total;
    }

    public Double getFuelOutcomeDepartureWithCargo(Road road) {
        var total = 0.0;
        if (road.getTruck() != null)
            total = road.getKmDepartureWithCargo() * (road.getDepartureCargoWeight() / 1000) * road.getTruck().getType().getShippingNormWithCargo();
        return total;
    }

    public Double getFuelOutcomeDepartureWithTrailer(Road road) {
        var total = 0.0;
        if (road.getTruck() != null)
            total = road.getKmDepartureWithCargo() * (road.getDepartureTrailerCargoWeight() / 1000) * road.getTruck().getType().getShippingNormTrailer();
        return total;
    }

    public Double getTotalFuelOutcomeDeparture(Road road) {
        return getFuelOutcomeDepartureWithCargo(road) + getFuelOutcomeDepartureWithoutCargo(road) + getFuelOutcomeDepartureWithTrailer(road);
    }

    public Double getFuelOutcomeArrivalWithoutCargo(Road road) {
        var total = 0.0;
        if (road.getTruck() != null)
            total = road.getTotalKmArrival() * road.getTruck().getType().getReturnNormWithoutCargo();
        return total;
    }

    public Double getFuelOutcomeArrivalWithCargo(Road road) {
        var total = 0.0;
        if (road.getTruck() != null)
            total = road.getKmArrivalWithCargo() * (road.getArrivalCargoWeight() / 1000) * road.getTruck().getType().getReturnNormWithCargo();
        return total;
    }

    public Double getFuelOutcomeArrivalWithCargoAndTrailer(Road road) {
        var total = 0.0;
        if (road.getTruck() != null)
            total = road.getKmArrivalWithCargo() * (road.getArrivalTrailerCargoWeight() / 1000) * road.getTruck().getType().getReturnNormTrailerWithCargo();
        return total;
    }

    public Double getTotalFuelOutcomeArrival(Road road) {
        return getFuelOutcomeArrivalWithoutCargo(road) + getFuelOutcomeArrivalWithCargo(road) + getFuelOutcomeArrivalWithCargoAndTrailer(road);
    }

    public Double getTotalFuelOutcome(Road road) {
        return getTotalFuelOutcomeArrival(road) + getTotalFuelOutcomeDeparture(road);
    }

    public Double getTankBalanceAfterArrival(Road road) {
        return totalRefueling(road) - getTotalFuelOutcome(road) - additionalRefueling(road);
    }
}
