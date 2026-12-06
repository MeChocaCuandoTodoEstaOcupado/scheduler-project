package umss.edu.schedule.groups;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Collection;


@RepositoryRestResource(path = "groups")
public interface GroupRepository extends JpaRepository<Group, Long> {
  Collection<? extends Group> findAllBySubjectId(Long subjectId);

  Group findByIdAndSubjectId(Long id, Long subjectId);

  Group findByCode(String code);
}
