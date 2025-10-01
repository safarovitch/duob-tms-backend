package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.InvoicePerson;
import tj.abad.duobtms.database.model.InvoicePersonType;
import tj.abad.duobtms.response.InvoicePersonProjection;

import java.util.List;

public interface InvoicePersonRepository extends JpaRepository<InvoicePerson, Long>,
        JpaSpecificationExecutor<InvoicePerson> {
    List<InvoicePersonProjection> findAllBy();
}
