package umss.edu.Schedule.groups;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import org.springframework.data.rest.core.annotation.RestResource;
import umss.edu.Schedule.periods.Period;
import umss.edu.Schedule.subject.Subject;
import umss.edu.Schedule.teachers.Teacher;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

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
    private Set<Period> periods = new HashSet<>();

    @RestResource(exported = false)
    @ManyToOne()
    @JoinColumn(name = "teacher_id", referencedColumnName = "id")
    private Teacher teacher;
}
