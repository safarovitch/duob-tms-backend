package tj.abad.duobtms.sync.projection;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

public interface CommonProjection {
    Long getId();

    boolean isDeleted();

    @JsonIgnore
    LocalDateTime getUpdatedDate();

    default Long getSyncDate() {
        return getUpdatedDate()
                .toInstant(ZoneOffset.of(Clock.systemUTC().getZone().getId())).toEpochMilli();
    }
}
