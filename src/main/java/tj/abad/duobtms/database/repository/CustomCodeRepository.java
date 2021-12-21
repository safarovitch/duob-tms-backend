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
    @Query(nativeQuery = true, value = "select cc.id,cc.deleted,cc.code,cc.price, cc.vat,cc.description, cc.unit, cc.product_id as productId,cc.base_rate as baseRate,cc.total_price as totalPrice,cc.updated_date as updatedDate from customs_codes cc where cc.updated_date>= :updated")
    List<CustomsCodeProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    CustomCode getByDefaultValueIsTrueAndProductIs(Product product);
}
