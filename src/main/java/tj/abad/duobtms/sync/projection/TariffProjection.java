package tj.abad.duobtms.sync.projection;

import tj.abad.duobtms.database.model.Warehouse;

public interface TariffProjection extends CommonProjection {
    String getName();

    String getDescription();

    double getCubedPrice();

    double getKgNegotiatedPrice();

    double getKgPrice();

    double getBottomMassInCube();

    double getMiddleMassInCube();

    double getTopMassInCube();

    double getBottomDiscount();

    double getMiddleDiscount();

    double getKgNormInCube();

    double getMaxRoadMassInCube();

    double getMaxRoadCube();

    double getMaxRoadMass();

    double getTotalMass();

    double getTotalCube();

    double getTotalPrice();

    Long getWarehouseId();

    boolean getDefaultValue();
}
