package tj.abad.duobtms.database.model;

import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "users")
@SQLDelete(sql = "UPDATE users SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class User extends AbstractEntity {
    private String name;
    @Column(unique = true)
    private String username;
    @Column(unique = true)
    private String code;
    private String password;
    private String avatar;
    @ManyToMany(fetch = FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(name = "users_roles", joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles = new HashSet<>();

    @OneToMany(mappedBy = "client")
    private List<IncomeCargo> clientIncomeCargos = new ArrayList<>();

    @OneToMany(mappedBy = "createdBy")
    private List<IncomeCargo> employeeIncomeCargos = new ArrayList<>();

    @Builder(builderMethodName = "userBuilder")
    public User(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name,
                String username, String code, String password, String avatar) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
        this.username = username;
        this.code = code;
        this.password = password;
        this.avatar = avatar;
    }

    public void addRole(Role role) {
        this.roles.add(role);
        role.getUsers().add(this);
    }

    public void removeRole(Role role) {
        this.roles.remove(role);
        role.getUsers().remove(this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        User user = (User) o;
        return username.equals(user.username) &&
                code.equals(user.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), username, code);
    }
}
