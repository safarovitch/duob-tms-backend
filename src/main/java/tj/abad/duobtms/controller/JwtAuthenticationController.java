package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.request.AuthenticationRequest;
import tj.abad.duobtms.response.AuthenticationResponse;
import tj.abad.duobtms.security.UserDetailsAdapter;
import tj.abad.duobtms.security.UserDetailsServiceImpl;
import tj.abad.duobtms.utils.JwtTokenUtil;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@Slf4j
public class JwtAuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsServiceImpl userDetailsService;
    private final JwtTokenUtil jwtTokenUtil;

    @PostMapping(value = "authenticate", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ResponseEntity<AuthenticationResponse> authentication(@Valid AuthenticationRequest authRequest,
                                                                 HttpServletRequest request) {
        if (request.getHeader("User-Agent").startsWith("okhttp")) {
            var user = userDetailsService.loadUserByUsername(authRequest.getUsername());

            if (user.getAuthorities().stream().noneMatch(e -> roles().contains(e))){
              throw new BadCredentialsException("User hasn't permission");
            }
        }

        try {
            var authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
            var user = (UserDetailsAdapter) authentication.getPrincipal();
            var employee = (user.getUser() instanceof Employee) ? ((Employee) user.getUser()) : null;
            var warehouseId = (employee != null && employee.getWarehouse() != null) ? employee.getWarehouse().getId() : null;
            var jwt = jwtTokenUtil.generateToken(user);
            return ResponseEntity.ok(new AuthenticationResponse(jwt, user.getUser().getId(), user.getUser().getName(), user.getUser().getAvatar(),
                    user.getAuthorities().stream().map(e -> e.getAuthority()).collect(Collectors.toList()), warehouseId));
        } catch (AuthenticationException exception) {
            log.error("Login user is failed");
            throw new BadCredentialsException("Введен неверный логин или пароль");
        }

    }

    private List<SimpleGrantedAuthority> roles() {
        return List.of(
                new SimpleGrantedAuthority("ADMIN"),
                new SimpleGrantedAuthority("WAREHOUSEMAN"),
                new SimpleGrantedAuthority("MANAGER")
        );
    }

}
