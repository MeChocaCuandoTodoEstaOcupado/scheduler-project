package umss.edu.schedule.groups;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import umss.edu.schedule.evolver_core.Evolver;
import umss.edu.schedule.periods.PeriodRepository;
import umss.edu.schedule.subject.SubjectRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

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
  @Autowired
  private GroupService groupService;

  /**
   * rest endpoint to calculate recommended optimal groups given student preferences
   * @param preferences student preference to use to find optimal schedule of group
   * @return List of groups that represent optimal schedule
   */
  @PostMapping("/groups/exec/generateRecommendation")
  public List<Group> getRecommendation(@RequestBody StudentPreference preferences) {
    var subjectsSelected = subjectRepository.findAllById(preferences.getSubjects());
    Set<GroupPriority> prioritized = preferences.getPrioritizedGroups();
    var groupsSelected = groupService.getSelectedGroups(preferences);
    int numSubjects = Math.min(preferences.getNumberOfSubjects(), subjectsSelected.size());
    Issue prioritizeIssue = preferences.getPrioritizeIssue();

    var best = Evolver.evolve(groupsSelected, numSubjects);
    List<Long> result = best.genotype().chromosome().stream()
        .mapToLong(g -> g.allele().getId()).boxed().toList();

    List<Group> groups = groupRepository.findAllById(result);
    groups.forEach(group -> {
      group.setPeriods(new ArrayList<>(periodRepository.findAllByGroupId(group.getId())));
    });
    return groups;
  }
}
