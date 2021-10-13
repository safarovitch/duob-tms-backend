package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import tj.abad.duobtms.database.model.Client;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.request.AuthenticationRequest;
import tj.abad.duobtms.response.AuthenticationResponse;
import tj.abad.duobtms.security.UserDetailsAdapter;
import tj.abad.duobtms.utils.JwtTokenUtil;

import javax.validation.Valid;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
public class JwtAuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenUtil jwtTokenUtil;

    @PostMapping(value = "authenticate", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ResponseEntity<AuthenticationResponse> authentication(@Valid AuthenticationRequest authRequest) {
        var authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
        var user = (UserDetailsAdapter) authentication.getPrincipal();
        var jwt = jwtTokenUtil.generateToken(user);
        var employee = user.getUser() instanceof Employee ? (Employee) user.getUser() : null;
        var client = user.getUser() instanceof Client ? (Client) user.getUser() : null;
        return ResponseEntity.ok(new AuthenticationResponse(jwt, user.getUser().getId(), user.getUser().getName(), user.getUser().getAvatar(),
                user.getAuthorities().stream().map(e -> e.getAuthority()).collect(Collectors.toList()), employee != null ? employee.getWarehouse().getId() : null, client != null ? client.getBalance() : null));
    }

}
