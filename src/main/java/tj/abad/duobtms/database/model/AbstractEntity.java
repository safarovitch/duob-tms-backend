package tj.abad.duobtms.database.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@MappedSuperclass
@EntityListeners(EntityToPersistListener.class)
public abstract class AbstractEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private boolean deleted = Boolean.FALSE;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}

class EntityToPersistListener {
    @PrePersist
    public void prePersist(AbstractEntity entity) {
        entity.setCreatedDate(LocalDateTime.now());
        entity.setUpdatedDate(LocalDateTime.now());
    }

    @PreUpdate
    @PostUpdate
    public void preUpdate(AbstractEntity entity) {
        entity.setUpdatedDate(LocalDateTime.now());
    }

    @PreRemove
    @PostRemove
    public void preDelete(AbstractEntity entity) {
        entity.setUpdatedDate(LocalDateTime.now());
    }
}
