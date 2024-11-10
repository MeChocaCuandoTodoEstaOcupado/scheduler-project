package umss.edu.schedule.degree;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "degrees")
public interface DegreeRepository extends JpaRepository<Degree, Long> {
  Degree findByCode(String code);
}
