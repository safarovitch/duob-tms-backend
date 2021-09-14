package tj.abad.duobtms.database.model;


import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "drivers")
@SQLDelete(sql = "UPDATE drivers SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Driver extends AbstractEntity {
    @Column(unique = true)
    private String name;
    private String phoneNumber;
    private String address;

    @Builder(builderMethodName = "driverBuilder")
    public Driver(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name, String phoneNumber, String address) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public void apply(Driver newDriver) {
        setId(newDriver.getId());
        setName(newDriver.getName());
        setPhoneNumber(newDriver.getPhoneNumber());
        setAddress(newDriver.getAddress());
    }
}
