package tj.abad.duobtms.database.model;


import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "truckTypes")
@SQLDelete(sql = "UPDATE truckTypes SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class TruckType extends AbstractEntity {

    private String name;

    @Builder(builderMethodName = "truckTypeBuilder")
    public TruckType(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
    }
}
