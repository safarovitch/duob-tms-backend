package tj.abad.duobtms.database.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@MappedSuperclass
@EntityListeners(EntityToPersistListener.class)
public abstract class AbstractEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Boolean deleted = Boolean.FALSE;
    private Date createdDate;
    private Date updatedDate;
}

class EntityToPersistListener {
    @PrePersist
    public void prePersist(AbstractEntity entity) {
        entity.setCreatedDate(new Date());
        entity.setUpdatedDate(new Date());
    }

    @PreUpdate
    @PostUpdate
    public void preUpdate(AbstractEntity entity) {
        entity.setUpdatedDate(new Date());
    }
}
