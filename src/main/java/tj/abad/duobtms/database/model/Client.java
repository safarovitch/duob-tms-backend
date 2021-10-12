package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "clients")
public class Client extends User {
    @Column(columnDefinition = "numeric(10, 2)")
    private double balance;
    private double placeNumber;
    private double amount;
    private String birthdate;
    private String address;
    private String phoneNumber;

    @OneToMany(mappedBy = "client")
    private List<IncomeCargo> clientIncomeCargos = new ArrayList<>();

    @Builder(builderMethodName = "clientBuilder")
    public Client(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name, String username,
                  String code, String password, String avatar, Set<Role> roles, double balance, double placeNumber, double amount,
                  String birthdate, String address, String phoneNumber, List<IncomeCargo> clientIncomeCargos) {
        super(id, deleted, createdDate, updatedDate, name, username, code, password, avatar, roles);
        this.balance = balance;
        this.placeNumber = placeNumber;
        this.amount = amount;
        this.birthdate = birthdate;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.clientIncomeCargos = clientIncomeCargos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Client client = (Client) o;
        return Objects.equals(phoneNumber, client.phoneNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode());
    }
}
