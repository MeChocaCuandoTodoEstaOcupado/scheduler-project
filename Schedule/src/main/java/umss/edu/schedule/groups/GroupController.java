package umss.edu.schedule.groups;

import org.springframework.beans.factory.annotation.Autowired;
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

@RestController
public class GroupController {

    @Autowired
    private SubjectRepository subjectRepository;
    @Autowired
    private GroupRepository groupRepository;
    @Autowired
    private PeriodRepository periodRepository;

    @PostMapping("/groups/exec/generateRecommendation")
    public String getRecommendation(@RequestBody StudentPreference preferences) throws IOException {
        var subjectsSelected = subjectRepository.findAllById(preferences.getSubjects());
        var groupsSelected = new ArrayList<SimpleGroup>();
        for (Subject subject : subjectsSelected) {
            var groups = groupRepository.findAllBySubjectId(subject.getId());
            for (Group group: groups) {
                Long teacherId = group.getTeacher() == null ? 0 : group.getTeacher().getId();
                var simpleGroup = new SimpleGroup(group.getId(), group.getNumber(),
                        group.getSubject().getId(), teacherId);
                var periods = periodRepository.findAllByGroupId(subject.getId());
                for (Period p: periods)
                    simpleGroup.addPeriod(new SimplePeriod(p.getDay(), p.getStartTime(), p.getEndTime()));
                groupsSelected.add(simpleGroup);
            }
        }

        var a = Evolver.evolve(groupsSelected, 5);
        System.out.println("Best:");
        System.out.println(a.fitness());
        a.genotype().chromosome().stream().forEach(
                g -> { System.out.println(g.allele()); }
        );
        return "hello";
    }
}
