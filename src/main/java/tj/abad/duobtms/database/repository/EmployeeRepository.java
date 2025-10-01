package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.database.model.EmployeeAccount;
import tj.abad.duobtms.response.EmployeeAccountProjection;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long>, JpaSpecificationExecutor<Employee> {

    @Query("select distinct e from Employee e join e.roles r where r.name = 'ADMIN'")
    Employee findFirstWithRoleAdmin();

    <T> List<T> findBy(Class<T> projection);

    @Query(value = "select distinct e from Employee e join fetch e.roles r where e.warehouse.id = :warehouseId and r.name = :roleName")
    Optional<Employee> findFirstByWarehouseIdAndRolesContains(@Param("warehouseId") Long warehouseId, @Param("roleName") String roleName);

    boolean existsByWarehouseIdAndId(Long warehouseId, Long id);

    List<EmployeeAccountProjection> findAllByAccountabilityTrueOrderById();
}
