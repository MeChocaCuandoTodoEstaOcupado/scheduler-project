package umss.edu.schedule.groups;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import umss.edu.schedule.evolver_core.SimpleGroup;
import umss.edu.schedule.evolver_core.SimplePeriod;
import umss.edu.schedule.periods.Period;
import umss.edu.schedule.periods.PeriodRepository;
import umss.edu.schedule.periods.PeriodService;
import umss.edu.schedule.subject.Subject;
import umss.edu.schedule.subject.SubjectRepository;
import umss.edu.schedule.teachers.TeacherService;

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
  @Autowired
  private PeriodService periodService;
  @Autowired
  private TeacherService teacherService;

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
          simpleGroup.addPeriod(new SimplePeriod(p.getDay(), p.getStart(), p.getEnd()));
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

  public boolean saveGroups(List<Group> groups) {
    groups.forEach(group -> {
      var savedGroup = groupRepository.findByCode(group.getCode());
      if (savedGroup != null) {
        group.setId(savedGroup.getId());
      }
      var savedTeacher = teacherService.saveTeacher(group.getTeacher());
      group.getTeacher().setId(savedTeacher.getId());
      savedGroup = groupRepository.save(group);
      var periods = group.getPeriods();
      if (periods != null && !periods.isEmpty()) {
        savedGroup.setPeriods(null);
        Group finalSavedGroup = savedGroup;
        periods.forEach(period -> period.setGroup(finalSavedGroup));
        periodService.savePeriods(periods);
      }
    });
    return false;
  }
}
