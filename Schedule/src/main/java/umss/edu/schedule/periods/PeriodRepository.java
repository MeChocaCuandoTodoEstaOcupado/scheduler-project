package umss.edu.schedule.periods;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Collection;

@RepositoryRestResource(path = "periods")
public interface PeriodRepository extends JpaRepository<Period, Long> {
    Collection<? extends Period> findAllByGroupId(Long id);
}
