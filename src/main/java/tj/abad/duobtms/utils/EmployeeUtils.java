package tj.abad.duobtms.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tj.abad.duobtms.database.model.EmployeeAccount;

import java.util.List;

@Component
@RequiredArgsConstructor
public class EmployeeUtils {

    public long getCountOfUncheckedApplications(List<EmployeeAccount> employeeAccountList) {
        var currentUser = SessionUtils.currentEmployee();
        assert currentUser != null;
        if (currentUser.getRoles().stream().anyMatch(it -> it.getName().equals("CASHIER"))) {
            return employeeAccountList.stream().filter(it -> !it.isCashierConfirmation()).count();
        } else if (currentUser.getRoles().stream().anyMatch(it -> it.getName().equals("ADMIN"))) {
            return employeeAccountList.stream().filter(it -> !it.isAdminConfirmation()).count();
        }
        return 0L;
    }
}
