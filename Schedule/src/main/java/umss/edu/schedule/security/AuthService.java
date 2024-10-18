package umss.edu.schedule.security;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import umss.edu.schedule.users.Role;
import umss.edu.schedule.users.User;
import umss.edu.schedule.users.UserRepository;

@Service
@RequiredArgsConstructor
public class AuthService {
  private final JwtIssuer jwtIssuer;
  private final AuthenticationManager authenticationManager;
  private final RegistrationProperties regProperties;
  @Autowired
  private UserRepository userRepository;
  @Autowired
  private PasswordEncoder passwordEncoder;

  public LoginResponse attemptLogin(String email, String password) {
    var authentication = authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(email, password)
    );
    SecurityContextHolder.getContext().setAuthentication(authentication);
    var principal = (UserPrincipal) authentication.getPrincipal();

    var token = jwtIssuer.issue(JwtIssuer.Request.builder()
        .userId(principal.getUserId())
        .email(principal.getEmail())
        .roles(principal.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList())
        .build());
    var user = userRepository.findByEmail(email);
    return user.map(value -> LoginResponse.builder()
      .user(value)
      .token(token)
      .build()).orElse(null);
  }

  public User SignUpUser(UserPrincipal principal, SignInRequest request) {
    if (principal != null) {
      if (principal.getAuthorities().stream()
        .anyMatch(a -> a.getAuthority().equals("ROLE_"+ Role.ADMIN))) {
        return userRepository.save(createUser(request));
      }
    }
    if (regProperties.isAllowAutoRegistration()
        && regProperties.getAllowedRolesAutoRegistration().contains(request.getRole().toString())) {
      return userRepository.save(createUser(request));
    }
    return null;
  }

  private User createUser(SignInRequest request) {
    var newUser = new User();
    newUser.setEmail(request.getEmail());
    newUser.setPassword(passwordEncoder.encode(request.getPassword()));
    newUser.setRole(request.getRole());
    return newUser;
  }
}
