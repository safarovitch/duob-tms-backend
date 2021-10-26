package tj.abad.duobtms.database.repository.application;

import tj.abad.duobtms.database.model.application.ApplicationCargoIssue;

import java.util.List;
import java.util.Optional;

//@Repository
public interface ApplicationCargoIssueRepository extends ApplicationBasedRepository<ApplicationCargoIssue> {
    List<ApplicationCargoIssue> findAllBySyncDateIsGreaterThan(Long syncDate);

    Optional<ApplicationCargoIssue> findBySyncId(String syncId);
}
