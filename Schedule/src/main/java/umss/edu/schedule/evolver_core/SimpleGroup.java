package umss.edu.schedule.evolver_core;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;


/**
 * Basic class to represent a plain group
 * used to be compatible and more optimal for the evolution process
 *
 * @author Nicolas Rios
 *
 */
public class SimpleGroup {
  private Long id;
  private Integer number;
  private Long subject;
  private Collection<SimplePeriod> periods;
  private Long teacher;
  private boolean checkPriority = false;
  private boolean priority = false;

  public SimpleGroup(Long id, Integer number, Long subject, Long teacher) {
    this.id = id;
    this.number = number;
    this.subject = subject;
    this.teacher = teacher;
    periods = new ArrayList<>();
  }

  public Long getId() {
    return id;
  }

  public Long getSubject() {
    return subject;
  }

  public void addPeriod(SimplePeriod p) {
    periods.add(p);
  }

  public void addPeriods(Collection<SimplePeriod> ps) {
    periods.addAll(ps);
  }

  /**
   * Verify if this group have periods that intersect with the given groups periods
   * @param groups a list of SimpleGroup to compare with
   * @return an int value that represent the amount of intersections between periods found
   */
  public int checkIntersections(List<SimpleGroup> groups) {
    int result = 0;
    for (SimpleGroup group : groups) {
      for (SimplePeriod period : group.periods) {
        for (SimplePeriod p : this.periods) {
          result = p.intersect(period) ? result + 1 : result;
        }
      }
    }
    return result;
  }

  /**
   * Verify if the group have the same subject with the given groups
   * @param groups a list of SimpleGroup to compare with
   * @return an int value that represent the amount of groups with the same subject
   */
  public int checkSameSubject(List<SimpleGroup> groups) {
    int result = 0;
    for (SimpleGroup group : groups) {
      result = Objects.equals(this.getSubject(), group.getSubject()) ? result + 1 : result;
    }
    return result;
  }

  @Override
  public String toString() {
    return "Grupo { materia:" + this.subject +
        " periodos= " + this.periods +
        '}';
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof SimpleGroup group)) return false;

    return this.id.equals(group.id);
  }

  public boolean isCheckPriority() {
    return checkPriority;
  }

  public boolean isPriority() {
    return priority;
  }

  public void setPriority(boolean priority) {
    this.priority = priority;
  }

  public void setCheckPriority(boolean checkPriority) {
    this.checkPriority = checkPriority;
  }
}
