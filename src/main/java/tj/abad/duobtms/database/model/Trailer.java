package tj.abad.duobtms.database.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import tj.abad.duobtms.dto.TrailerDto;

import javax.persistence.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "trailers")
@SQLDelete(sql = "UPDATE trailers SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Trailer extends AbstractEntity {
    @Column(unique = true)
    private String number;
    private Double liftingCapacity;
    private Double totalBodyCapacity;
    @JsonIgnore
    @OneToOne(mappedBy = "trailer", fetch = FetchType.LAZY)
    private Truck truck;

    @Builder(builderMethodName = "trailerBuilder")
    public Trailer(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String number,
                   Double liftingCapacity, Double totalBodyCapacity) {
        super(id, deleted, createdDate, updatedDate);
        this.number = number;
        this.liftingCapacity = liftingCapacity;
        this.totalBodyCapacity = totalBodyCapacity;
    }
}
