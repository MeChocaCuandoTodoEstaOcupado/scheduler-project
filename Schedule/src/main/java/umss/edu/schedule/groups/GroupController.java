package umss.edu.schedule.groups;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import umss.edu.schedule.evolver_core.Evolver;
import umss.edu.schedule.evolver_core.SimpleGroup;
import umss.edu.schedule.evolver_core.SimplePeriod;
import umss.edu.schedule.periods.Period;
import umss.edu.schedule.periods.PeriodRepository;
import umss.edu.schedule.subject.Subject;
import umss.edu.schedule.subject.SubjectRepository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * Group controller containing customize rest api endpoints
 *
 * @author Nicolas Rios
 *
 */
@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
public class GroupController {

  @Autowired
  private SubjectRepository subjectRepository;
  @Autowired
  private GroupRepository groupRepository;
  @Autowired
  private PeriodRepository periodRepository;

  /**
   * rest endpoint to calculate recommended optimal groups given student preferences
   * @param preferences student preference to use to find optimal schedule of group
   * @return List of groups that represent optimal schedule
   */
  @PostMapping("/groups/exec/generateRecommendation")
  public List<Group> getRecommendation(@RequestBody StudentPreference preferences) {
    var subjectsSelected = subjectRepository.findAllById(preferences.getSubjects());
    var groupsSelected = new ArrayList<SimpleGroup>();
    for (Subject subject : subjectsSelected) {
      var groups = groupRepository.findAllBySubjectId(subject.getId());
      for (Group group : groups) {
        Long teacherId = group.getTeacher() == null ? 0 : group.getTeacher().getId();
        var simpleGroup = new SimpleGroup(group.getId(), group.getNumber(),
            group.getSubject().getId(), teacherId);
        var periods = periodRepository.findAllByGroupId(group.getId());
        for (Period p : periods)
          simpleGroup.addPeriod(new SimplePeriod(p.getDay(), p.getStartTime(), p.getEndTime()));
        groupsSelected.add(simpleGroup);
      }
    }

    var a = Evolver.evolve(groupsSelected, 5);
    System.out.println("Best:");  
    System.out.println(a.fitness());
    List<Long> result = a.genotype().chromosome().stream()
        .mapToLong(g -> {
          return g.allele().getId();
        }).boxed().toList();

    List<Group> groups = groupRepository.findAllById(result);
    groups.forEach(group -> {group.setPeriods(new HashSet<>(periodRepository.findAllByGroupId(group.getId())));});
    return groups;
  }
}
