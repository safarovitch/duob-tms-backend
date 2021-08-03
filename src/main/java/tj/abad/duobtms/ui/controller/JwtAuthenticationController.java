package tj.abad.duobtms.ui.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tj.abad.duobtms.security.UserDetailsAdapter;
import tj.abad.duobtms.ui.request.AuthenticationRequest;
import tj.abad.duobtms.ui.response.AuthenticationResponse;
import tj.abad.duobtms.utils.JwtTokenUtil;

@RestController
@RequiredArgsConstructor
public class JwtAuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenUtil jwtTokenUtil;

    @PostMapping("authenticate")
    public ResponseEntity<AuthenticationResponse> authentication(@RequestBody AuthenticationRequest authRequest) {
        try {
            var authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
            var user = (UserDetailsAdapter) authentication.getPrincipal();
            var jwt = jwtTokenUtil.generateToken(user);
            return ResponseEntity.ok(new AuthenticationResponse(jwt, user.getUser().getId(), user.getUsername()));

        } catch (BadCredentialsException exception) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

}
