package umss.edu.schedule.evolver_core;


import java.time.DayOfWeek;
import java.util.Date;

public class SimplePeriod {
    private DayOfWeek day;
    private Date startTime;
    private Date endTime;

    public SimplePeriod(DayOfWeek day, Date startTime, Date endTime) {
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public boolean intersect(Object o) {
        if (this == o) return true;
        if (!(o instanceof SimplePeriod period)) return false;

        return ((startTime.getTime() < period.endTime.getTime() && endTime.getTime() > period.endTime.getTime()) ||
                (period.startTime.getTime() < endTime.getTime() && period.endTime.getTime() > endTime.getTime()) ||
                (period.startTime.getTime() == startTime.getTime() || period.endTime.getTime() == endTime.getTime())&&
                day.equals(period.day));
    }

    @Override
    public String toString() {
        return " Period { day " + day+ " start " + startTime + " end "+ endTime +
                " } ";
    }
}
