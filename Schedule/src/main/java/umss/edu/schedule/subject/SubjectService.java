package umss.edu.schedule.subject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import umss.edu.schedule.groups.GroupService;

import java.util.List;

@Service
public class SubjectService {
  @Autowired
  private SubjectRepository subjectRepository;
  @Autowired
  private GroupService groupService;

  public boolean saveSubjects(List<Subject> subjects) {
    subjects.forEach(subject -> {
      var savedSubject = subjectRepository.findByCode(subject.getCode());
      if (savedSubject != null) {
        subject.setId(savedSubject.getId());
      }
      savedSubject = subjectRepository.save(subject);
      var groups = subject.getGroups();
      if (groups != null && !groups.isEmpty()) {
        savedSubject.setGroups(null);
        Subject finalSavedSubject = savedSubject;
        groups.forEach(group -> group.setSubject(finalSavedSubject));
        groupService.saveGroups(groups);
      }
    });
    return false;
  }
}
