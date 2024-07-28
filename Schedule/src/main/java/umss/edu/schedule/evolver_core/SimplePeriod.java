package umss.edu.schedule.evolver_core;

import java.time.DayOfWeek;
import java.util.Date;


/**
 * Basic class to represent a plain group period
 * used to be compatible and more optimal for the evolution process
 *
 * @author Nicolas Rios
 *
 */
public class SimplePeriod {
  private DayOfWeek day;
  private Date startTime;
  private Date endTime;

  public SimplePeriod(DayOfWeek day, Date startTime, Date endTime) {
    this.day = day;
    this.startTime = startTime;
    this.endTime = endTime;
  }

  /**
   * Verify if the period range of time intersect with another period
   * @param period period to compare
   * @return boolean value true if the periods intersects
   */
  public boolean intersect(SimplePeriod period) {

    return ((startTime.getTime() < period.endTime.getTime() && endTime.getTime() > period.endTime.getTime()) ||
        (period.startTime.getTime() < endTime.getTime() && period.endTime.getTime() > endTime.getTime()) ||
        (period.startTime.getTime() == startTime.getTime() || period.endTime.getTime() == endTime.getTime()) &&
            day.equals(period.day));
  }

  @Override
  public String toString() {
    return " Period { day " + day + " start " + startTime + " end " + endTime +
        " } ";
  }
}
