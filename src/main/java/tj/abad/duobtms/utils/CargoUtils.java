package tj.abad.duobtms.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tj.abad.duobtms.database.model.Cargo;
import tj.abad.duobtms.database.repository.CargoRepository;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class CargoUtils {

    private final int HOURS_PER_DAY = 24;
    private final CargoRepository repository;

    public long getHoursAfterExpiringFreeDays(Cargo cargo) {
        if (cargo.getCargoStorage() != null) {
            var arrivalDate = cargo.getArrivalDate();
            var freeDays = cargo.getCargoStorage().getFreeTime();
            var expiredDate = arrivalDate.plusDays(freeDays);
            var now = LocalDateTime.now();
            if (expiredDate.toInstant(ZoneOffset.of(Clock.systemUTC().getZone().getId())).toEpochMilli() < now.
                    toInstant(ZoneOffset.of(Clock.systemUTC().getZone().getId())).toEpochMilli()) {
                var time = now.toInstant(ZoneOffset.of(Clock.systemUTC().getZone().getId())).toEpochMilli() - expiredDate.
                        toInstant(ZoneOffset.of(Clock.systemUTC().getZone().getId())).toEpochMilli();
                return (TimeUnit.HOURS.convert(time, TimeUnit.MILLISECONDS));
            }
        }
        return 0L;
    }

    public double getStoragePrice(Cargo cargo) {
        var hoursAfterExpiringFreeDays = getHoursAfterExpiringFreeDays(cargo);

        double priceForOneHour = 0;
        if (cargo.getCargoStorage() != null)
            priceForOneHour = (cargo.getCargoStorage().getPrice() / HOURS_PER_DAY);

        if (hoursAfterExpiringFreeDays > 0) {
            return hoursAfterExpiringFreeDays * priceForOneHour;
        }
        return 0L;
    }
}
