package umss.edu.schedule.evolver_core;

import io.jenetics.*;
import io.jenetics.engine.Engine;
import io.jenetics.engine.EvolutionStatistics;
import io.jenetics.engine.Limits;
import io.jenetics.util.ISeq;

import java.io.IOException;
import java.util.List;

import static io.jenetics.engine.EvolutionResult.toBestPhenotype;

public class Evolver {
    static EvolutionStatistics<Integer, ?> statistics;
    static byte[] json={};
    public static Phenotype<EnumGene<SimpleGroup>, Integer> evolve(List<SimpleGroup> groups, int numSubjects) throws IOException {

        ISeq<SimpleGroup> materias =  ISeq.of(groups);
        final Organizer tsm =
                new Organizer(materias);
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
