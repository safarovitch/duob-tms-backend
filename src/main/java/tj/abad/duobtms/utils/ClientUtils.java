package tj.abad.duobtms.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tj.abad.duobtms.database.model.Cargo;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.response.RoadCargoProjection;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ClientUtils {

    private final WarehouseRepository warehouseRepository;

    public Long getDueDay(Long warehouseId, LocalDateTime date) {
        if (warehouseId == null || date == null) return 0L;
        var warehouse = warehouseRepository.getById(warehouseId);
        if (warehouse == null) return 0L;
        if (!warehouse.isDestination()) return 0L;
        var now = LocalDateTime.now();
        var time = date.toInstant(ZoneOffset.of(Clock.systemUTC().getZone().getId())).toEpochMilli() - now.
                toInstant(ZoneOffset.of(Clock.systemUTC().getZone().getId())).toEpochMilli();
        var days = (TimeUnit.DAYS.convert(time, TimeUnit.MILLISECONDS));
        if (days > 10) return days - 10;
        else return 0L;
    }

    public Long getDueDay2(Warehouse warehouse, LocalDateTime date) {
        if (warehouse == null || date == null) return 0L;
        if (!warehouse.isDestination()) return 0L;
        var now = LocalDateTime.now();
        var time = date.toInstant(ZoneOffset.of(Clock.systemUTC().getZone().getId())).toEpochMilli() - now.
                toInstant(ZoneOffset.of(Clock.systemUTC().getZone().getId())).toEpochMilli();
        var days = (TimeUnit.DAYS.convert(time, TimeUnit.MILLISECONDS));
        if (days > 10) return days - 10;
        else return 0L;
    }
}
