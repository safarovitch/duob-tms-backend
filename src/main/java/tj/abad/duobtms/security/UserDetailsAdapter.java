package tj.abad.duobtms.security;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import tj.abad.duobtms.database.model.Role;
import tj.abad.duobtms.database.model.User;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@RequiredArgsConstructor
public class UserDetailsAdapter implements UserDetails {
    private final User user;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return getAuthorities(user.getRoles());
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    private Collection<GrantedAuthority> getAuthorities(Set<Role> roles) {
        return roles.stream()
                .map(e -> new SimpleGrantedAuthority(e.getName()))
                .collect(Collectors.toSet());
    }
}
