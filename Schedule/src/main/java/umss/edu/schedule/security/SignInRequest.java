package umss.edu.schedule.security;

import lombok.Builder;
import lombok.Getter;
import umss.edu.schedule.users.Role;

@Getter
@Builder
public class  SignInRequest {
  private final String email;
  private final String password;
  private final Role role;
}
