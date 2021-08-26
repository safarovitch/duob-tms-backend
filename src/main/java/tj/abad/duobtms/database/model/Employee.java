package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@Entity
@Table(name = "employees")
public class Employee extends User {
    private String phoneNumber;
    private String birthdate;
    private String address;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    @Builder(builderMethodName = "employeeBuilder")
    public Employee(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name,
                    String username, String code, String password, String avatar, String phoneNumber,
                    String birthdate, String address, Warehouse warehouse) {
        super(id, deleted, createdDate, updatedDate, name, username, code, password, avatar);
        this.phoneNumber = phoneNumber;
        this.birthdate = birthdate;
        this.address = address;
        this.warehouse = warehouse;
    }
}
