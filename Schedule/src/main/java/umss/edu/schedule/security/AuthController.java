package umss.edu.schedule.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import umss.edu.schedule.users.Role;
import umss.edu.schedule.users.User;
import umss.edu.schedule.users.UserService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
  private final AuthService authService;
  private final UserService userService;

  @PostMapping("/login")
  public LoginResponse login(@RequestBody @Validated LoginRequest request) {
    return authService.attemptLogin(request.getEmail(), request.getPassword());
  }

  @PostMapping("/sign-in")
  public User signIn(@AuthenticationPrincipal UserPrincipal principal,
                     @RequestBody @Validated SignInRequest request) {
    if (principal != null) {
      System.out.println(principal.getAuthorities());
      if (principal.getAuthorities().stream()
          .anyMatch(a -> a.getAuthority().equals("ROLE_"+Role.ADMIN))) {
        return authService.SignInUser(request);
      }
    }
    return new User();
  }
}
