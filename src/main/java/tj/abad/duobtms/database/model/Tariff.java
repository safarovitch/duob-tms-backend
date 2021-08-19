//package tj.abad.duobtms.database.model;
//
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import org.hibernate.annotations.SQLDelete;
//import org.hibernate.annotations.Where;
//
//import javax.persistence.Column;
//import javax.persistence.Entity;
//import javax.persistence.Table;
//
//@Data
//@NoArgsConstructor
//@Entity
//@Table(name = "tariffs")
//@SQLDelete(sql = "UPDATE tariffs SET deleted = true WHERE id=?")
//@Where(clause = "deleted = false")
//public class Tariff {
//    private String name;
//    @Column(columnDefinition = "TEXT")
//    private String description;
//
////    private double
//}
