package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Product;
import tj.abad.duobtms.sync.projection.ProductProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {
    @Query(value = "select p.*, p.updated_date as updatedDate from products p where p.updated_date >= :updated order by p.updated_date", nativeQuery = true)
    List<ProductProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    <T> List<T> findAllProjectedBy(Class<T> tClass);

    Product findFirstByName(String name);

    Product getByDefaultValueIsTrue();
}
