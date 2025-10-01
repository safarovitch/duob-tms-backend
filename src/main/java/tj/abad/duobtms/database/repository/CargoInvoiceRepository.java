package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tj.abad.duobtms.database.model.CargoInvoice;

public interface CargoInvoiceRepository extends JpaRepository<CargoInvoice, Long> {
}
