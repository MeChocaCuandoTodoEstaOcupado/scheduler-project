package umss.edu.schedule.level;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.rest.core.annotation.RestResource;
import umss.edu.schedule.degree.Degree;
import umss.edu.schedule.subject.Subject;

import java.util.List;

@Entity
@Table(name = "LEVEL")
@Data
public class Level {
  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE)
  private Long id;

  @Column(nullable = false, unique = true)
  private String code;

  @RestResource(exported = false)
  @ManyToOne()
  @JoinColumn(name = "degree_id", referencedColumnName = "id")
  @JsonIgnore
  private Degree degree;

  @OneToMany(mappedBy = "level")
  private List<Subject> subjects;
}
