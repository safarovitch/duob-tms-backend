package tj.abad.duobtms.database.projection;

import java.time.LocalDate;

public interface CargoVolumeProjection {
    LocalDate getCreatedDate();

    String getTariff();

    Double getTypeCalc();

    String getStore();

    String getCargoType();

    String getWeightOne();

    Double getWidth();

    Double getLength();

    Double getHeight();

    Long getQuantity();

    Double getVolume();

    Double getWeight();

    Double getAmount();

    default Double getOneKGIntoCube() {
        return getWeight() / getVolume();
    }

    default Double getPriceByKG() {
        if (getOneKGIntoCube() > getTypeCalc()) {
            return getAmount();
        } else return 0.0;
    }

    default Double getPriceByCube() {
        if (getOneKGIntoCube() <= getTypeCalc()) {
            return getAmount();
        } else return 0.0;
    }
}
