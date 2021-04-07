package umss.edu.Schedule.periods;

import lombok.Data;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import java.io.Serializable;
import java.time.DayOfWeek;
import java.util.Date;

@Entity
@Table(name = "PERIOD")
@Data
public class Period implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @NotBlank
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DayOfWeek day;

    @Temporal(TemporalType.TIME)
    Date startTime;

    @Temporal(TemporalType.TIME)
    Date endTime;
}
