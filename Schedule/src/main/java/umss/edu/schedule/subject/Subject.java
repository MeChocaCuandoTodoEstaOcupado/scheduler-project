package umss.edu.schedule.subject;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import org.springframework.data.rest.core.annotation.RestResource;
import umss.edu.schedule.degree.Degree;
import umss.edu.schedule.groups.Group;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.List;


@Entity
@Table(name = "SUBJECT")
@Data
public class Subject implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE)
  private Long id;

  @Column(nullable = false, unique = true)
  private String name;

  @OneToMany(mappedBy = "subject")
  @JsonIgnore
  private List<Group> groups;

  @RestResource(exported = false)
  @ManyToOne()
  @JoinColumn(name = "degree_id", referencedColumnName = "id")
  @JsonIgnore
  private Degree degree;

}
