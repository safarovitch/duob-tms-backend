package tj.abad.duobtms.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoadUtils {

    public Double totalKmInFact(Double totalArrival, Double totalDeparture) {
        var total = 0.0;
        if (totalArrival != null) total += totalArrival;
        if (totalDeparture != null) total += totalDeparture;
        return total;
    }

    public Double totalKmInSpeedometer(Double speedometerBefore, Double speedometerAfter) {
        var total = 0.0;
        if (speedometerAfter != null) total += speedometerAfter;
        if (speedometerBefore != null) total += speedometerBefore;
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

    public Double totalRefueling(Double refuelingOnBase, Double refuelingOnWay) {
        var total = 0.0;
        if(refuelingOnBase != null) total += refuelingOnBase;
        if(refuelingOnWay != null) total += refuelingOnWay;
        return total;
    }

    public Double fuelOutcome(Double distance, Double coefficient) {
        return distance * coefficient;
    }

    public Double totalFuelOutcome(Double outcomeWithoutCargo, Double outcomeWithCargo, Double outcomeTrailer) {
        var total = 0.0;
        if(outcomeWithoutCargo != null) total += outcomeWithoutCargo;
        if(outcomeWithCargo != null) total += outcomeWithCargo;
        if(outcomeTrailer != null) total += outcomeTrailer;
        return total;
    }

}
