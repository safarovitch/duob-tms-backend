package tj.abad.duobtms.database.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "users")
public class User extends AbstractEntity {
    private String name;
    @Column(unique = true)
    private String username;
    private String code;
    private String password;
    @ManyToMany(mappedBy = "users", fetch = FetchType.EAGER, cascade = {CascadeType.MERGE, CascadeType.PERSIST})
    private Set<Role> roles = new HashSet<>();

    @Builder(builderMethodName = "userBuilder")
    public User(Long id, Boolean deleted, Date createdDate, Date updatedDate, String name, String username,
                String code, String password, Set<Role> roles) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
        this.username = username;
        this.code = code;
        this.password = password;
        this.roles = roles;
    }

    public void addRole(Role role) {
        this.roles.add(role);
        role.getUsers().add(this);
    }

    public void removeRole(Role role) {
        this.roles.remove(role);
        role.getUsers().remove(this);
    }

}
