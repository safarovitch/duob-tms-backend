package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Table(name = "cargo_storages")
@Entity
@SQLDelete(sql = "UPDATE cargo_storages SET deleted = true WHERE id = ?")
@Where(clause = "deleted = false")
public class CargoStorage extends AbstractEntity {

    private double price;
    private int freeTime;

    @OneToMany(mappedBy = "cargoStorage")
    private List<Cargo> cargos;

    @Builder(builderMethodName = "storageBuilder")
    public CargoStorage(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, Double price,
                        int freeTime, List<Cargo> cargos) {
        super(id, deleted, createdDate, updatedDate);
        this.price = price;
        this.freeTime = freeTime;
        this.cargos = cargos;
    }
}