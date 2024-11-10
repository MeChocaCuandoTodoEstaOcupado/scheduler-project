package umss.edu.schedule.periods;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import umss.edu.schedule.groups.Group;

import java.util.List;

@Service
public class PeriodService {

  @Autowired
  private PeriodRepository periodRepository;

  public boolean savePeriods(List<Period> periods) {
    periods.forEach(period -> {
      var savedPeriods = periodRepository.findAllByGroupId(period.getGroup().getId());
      if (savedPeriods != null && !savedPeriods.isEmpty()) {
        periodRepository.deleteAll(savedPeriods);
      }
      periodRepository.save(period);
    });
    return false;
  }
}
