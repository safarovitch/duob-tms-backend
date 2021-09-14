package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import tj.abad.duobtms.dto.TrailerDto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDateTime;

@Data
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

    @Builder(builderMethodName = "trailerBuilder")
    public Trailer(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String number, Double liftingCapacity, Double totalBodyCapacity) {
        super(id, deleted, createdDate, updatedDate);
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
