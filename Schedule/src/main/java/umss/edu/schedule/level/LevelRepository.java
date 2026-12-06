package umss.edu.schedule.level;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "levels")
public interface LevelRepository extends JpaRepository<Level, Long> {
  Level findByCode(String code);
}
