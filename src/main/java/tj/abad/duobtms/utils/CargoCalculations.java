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

        double weight;
        double volume;
        double discount;
        String range;

        var tariff = incomeCargo.getTariff();
        if (incomeCargo.isGroupCargo()) weight = incomeCargo.getWeightCargo();
        else weight = incomeCargo.getWeightCargo() * incomeCargo.getQtyInGroup();

        double volumeOne = incomeCargo.getHeightCargo() * incomeCargo.getWidthCargo() * incomeCargo.getLengthCargo();
        if (incomeCargo.isGroupCargo()) volume = volumeOne;
        else volume = volumeOne * incomeCargo.getQtyInGroup();

        var temp = (int) (weight / volume);
        if (temp > 0 && temp < (int) tariff.getBottomMassInCube()) {
            range = "bottom";
            discount = tariff.getBottomDiscount();
        } else if (temp > (int) tariff.getBottomMassInCube() && temp < (int) tariff.getMiddleMassInCube()) {
            range = "middle";
            discount = tariff.getMiddleDiscount();
        } else if (temp > (int) tariff.getMiddleMassInCube() && temp < (int) tariff.getTopMassInCube()) {
            range = "top";
            discount = 0;
        } else {
            range = "top";
            discount = 0;
        }

        double plusWeight;
        if (range.equals("top")) {
            plusWeight = weight - (tariff.getMiddleMassInCube() * volume);
        } else {
            plusWeight = 0;
        }

        var sum = volume * (tariff.getCubedPrice() - discount) + plusWeight * tariff.getKgPrice();
        var sumWithoutDiscount = volume * tariff.getCubedPrice() + plusWeight * tariff.getKgPrice();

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
        var tariff = incomeCargo.getTariff();

        double volume;

        double weight;
        if (incomeCargo.isGroupCargo()) weight = incomeCargo.getWeightCargo();
        else weight = incomeCargo.getWeightCargo() * incomeCargo.getQtyInGroup();

        double volumeOne = incomeCargo.getHeightCargo() * incomeCargo.getWidthCargo() * incomeCargo.getLengthCargo();
        if (incomeCargo.isGroupCargo()) volume = volumeOne;
        else volume = volumeOne * incomeCargo.getQtyInGroup();

        var sum = weight * tariff.getKgNegotiatedPrice();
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

        double volume;
        double weight;
        if (incomeCargo.isGroupCargo()) weight = incomeCargo.getWeightCargo();
        else weight = incomeCargo.getWeightCargo() * incomeCargo.getQtyInGroup();

        double volumeOne = incomeCargo.getHeightCargo() * incomeCargo.getWidthCargo() * incomeCargo.getLengthCargo();
        if (incomeCargo.isGroupCargo()) volume = volumeOne;
        else volume = volumeOne * incomeCargo.getQtyInGroup();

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
