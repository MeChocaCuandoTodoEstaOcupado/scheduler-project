package umss.edu.schedule.security;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import umss.edu.schedule.users.User;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
  private final AuthService authService;

  @PostMapping("/login")
  public ResponseEntity<LoginResponse> login(@RequestBody @Validated LoginRequest request) {
    var response = authService.attemptLogin(request.getEmail(), request.getPassword());
    if (response == null) {
      throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);           
    }
    return ResponseEntity.status(HttpStatus.OK).body(response);
  }

  @PostMapping("/sign-up")
  public ResponseEntity<User> signUp(@AuthenticationPrincipal UserPrincipal principal,
                                     @RequestBody @Validated SignInRequest request) {
    var user = authService.SignUpUser(principal, request);
    if (user == null) {
      throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
    }
    return ResponseEntity.status(HttpStatus.CREATED).body(user);
  }
}
