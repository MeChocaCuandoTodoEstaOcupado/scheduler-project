package umss.edu.schedule.subject;

import lombok.Data;
import umss.edu.schedule.groups.Group;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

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
    private Set<Group> groups = new HashSet<>();

}
