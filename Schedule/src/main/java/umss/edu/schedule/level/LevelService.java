package umss.edu.schedule.level;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import umss.edu.schedule.subject.SubjectService;

import java.util.List;

@Service
public class LevelService {
  @Autowired
  LevelRepository levelRepository;
  @Autowired
  SubjectService subjectService;

  public boolean saveLevels(List<Level> levels) {
    levels.forEach(level -> {
      var savedLevel = levelRepository.findByCode(level.getCode());
      if (savedLevel != null) {
        level.setId(savedLevel.getId());
      }
      savedLevel = levelRepository.save(level);
      var subjects = level.getSubjects();
      if (subjects != null && !subjects.isEmpty()) {
        savedLevel.setSubjects(null);
        Level finalSlevel = savedLevel;
        subjects.forEach(subject -> subject.setLevel(finalSlevel));
        subjectService.saveSubjects(subjects);
      }
    });
    return false;
  }
}
