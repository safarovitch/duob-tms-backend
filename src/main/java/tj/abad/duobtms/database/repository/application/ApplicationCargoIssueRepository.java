package tj.abad.duobtms.database.repository.application;

import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.application.ApplicationCargoIssue;

import java.util.List;
import java.util.Optional;

public interface ApplicationCargoIssueRepository extends ApplicationBasedRepository<ApplicationCargoIssue> {

    @Query(nativeQuery = true, value = "select a.*, aci.sync_id, aci.sync_date, aci.client_id, aci.number_vehicle, aci.credit from application_cargo_issues aci inner join applications a on a.id = aci.id where aci.sync_date >= :syncDate")
    List<ApplicationCargoIssue> findAllBySyncDateIsGreaterThan(Long syncDate);

    Optional<ApplicationCargoIssue> findBySyncId(String syncId);
}
