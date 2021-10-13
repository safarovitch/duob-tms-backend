package tj.abad.duobtms.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tj.abad.duobtms.database.model.Cargo;
import tj.abad.duobtms.database.model.IncomeCargo;
import tj.abad.duobtms.database.model.Warehouse;

import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class ClientUtils {

    public double getPlaceNumber(List<IncomeCargo> incomeCargoList) {
        var placeNumber = 0.0;
        for (IncomeCargo i : incomeCargoList) {
            for (Cargo j : i.getCargos()) {
                if (!j.isStatus()) {
                    placeNumber++;
                }
            }
        }
        ;
        return placeNumber;
    }

    public Long getDueDay(Warehouse warehouse, Date date) {
        if (!warehouse.isFinal()) return 0L;
        var now = new Date();
        var time = date.getTime() - now.getTime();
        var days = (TimeUnit.DAYS.convert(time, TimeUnit.MILLISECONDS));
        if (days > 10) return days - 10;
        else return 0L;
    }
}
