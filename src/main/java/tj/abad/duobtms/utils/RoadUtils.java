package tj.abad.duobtms.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoadUtils {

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

    public Double totalContractPrice(Double contractPrice, Double roadCost, Double roadPrice, Double retention, Double driverPrice) {
        var total = 0.0;
        if (contractPrice != null) total += contractPrice;
        if (roadCost != null) total += roadCost;
        if (roadPrice != null) total += roadPrice;
        if (retention != null) total += retention;
        if (driverPrice != null) total += driverPrice;
        return total;
    }

    public Double totalRefueling(Double fuelBalanceBeforeDeparture, Double refuelingOnWay, Double refuelingOnBase) {
        var total = 0.0;
        if (fuelBalanceBeforeDeparture != null) total += fuelBalanceBeforeDeparture;
        if (refuelingOnBase != null) total += refuelingOnBase;
        if (refuelingOnWay != null) total += refuelingOnWay;
        return total;
    }

    public Double fuelOutcome(Double distance, Double weight, Double coefficient) {
        var answer = 1.0;
        if (distance != null) answer *= distance;
        if (coefficient != null) answer *= coefficient;
        if (weight != null && weight != 0.0) answer *= weight / 1000;
        return answer;
    }

    public Double totalFuelOutcome(Double outcomeWithCargo, Double outcomeWithoutCargo, Double outcomeTrailer) {
        var total = 0.0;
        if (outcomeWithoutCargo != null) total += outcomeWithoutCargo;
        if (outcomeWithCargo != null) total += outcomeWithCargo;
        if (outcomeTrailer != null) total += outcomeTrailer;
        return total;
    }

    public Double tankBalanceAfterArrival(Double totalRefueling, Double totalFuelOutcome, Double additionalFuelOutcome) {
        return totalRefueling - totalFuelOutcome - additionalFuelOutcome;
    }

}
