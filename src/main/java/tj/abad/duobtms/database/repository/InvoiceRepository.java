package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Invoice;
import tj.abad.duobtms.response.InvoiceProjection;

import java.time.LocalDateTime;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    Page<InvoiceProjection> findAllByCreatedDateBetweenOrderByRoadAscUpdatedDateAscCopyAsc(LocalDateTime from, LocalDateTime to, Pageable pageable);

    @Query("SELECT i FROM Invoice i WHERE i.id = :id")
    InvoiceProjection getInvoice(Long id);
}
