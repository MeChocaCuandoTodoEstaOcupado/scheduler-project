package umss.edu.Schedule.groups;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import umss.edu.Schedule.EvolverCore.Evolver;
import umss.edu.Schedule.EvolverCore.SimpleGroup;
import umss.edu.Schedule.EvolverCore.SimplePeriod;
import umss.edu.Schedule.periods.Period;
import umss.edu.Schedule.periods.PeriodRepository;
import umss.edu.Schedule.subject.Subject;
import umss.edu.Schedule.subject.SubjectRepository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;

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

        var a = Evolver.evolve(groupsSelected, 5).genotype().chromosome();
        a.stream().forEach(
                g -> { System.out.println(g.allele()); }
        );
        return "hello";
    }
}
