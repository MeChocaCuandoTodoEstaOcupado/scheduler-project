package umss.edu.schedule.groups;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import umss.edu.schedule.evolver_core.SimpleGroup;
import umss.edu.schedule.evolver_core.SimplePeriod;
import umss.edu.schedule.periods.Period;
import umss.edu.schedule.periods.PeriodRepository;
import umss.edu.schedule.subject.Subject;
import umss.edu.schedule.subject.SubjectRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class GroupService {

  @Autowired
  private SubjectRepository subjectRepository;
  @Autowired
  private GroupRepository groupRepository;
  @Autowired
  private PeriodRepository periodRepository;

  /**
   *
   * @param preferences student preferences to take in count
   * @return List of valid groups to use
   */
  public List<SimpleGroup> getSelectedGroups(StudentPreference preferences) {
    var subjectsSelected = subjectRepository.findAllById(preferences.getSubjects());
    Set<GroupPriority> prioritized = preferences.getPrioritizedGroups();
    var groupsSelected = new ArrayList<SimpleGroup>();
    for (Subject subject : subjectsSelected) {
      var groups = groupRepository.findAllBySubjectId(subject.getId());
      boolean havePriorityGroups = prioritized.stream().anyMatch(p -> subject.getId().equals(p.getSubjectId()) &&
          p.getLevel().equals(PriorityLevel.PREFERRED));
      for (Group group : groups) {
        if (prioritized.stream().anyMatch(p -> !p.getGroupId().equals(group.getId()) &&
            subject.getId().equals(p.getSubjectId()) &&
            p.getLevel().equals(PriorityLevel.REQUIRED))) {
          continue;
        }
        Long teacherId = group.getTeacher() == null ? 0 : group.getTeacher().getId();
        var simpleGroup = new SimpleGroup(group.getId(), group.getCode(),
            group.getSubject().getId(), teacherId);
        var periods = periodRepository.findAllByGroupId(group.getId());
        for (Period p : periods)
          simpleGroup.addPeriod(new SimplePeriod(p.getDay(), p.getStartTime(), p.getEndTime()));
        if (havePriorityGroups) {
          simpleGroup.setCheckPriority(true);
        }
        if (prioritized.stream().anyMatch(p -> p.getGroupId().equals(group.getId()) &&
            subject.getId().equals(p.getSubjectId()) &&
            p.getLevel().equals(PriorityLevel.PREFERRED))) {
          simpleGroup.setPriority(true);
        }
        groupsSelected.add(simpleGroup);
      }
    }
    return groupsSelected;
  }
}
