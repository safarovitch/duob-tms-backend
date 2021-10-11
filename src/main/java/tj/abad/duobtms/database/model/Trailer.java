package tj.abad.duobtms.database.model;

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

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "truck_id")
    private Truck truck;
    @Column(unique = true)
    private String number;
    private Double liftingCapacity;
    private Double totalBodyCapacity;

    @Builder(builderMethodName = "trailerBuilder")
    public Trailer(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, Truck truck,
                   String number, Double liftingCapacity, Double totalBodyCapacity) {
        super(id, deleted, createdDate, updatedDate);
        this.truck = truck;
        this.number = number;
        this.liftingCapacity = liftingCapacity;
        this.totalBodyCapacity = totalBodyCapacity;
    }

    public void apply(TrailerDto trailerDto) {
        setNumber(trailerDto.getNumber());
        setLiftingCapacity(trailerDto.getLiftingCapacity());
        setTotalBodyCapacity(trailerDto.getTotalBodyCapacity());
    }
}
