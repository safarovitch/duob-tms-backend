package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.CustomCode;
import tj.abad.duobtms.database.model.Product;
import tj.abad.duobtms.sync.projection.CustomsCodeProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface CustomCodeRepository extends JpaRepository<CustomCode, Long>, JpaSpecificationExecutor<CustomCode> {
    @Query(value = "select cc.*, cc.updated_date as updatedDate from customs_codes cc " +
            "where cc.updated_date>= :updated order by cc.updated_date", nativeQuery = true)
    List<CustomsCodeProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    <T> List<T> findAllProjectedBy(Class<T> projection);

    CustomCode findFirstByCode(String code);

    CustomCode getByDefaultValueIsTrueAndProductIs(Product product);


}
