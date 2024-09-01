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
    List<String[]> prioritized = new ArrayList<>();
    var groupsSelected = new ArrayList<SimpleGroup>();
    for (String group : preferences.getPrioritizedGroups()) {
      try {
        var ids = group.split(":");
        prioritized.add(ids);
      } catch (Exception e) { System.out.println(e);}
    }
    for (Subject subject : subjectsSelected) {
      var groups = groupRepository.findAllBySubjectId(subject.getId());
      boolean havePriorityGroups = false;
      if (prioritized.stream().anyMatch(p -> subject.getId().equals(Long.valueOf(p[1])) &&
          p[2].equals("0"))) {
        havePriorityGroups = true;
      }
      for (Group group : groups) {
        if (prioritized.stream().anyMatch(p -> Long.valueOf(p[0]).equals(group.getId()) &&
            subject.getId().equals(Long.valueOf(p[1])) &&
            p[2].equals("1"))) {
          continue;
        }
        Long teacherId = group.getTeacher() == null ? 0 : group.getTeacher().getId();
        var simpleGroup = new SimpleGroup(group.getId(), group.getNumber(),
            group.getSubject().getId(), teacherId);
        var periods = periodRepository.findAllByGroupId(group.getId());
        for (Period p : periods)
          simpleGroup.addPeriod(new SimplePeriod(p.getDay(), p.getStartTime(), p.getEndTime()));
        if (havePriorityGroups) {
          simpleGroup.setCheckPriority(true);
        }
        if (prioritized.stream().anyMatch(p -> Long.valueOf(p[0]).equals(group.getId()) &&
            subject.getId().equals(Long.valueOf(p[1])) &&
            p[2].equals("0"))) {
          simpleGroup.setPriority(true);
        }
        groupsSelected.add(simpleGroup);
      }
    }
    int numSubjects = Math.max(preferences.getNumberOfSubjects(), subjectsSelected.size());
    boolean prioritizeGaps = preferences.isPrioritizeGaps();

    var best = Evolver.evolve(groupsSelected, numSubjects);
    System.out.println("Best:");  
    System.out.println(best.fitness());
    List<Long> result = best.genotype().chromosome().stream()
        .mapToLong(g -> {
          return g.allele().getId();
        }).boxed().toList();

    List<Group> groups = groupRepository.findAllById(result);
    groups.forEach(group -> {
      group.setPeriods(new HashSet<>(periodRepository.findAllByGroupId(group.getId())));
    });
    return groups;
  }
}
