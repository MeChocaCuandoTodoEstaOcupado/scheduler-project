package umss.edu.schedule.security;

import lombok.Builder;
import lombok.Getter;
import umss.edu.schedule.users.User;

@Getter
@Builder
public class LoginResponse {
    private User user;
    private String token;
}   
