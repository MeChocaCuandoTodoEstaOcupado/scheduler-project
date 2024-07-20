package umss.edu.schedule.evolver_core;

import org.junit.jupiter.api.Test;

import java.sql.Time;
import java.time.DayOfWeek;

import static org.junit.jupiter.api.Assertions.*;

class SimplePeriodTest {

    @Test
    public void intersectTestSame() {
        var p1 = new SimplePeriod(DayOfWeek.MONDAY, new Time(8,15,0), new Time(9,45,0));
        var p2 = new SimplePeriod(DayOfWeek.MONDAY, new Time(8,15,0), new Time(9,45,0));
        assertTrue(p1.intersect(p2));
    }

    @Test
    public void intersectTestConsecutive() {
        var p1 = new SimplePeriod(DayOfWeek.MONDAY, new Time(8,15,0), new Time(9,45,0));
        var p2 = new SimplePeriod(DayOfWeek.MONDAY, new Time(9,45,0), new Time(11,15,0));
        assertFalse(p1.intersect(p2));
    }

    @Test
    public void intersectTestOverlap() {
        var p1 = new SimplePeriod(DayOfWeek.MONDAY, new Time(8,15,0), new Time(10,15,0));
        var p2 = new SimplePeriod(DayOfWeek.MONDAY, new Time(9,45,0), new Time(11,15,0));
        assertTrue(p1.intersect(p2));
    }
}