package tj.abad.duobtms.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tj.abad.duobtms.database.model.IncomeCargo;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
@RequiredArgsConstructor
public class CargoCalculations {

    public IncomeCargo getCargoCalculations(IncomeCargo incomeCargo, double manualPrice) {

        var cargoType = incomeCargo.getTypeCalculation();

        switch (cargoType) {
            case "calculationRateWeight":
                return getCalculationRateWeight(incomeCargo);
            case "negotiatedPrice":
                return getCalculationNegotiatedPrice(incomeCargo);
            case "manualPrice":
                return getCalculationManualPrice(incomeCargo, manualPrice);
        }

        return getCalculationRateWeight(incomeCargo);
    }

    private IncomeCargo getCalculationRateWeight(IncomeCargo incomeCargo) {

        var tarrif = incomeCargo.getTariff();
        double weight = incomeCargo.getWeightCargo();
        double volume = incomeCargo.getHeightCargo() * incomeCargo.getWidthCargo() * incomeCargo.getLengthCargo();

        double discount;
        String range;
        var temp = (int) (weight / volume);
        if (temp > 0 && temp < (int) tarrif.getBottomMassInCube()) {
            range = "bottom";
            discount = tarrif.getBottomDiscount();
        } else if (temp > (int) tarrif.getBottomMassInCube() && temp < (int) tarrif.getMiddleMassInCube()) {
            range = "middle";
            discount = tarrif.getMiddleDiscount();
        } else if (temp > (int) tarrif.getMiddleMassInCube() && temp < (int) tarrif.getTopMassInCube()) {
            range = "top";
            discount = 0;
        } else {
            range = "top";
            discount = 0;
        }

        double plusWeight;
        if (range.equals("top")) {
            plusWeight = weight - tarrif.getMiddleMassInCube() * volume;
        } else {
            plusWeight = 0;
        }

        var sum = volume * (tarrif.getCubedPrice() - discount) + plusWeight * tarrif.getKgPrice();
        var sumWithoutDiscount = volume * tarrif.getCubedPrice() + plusWeight * tarrif.getKgPrice();

        var priceW = sum / weight;
        var priceV = sum / volume;

        incomeCargo.setTotalVolume(volume);
        incomeCargo.setPriceOne(BigDecimal.valueOf(priceW).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setPriceOneVolume(BigDecimal.valueOf(priceV).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setTotalWeight(BigDecimal.valueOf(weight).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setTotalVolume(BigDecimal.valueOf(volume).setScale(3, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setAmount(BigDecimal.valueOf(sum).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setDiscount(BigDecimal.valueOf((sumWithoutDiscount - sum)).setScale(2, RoundingMode.HALF_EVEN).doubleValue());

        return incomeCargo;
    }

    private IncomeCargo getCalculationNegotiatedPrice(IncomeCargo incomeCargo) {
        var tarrif = incomeCargo.getTariff();

        double weight = incomeCargo.getWeightCargo();

        double volume = incomeCargo.getHeightCargo() * incomeCargo.getWidthCargo() * incomeCargo.getLengthCargo();

        var sum = weight * tarrif.getKgNegotiatedPrice();
        var priceW = sum / weight;
        var priceV = sum / volume;

        incomeCargo.setTotalVolume(volume);
        incomeCargo.setPriceOne(BigDecimal.valueOf(priceW).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setPriceOneVolume(BigDecimal.valueOf(priceV).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setTotalWeight(BigDecimal.valueOf(weight).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setTotalVolume(BigDecimal.valueOf(volume).setScale(3, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setAmount(BigDecimal.valueOf(sum).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setDiscount(0);

        return incomeCargo;
    }

    private IncomeCargo getCalculationManualPrice(IncomeCargo incomeCargo, double manualPrice) {

        double weight = incomeCargo.getWeightCargo();

        double volume = incomeCargo.getHeightCargo() * incomeCargo.getWidthCargo() * incomeCargo.getLengthCargo();

        var sum = weight * manualPrice;
        var priceW = sum / weight;
        var priceV = sum / volume;

        incomeCargo.setTotalVolume(volume);
        incomeCargo.setPriceOne(BigDecimal.valueOf(priceW).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setPriceOneVolume(BigDecimal.valueOf(priceV).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setTotalWeight(BigDecimal.valueOf(weight).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setTotalVolume(BigDecimal.valueOf(volume).setScale(3, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setAmount(BigDecimal.valueOf(sum).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setDiscount(0);

        return incomeCargo;
    }

}
