package tj.abad.duobtms.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tj.abad.duobtms.database.model.IncomeCargo;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
@RequiredArgsConstructor
public class CargoCalculations {

    public void cargoCalculations(IncomeCargo incomeCargo) {

        var cargoType = incomeCargo.getCargoType().isManualPrice() ? "manualPrice" : (incomeCargo.getCargoType().isCalculationRateWeight() ? "calculationRateWeight" : "negotiatedPrice");

        switch (cargoType) {
            case "calculationRateWeight":
                calculationRateWeight(incomeCargo);
                break;
            case "negotiatedPrice":
                calculationNegotiatedPrice(incomeCargo);
                break;
            case "manualPrice":
                calculationManualPrice(incomeCargo);
                break;
            default:
                throw new IllegalArgumentException("cargo type undefined");
        }

    }

    private void calculationRateWeight(IncomeCargo incomeCargo) {
        double weight;
        double volume;
        double discount;
        String range;

        var tariff = incomeCargo.getTariff();
        weight = incomeCargo.getWeightCargo();
        volume = incomeCargo.getHeightCargo() * incomeCargo.getWidthCargo() * incomeCargo.getLengthCargo();

        var temp = (weight / volume);
        if (temp > 0 && temp <= tariff.getBottomMassInCube()) {
            range = "bottom";
            discount = tariff.getBottomDiscount();
        } else if (temp > tariff.getBottomMassInCube() && temp <= tariff.getMiddleMassInCube()) {
            range = "middle";
            discount = tariff.getMiddleDiscount();
        } else if (temp > tariff.getMiddleMassInCube() && temp <= tariff.getTopMassInCube()) {
            range = "";
            discount = 0;
        } else {
            range = "top";
            discount = 0;
        }

        double plusWeight = 0.0;
        if (range.equals("top")) plusWeight = weight - tariff.getTopMassInCube() * volume;

        if (plusWeight > 0 && incomeCargo.getCargoType().isNegotiatedPrice()) {
            calculationNegotiatedPrice(incomeCargo);
            return;
        }

        var sum = volume * (tariff.getCubedPrice() - discount) + plusWeight * tariff.getKgPrice();
        var sumWithoutDiscount = volume * tariff.getCubedPrice() + plusWeight * tariff.getKgPrice();

        var priceW = sum / weight;
        var priceV = sum / volume;

        incomeCargo.setTotalVolume(volume);
        incomeCargo.setTypeCalculation("calculationRateWeight");
        incomeCargo.setPriceOne(BigDecimal.valueOf(priceW).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setPriceOneVolume(BigDecimal.valueOf(priceV).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setTotalWeight(BigDecimal.valueOf(weight).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setTotalVolume(BigDecimal.valueOf(volume).setScale(3, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setAmount(BigDecimal.valueOf(sum).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setDiscount(BigDecimal.valueOf((sumWithoutDiscount - sum)).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
    }

    private void calculationNegotiatedPrice(IncomeCargo incomeCargo) {
        double volume;
        double weight;
        weight = incomeCargo.getWeightCargo();
        volume = incomeCargo.getHeightCargo() * incomeCargo.getWidthCargo() * incomeCargo.getLengthCargo();
        var tariff = incomeCargo.getTariff();
        var sum = weight * tariff.getKgNegotiatedPrice();
        var priceW = sum / weight;
        var priceV = sum / volume;

        incomeCargo.setTotalVolume(volume);
        incomeCargo.setTypeCalculation("negotiatedPrice");
        incomeCargo.setPriceOne(BigDecimal.valueOf(priceW).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setPriceOneVolume(BigDecimal.valueOf(priceV).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setTotalWeight(BigDecimal.valueOf(weight).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setTotalVolume(BigDecimal.valueOf(volume).setScale(3, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setAmount(BigDecimal.valueOf(sum).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setDiscount(0);
    }

    private void calculationManualPrice(IncomeCargo incomeCargo) {
        double volume;
        double weight;
        weight = incomeCargo.getWeightCargo();
        volume = incomeCargo.getHeightCargo() * incomeCargo.getWidthCargo() * incomeCargo.getLengthCargo();

        var sum = weight * incomeCargo.getPriceOne();
        var priceV = sum / volume;

        incomeCargo.setTotalVolume(volume);
        incomeCargo.setTypeCalculation("manualPrice");
        incomeCargo.setPriceOneVolume(BigDecimal.valueOf(priceV).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setTotalWeight(BigDecimal.valueOf(weight).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setTotalVolume(BigDecimal.valueOf(volume).setScale(3, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setAmount(BigDecimal.valueOf(sum).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        incomeCargo.setDiscount(0);
    }

}
