package umss.edu.schedule.security;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Role;

import java.time.Duration;
import java.util.List;

@Getter
@Setter
@Configuration
@ConfigurationProperties("security.registration")
public class RegistrationProperties {
  private boolean allowAutoRegistration;
  private List<String> allowedRolesAutoRegistration;
}
