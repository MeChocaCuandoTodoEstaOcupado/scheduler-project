package umss.edu.schedule.groups;

import lombok.Data;
import org.springframework.data.rest.core.annotation.RestResource;
import umss.edu.schedule.periods.Period;
import umss.edu.schedule.subject.Subject;
import umss.edu.schedule.teachers.Teacher;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.List;


@Entity
@Table(name = "SUBJECT_GROUP")
@Data
public class Group implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE)
  private Long id;

  @Column(nullable = false)
  private Integer number;

  @RestResource(exported = false)
  @ManyToOne()
  @JoinColumn(name = "subject_id", referencedColumnName = "id")
  private Subject subject;

  @RestResource(exported = false)
  @OneToMany(mappedBy = "group")
  private List<Period> periods;

  @RestResource(exported = false)
  @ManyToOne()
  @JoinColumn(name = "teacher_id", referencedColumnName = "id")
  private Teacher teacher;
}
