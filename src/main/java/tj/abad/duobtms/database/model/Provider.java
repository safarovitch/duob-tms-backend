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
@Table(name = "providers")
@SQLDelete(sql = "UPDATE providers SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Provider extends AbstractEntity {
    private String name;
    @Column(unique = true)
    private String code;
    private String address;
    private String phoneNumber;

    public void apply(Provider newProvider) {
        setId(newProvider.getId());
        setName(newProvider.getName());
        setCode(newProvider.getCode());
        setAddress(newProvider.getAddress());
        setPhoneNumber(newProvider.getPhoneNumber());
    }

    @Builder(builderMethodName = "providerBuilder")
    public Provider(Long id, boolean deleted, LocalDateTime createdDate,
                    LocalDateTime updatedDate, String name, String code, String address,
                    String phoneNumber) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
        this.code = code;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }
}

