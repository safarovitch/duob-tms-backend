package tj.abad.duobtms.database.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Setter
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AbstractEntity that = (AbstractEntity) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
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
