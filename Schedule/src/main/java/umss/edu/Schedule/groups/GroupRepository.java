package umss.edu.Schedule.groups;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "groups")
public interface GroupRepository extends JpaRepository<Group, Long> {
}
