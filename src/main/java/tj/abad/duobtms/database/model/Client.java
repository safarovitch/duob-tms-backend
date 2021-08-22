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
@Table(name = "clients")
public class Client extends User {
    private double balance;
    private double placeNumber;
    private double amount;
    private String birthDate;
    private String address;
    private String phoneNumber;

    @Builder(builderMethodName = "clientBuilder")
    public Client(Long id, Boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name, String username, String code, String password, String avatar, Set<Role> roles, double balance, double placeNumber, double amount, String birthDate, String address, String phoneNumber) {
        super(id, deleted, createdDate, updatedDate, name, username, code, password, avatar, roles);
        this.balance = balance;
        this.placeNumber = placeNumber;
        this.amount = amount;
        this.birthDate = birthDate;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }
}
