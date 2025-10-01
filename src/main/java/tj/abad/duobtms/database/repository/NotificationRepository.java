package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Notification;
import tj.abad.duobtms.database.projection.NotificationPrivatedResponse;

import java.time.LocalDateTime;

public interface NotificationRepository extends JpaRepository<Notification, Long>, JpaSpecificationExecutor<Notification> {

    @Query(nativeQuery = true, value = "select distinct n.message, u.name, n.created_date as createdDate\n" +
            "from notifications n\n" +
            "         inner join employees e on e.id = n.employee_id\n" +
            "         inner join users u on e.id = u.id\n" +
            "         where n.type=0 and (n.created_date >= :start and n.created_date <= :end)\n " +
            "order by n.created_date desc", countQuery = "select count(*) from (select distinct n.message, u.name, n.created_date as createdDate\n" +
            "from notifications n\n" +
            "         inner join employees e on e.id = n.employee_id\n" +
            "         inner join users u on e.id = u.id\n" +
            "         where n.type=0 and (n.created_date >= :start and n.created_date <= :end)) t ")
    Page<NotificationPrivatedResponse> findDistinctByCreatedDateBetween(LocalDateTime start, LocalDateTime end, Pageable pageable);
}