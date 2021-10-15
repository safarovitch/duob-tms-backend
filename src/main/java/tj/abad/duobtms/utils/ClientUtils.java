package tj.abad.duobtms.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tj.abad.duobtms.database.model.Cargo;
import tj.abad.duobtms.database.model.CargoStatus;
import tj.abad.duobtms.database.model.IncomeCargo;
import tj.abad.duobtms.database.model.Warehouse;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class ClientUtils {

    public Long getDueDay(Warehouse warehouse, LocalDateTime date) {
        if (warehouse == null) return 0L;
        if (!warehouse.isDestination()) return 0L;
        var now = LocalDateTime.now();
        var time = date.toInstant(ZoneOffset.of(Clock.systemUTC().getZone().getId())).toEpochMilli() - now.
                toInstant(ZoneOffset.of(Clock.systemUTC().getZone().getId())).toEpochMilli();
        var days = (TimeUnit.DAYS.convert(time, TimeUnit.MILLISECONDS));
        if (days > 10) return days - 10;
        else return 0L;
    }
}
