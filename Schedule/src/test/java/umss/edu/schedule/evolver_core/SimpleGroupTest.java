package umss.edu.schedule.evolver_core;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.sql.Time;
import java.time.DayOfWeek;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;


class SimpleGroupTest {
  private static SimpleGroup group;
  private static SimpleGroup group2;
  private static SimpleGroup groupTeacher;
  private static SimpleGroup groupSubject;
  private static SimplePeriod p1;
  private static SimplePeriod p2;


  @BeforeAll
  public static void init() {
    p1 = new SimplePeriod(DayOfWeek.MONDAY, new Time(8, 15, 0), new Time(9, 45, 0));
    p2 = new SimplePeriod(DayOfWeek.MONDAY, new Time(9, 45, 0), new Time(11, 15, 0));
    group = new SimpleGroup(1L, "1", 1L, 1L);
    group2 = new SimpleGroup(2L, "1", 1L, 1L);
    groupTeacher = new SimpleGroup(3L, "1", 1L, 2L);
    groupSubject = new SimpleGroup(4L, "1", 2L, 1L);
  }

  @Test
  public void checkIntersectionsTest() {
    group.addPeriod(p1);
    group2.addPeriod(p2);
    groupTeacher.addPeriod(p1);
    var groups = new ArrayList<SimpleGroup>() {
      {
        add(group2);
        add(groupTeacher);
      } };
    int res = group.checkIntersections(groups);
    assertEquals(1, res);
  }

  @Test
  public void checkSameSubjectTest() {
    var groups = new ArrayList<SimpleGroup>() {
      {
        add(group2);
        add(groupSubject);
      } };
    int res = group.checkSameSubject(groups);
    assertEquals(1, res);
  }

  @Test
  public void checkEqualsTestSame() {
    assertTrue(group.equals(group));
    assertEquals(group, group);
  }

  @Test
  public void checkEqualsTestDifferent() {
    assertFalse(group.equals(group2));
    assertNotEquals(group, group2);
  }
}