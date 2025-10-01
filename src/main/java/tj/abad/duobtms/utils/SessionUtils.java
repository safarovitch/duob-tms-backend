package tj.abad.duobtms.utils;

import org.springframework.security.core.context.SecurityContextHolder;
import tj.abad.duobtms.database.model.Client;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.database.model.User;
import tj.abad.duobtms.security.UserDetailsAdapter;

import java.util.List;

public class SessionUtils {
    public static User currentUser() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof UserDetailsAdapter) {
            return ((UserDetailsAdapter) authentication.getPrincipal()).getUser();
        }
        return null;
    }

    public static Employee currentEmployee() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof UserDetailsAdapter) {
            return (Employee) ((UserDetailsAdapter) authentication.getPrincipal()).getUser();
        }
        return null;
    }
    public static Client currentClient() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof UserDetailsAdapter) {
            return (Client) ((UserDetailsAdapter) authentication.getPrincipal()).getUser();
        }
        return null;
    }

    public static boolean isAdmin(User user) {
        return user.getRoles()
                .stream()
                .anyMatch(u -> u.getName().equals("ADMIN"));
    }

    public static boolean isEmployee(User user) {
        return user.getRoles()
                .stream()
                .anyMatch(u -> List.of("MANAGER", "WAREHOUSEMAN", "CASHIER", "ENGINEER").contains(u.getName()));
    }

    public static boolean isClient(User user) {
        return user.getRoles()
                .stream()
                .anyMatch(u -> u.getName().equals("CLIENT"));
    }
}
