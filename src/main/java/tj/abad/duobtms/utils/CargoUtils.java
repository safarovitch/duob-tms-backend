package tj.abad.duobtms.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tj.abad.duobtms.database.model.Cargo;
import tj.abad.duobtms.database.model.CargoStatus;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class CargoUtils {

    public long getHoursAfterExpiringFreeDays(Cargo cargo, LocalDateTime dateTime) {
        var arrivalDate = cargo.getArrivalDate();
        var freeDays = cargo.getCargoStorage().getFreeTime();
        var expiredDate = arrivalDate.plusDays(freeDays);
        var now = LocalDateTime.now();
        if (dateTime != null)
            now = dateTime;
        if (expiredDate.toInstant(ZoneOffset.of(Clock.systemUTC().getZone().getId())).toEpochMilli() < now.
                toInstant(ZoneOffset.of(Clock.systemUTC().getZone().getId())).toEpochMilli()) {
            var time = now.toInstant(ZoneOffset.of(Clock.systemUTC().getZone().getId())).toEpochMilli() - expiredDate.
                    toInstant(ZoneOffset.of(Clock.systemUTC().getZone().getId())).toEpochMilli();
            return (TimeUnit.HOURS.convert(time, TimeUnit.MILLISECONDS));
        }
        return 0L;
    }

    public double getStoragePrice(Cargo cargo) {

        if (cargo.getStatus() == CargoStatus.ARRIVED) {
            if (cargo.getCargoStorage() != null) {
                var hoursAfterExpiringFreeDays = getHoursAfterExpiringFreeDays(cargo, null);
                int HOURS_PER_DAY = 24;
                var priceForOneHour = (cargo.getCargoStorage().getPrice() / HOURS_PER_DAY);

                if (hoursAfterExpiringFreeDays > 0) {
                    return hoursAfterExpiringFreeDays * priceForOneHour * cargo.getIncomeCargo().getTotalVolume();
                }
            }
        } else if (cargo.getStatus() == CargoStatus.ISSUED) {
            if (cargo.getCargoStorage() != null) {
                var hoursAfterExpiringFreeDays = getHoursAfterExpiringFreeDays(cargo, cargo.getDateOfIssue());
                int HOURS_PER_DAY = 24;
                var priceForOneHour = (cargo.getCargoStorage().getPrice() / HOURS_PER_DAY);

                if (hoursAfterExpiringFreeDays > 0) {
                    return hoursAfterExpiringFreeDays * priceForOneHour * cargo.getIncomeCargo().getTotalVolume();
                }
            }
        }
        return 0L;
    }
}
