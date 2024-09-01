package umss.edu.schedule.evolver_core;

import io.jenetics.EnumGene;
import io.jenetics.engine.Codec;
import io.jenetics.engine.Codecs;
import io.jenetics.engine.Problem;
import io.jenetics.util.ISeq;

import java.util.ArrayList;
import java.util.function.Function;

import static java.util.Objects.requireNonNull;


/**
 * Organizer represents the problem that contains the fitness function that will define if a set of groups is optimal
 *
 * @author Nicolas Rios
 *
 */
public class Organizer implements Problem<ISeq<SimpleGroup>, EnumGene<SimpleGroup>, Integer> {
  private int numberOfSubjects = 5;
  private final ISeq<SimpleGroup> _points;

  public Organizer(final ISeq<SimpleGroup> points) {
    _points = requireNonNull(points);
  }

  public void setNumberOfSubjects(int numberOfSubjects) {
    this.numberOfSubjects = numberOfSubjects;
  }

  @Override
  public Codec<ISeq<SimpleGroup>, EnumGene<SimpleGroup>> codec() {
    return Codecs.ofSubSet(_points, numberOfSubjects);
  }

  /**
   * override fitness function
   * the fitness of a group will be defined depending on the preference defined
   *
   * @return a function to use to define fitness
   */
  @Override
  public Function<ISeq<SimpleGroup>, Integer> fitness() {
    return groups -> {
      int a = 0;
      for (SimpleGroup group : groups) {
        var copy = new ArrayList<SimpleGroup>(groups.asList());
        copy.remove(group);
        a -= group.checkIntersections(copy);
        a -= group.checkSameSubject(copy) * 400;
      }
      return a;
    };
  }
}
