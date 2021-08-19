package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Set;

@Data
@NoArgsConstructor
@Entity
@Table(name = "employees")
public class Employee extends User {
    private String phoneNumber;
    private String birthdate;
    private String address;

    @Builder(builderMethodName = "employeeBuilder")
    public Employee(Long id, Boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name, String username, String email, String code, String password,
                    Set<Role> roles, String phoneNumber, String birthdate, String address) {
        super(id, deleted, createdDate, updatedDate, name, username, code, password, roles);
        this.phoneNumber = phoneNumber;
        this.birthdate = birthdate;
        this.address = address;
    }

}
