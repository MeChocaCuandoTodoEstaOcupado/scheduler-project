package umss.edu.schedule.security;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import umss.edu.schedule.users.User;
import umss.edu.schedule.users.UserRepository;

@Service
@RequiredArgsConstructor
public class AuthService {
  private final JwtIssuer jwtIssuer;
  private final AuthenticationManager authenticationManager;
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
    return LoginResponse.builder()
        .user(user.get())
        .token(token)
        .build();
  }


  public User SignInUser(SignInRequest request) {
    var newUser = new User();
    newUser.setEmail(request.getEmail());
    newUser.setPassword(passwordEncoder.encode(request.getPassword()));
    newUser.setRole(request.getRole());
    return userRepository.save(newUser);
  }
}
