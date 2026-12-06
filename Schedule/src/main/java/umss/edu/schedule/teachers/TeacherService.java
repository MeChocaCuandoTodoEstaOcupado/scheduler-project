package umss.edu.schedule.teachers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import umss.edu.schedule.periods.Period;

import java.util.List;

@Service
public class TeacherService {
  @Autowired
  private TeacherRepository teacherRepository;

  public Teacher saveTeacher(Teacher teacher) {
    var savedTeacher = teacherRepository.findByName(teacher.getName());
    if (savedTeacher != null) {
      teacher.setId(savedTeacher.getId());
    }
    return teacherRepository.save(teacher);
  }
}
