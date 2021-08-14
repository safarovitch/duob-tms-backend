package tj.abad.duobtms.database.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "providers")
public class Provider extends AbstractEntity{

    private String name;
    private String code;
    private String address;
    private String phoneNumber;

}
