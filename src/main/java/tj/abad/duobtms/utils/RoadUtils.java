package tj.abad.duobtms.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tj.abad.duobtms.database.model.Fuel;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.RefuelingType;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.model.application.ApplicationType;
import tj.abad.duobtms.database.repository.FuelRepository;
import tj.abad.duobtms.database.repository.IncomeCargoRepository;
import tj.abad.duobtms.database.repository.application.ApplicationRoadAndDriverRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class RoadUtils {
    private final FuelRepository fuelRepository;
    private final ApplicationRoadAndDriverRepository applicationRoadAndDriverRepository;
    private final IncomeCargoRepository incomeCargoRepository;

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

    public Double totalContractPrice(Double roadCost, Double roadPrice, Double retention, Double driverPrice, Double refuelingOnRoadPrice) {
        var total = 0.0;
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
        total += road.getFuelBalanceBeforeDeparture();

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

    public BigDecimal getIncomeBalanceTjs(Road road) {
        var application = applicationRoadAndDriverRepository.getTopByRoadAndTypeOrderByIdDesc(road, ApplicationType.INCOME);
        if (application == null) {
            return BigDecimal.valueOf(road.getContractPriceTjs());
        } else {
            if (application.getConvertMoneyUnit() == MoneyUnit.TJS) {
                return application.getBalanceTjs().subtract(application.getConvertAmount());
            } else {
                return application.getBalanceTjs();
            }
        }
    }

    public BigDecimal getIncomeBalanceUsd(Road road) {
        var application = applicationRoadAndDriverRepository.getTopByRoadAndTypeOrderByIdDesc(road, ApplicationType.INCOME);
        if (application == null) {
            return BigDecimal.valueOf(road.getContractPriceUsd());
        } else {
            if (application.getActualMoneyUnit() == MoneyUnit.USD) {
                return application.getBalanceUsd().subtract(application.getActualAmount());
            } else {
                return application.getBalanceUsd();
            }
        }
    }

    public BigDecimal getOutcomeBalanceTjs(Road road) {
        var application = applicationRoadAndDriverRepository.getTopByRoadAndTypeOrderByIdDesc(road, ApplicationType.OUTCOME);
        if (application == null) {
            return BigDecimal.valueOf(totalContractPrice(road.getRoadCostsTjs(), road.getRoadPriceTjs(), road.getRetentionTjs(), road.getDriverPriceTjs(), refuelingOnRoadPriceTjs(road.getId())));
        } else {
            if (application.getConvertMoneyUnit() == MoneyUnit.TJS) {
                return application.getBalanceTjs().subtract(application.getConvertAmount());
            } else {
                return application.getBalanceTjs();
            }
        }
    }

    public Double getTotalWeightFromRoad(Road road) {
        Long roadId = road.getId();
        return incomeCargoRepository.getTotalWeightFromRoad(roadId);
    }

    public Double getTotalVolumeFromRoad(Road road) {
        Long roadId = road.getId();
        return incomeCargoRepository.getTotalVolumeFromRoad(roadId);
    }

    public Double getTotalAmountFromRoad(Road road) {
        Long roadId = road.getId();
        return incomeCargoRepository.getTotalAmountFromRoad(roadId);
    }

    public Double getTotalPlaceFromRoad(Road road) {
        Long roadId = road.getId();
        return incomeCargoRepository.getTotalPlaceFromRoad(roadId);
    }

    public BigDecimal getOutcomeBalanceUsd(Road road) {
        var application = applicationRoadAndDriverRepository.getTopByRoadAndTypeOrderByIdDesc(road, ApplicationType.OUTCOME);
        if (application == null) {
            return BigDecimal.valueOf(totalContractPrice(road.getRoadCostsUsd(), road.getRoadPriceUsd(), road.getRetentionUsd(), road.getDriverPriceUsd(), refuelingOnRoadPriceUsd(road.getId())));
        } else {
            if (application.getActualMoneyUnit() == MoneyUnit.USD) {
                return application.getBalanceUsd().subtract(application.getActualAmount());
            } else {
                return application.getBalanceUsd();
            }
        }
    }

    public String roadWithId(Long id, String road) {
        return "Рейс " + id + " - " + road;
    }

    public Double round(Double value, int places) {
        if (value != null)
            return BigDecimal.valueOf(value).setScale(places, RoundingMode.HALF_EVEN).doubleValue();
        return null;
    }
}
