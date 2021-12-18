package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.Product;
import tj.abad.duobtms.sync.projection.ProductProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {
    List<ProductProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    Product getByDefaultValueIsTrue();
}
