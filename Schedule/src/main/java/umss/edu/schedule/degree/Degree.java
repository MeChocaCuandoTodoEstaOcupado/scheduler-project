package umss.edu.schedule.degree;

import jakarta.persistence.*;
import lombok.Data;
import umss.edu.schedule.level.Level;
import umss.edu.schedule.subject.Subject;

import java.util.List;

@Entity
@Table(name = "DEGREE")
@Data
public class Degree {
  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE)
  private Long id;

  @Column(nullable = false, unique = true)
  private String name;

  @Column(nullable = false, unique = true)
  private String code;

  @OneToMany(mappedBy = "degree")
  private List<Level> levels;
}
