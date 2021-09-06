package tj.abad.duobtms.sync.projection;

import java.time.LocalDateTime;

public interface CommonProjection {
    Long getId();

    boolean isDeleted();

    LocalDateTime getCreatedDate();

    LocalDateTime getUpdatedDate();
}
