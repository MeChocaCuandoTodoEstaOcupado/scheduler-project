package umss.edu.schedule.evolver_core;

import io.jenetics.*;
import io.jenetics.engine.Engine;
import io.jenetics.engine.EvolutionStatistics;
import io.jenetics.engine.Limits;
import io.jenetics.util.ISeq;

import java.io.IOException;
import java.util.List;

import static io.jenetics.engine.EvolutionResult.toBestPhenotype;

/**
 * Evolver class is in charge of generate the evolution of process of the groups and store the statistics
 *
 * @author Nicolas Rios
 *
 */
public class Evolver {
  static EvolutionStatistics<Integer, ?> statistics;

  /**
   * Use GA evolution to return best groups of subjects
   *
   * @param groups the valid groups to send to evolve
   * @param numSubjects the size of the list of groups that will have the result
   * @return The best found phenotype/list of groups after send to evolve
   */
  public static Phenotype<EnumGene<SimpleGroup>, Integer> evolve(List<SimpleGroup> groups, int numSubjects) {

    ISeq<SimpleGroup> subjectGroups = ISeq.of(groups);
    final Organizer tsm =
        new Organizer(subjectGroups);
    tsm.setNumberOfSubjects(numSubjects);
    final Engine<EnumGene<SimpleGroup>, Integer> engine = Engine.builder(tsm)
        .optimize(Optimize.MAXIMUM)
        .alterers(
            new SwapMutator<>(0.15),
            new PartiallyMatchedCrossover<>(0.15))
        .build();

    statistics = EvolutionStatistics.ofNumber();

    final Phenotype<EnumGene<SimpleGroup>, Integer> best = engine.stream()
        .limit(Limits.byFitnessThreshold(0))
        .limit(2000)
        .peek(statistics)
        .collect(toBestPhenotype());
    System.out.println(statistics);
    return best;
  }
}
