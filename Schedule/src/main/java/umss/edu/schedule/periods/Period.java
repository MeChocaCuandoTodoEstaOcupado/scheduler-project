package umss.edu.schedule.periods;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import umss.edu.schedule.groups.Group;

import jakarta.persistence.*;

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

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private DayOfWeek day;

  @Temporal(TemporalType.TIME)
  @JsonFormat(pattern="HH:mm:ss")
  private Date start;

  @Temporal(TemporalType.TIME)
  @JsonFormat(pattern="HH:mm:ss")
  private Date end;

  @ManyToOne()
  @JsonIgnore
  @JoinColumn(name = "group_id", referencedColumnName = "id")
  @Getter(AccessLevel.PACKAGE)
  private Group group;
}
