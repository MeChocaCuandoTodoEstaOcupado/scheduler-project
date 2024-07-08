package umss.edu.Schedule.teachers;

import lombok.Data;
import org.springframework.data.rest.core.annotation.RestResource;
import umss.edu.Schedule.groups.Group;
import umss.edu.Schedule.subject.Subject;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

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
    @OneToMany(mappedBy = "teacher")
    private Set<Group> groups = new HashSet<>();
}
