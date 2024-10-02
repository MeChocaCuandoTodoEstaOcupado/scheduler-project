package umss.edu.schedule.teachers;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import org.springframework.data.rest.core.annotation.RestResource;
import umss.edu.schedule.groups.Group;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "TEACHER")
@Data
public class Teacher implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE)
  private Long id;

  @Column(nullable = false, unique = true)
  private String name;

  @RestResource(exported = false)
  @JsonIgnore
  @OneToMany(mappedBy = "teacher")
  private List<Group> groups;
}
