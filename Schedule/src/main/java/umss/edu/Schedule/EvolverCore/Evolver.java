package umss.edu.Schedule.EvolverCore;

import io.jenetics.*;
import io.jenetics.engine.Engine;
import io.jenetics.engine.EvolutionStatistics;
import io.jenetics.util.ISeq;
import umss.edu.Schedule.groups.Group;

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
                .optimize(Optimize.MINIMUM)
                .alterers(
                        new SwapMutator<>(0.15),
                        new PartiallyMatchedCrossover<>(0.15))
                .build();

        statistics = EvolutionStatistics.ofNumber();

        final Phenotype<EnumGene<SimpleGroup>, Integer> best = engine.stream()
                .limit(2_000)
                .peek(statistics)
                .collect(toBestPhenotype());
        System.out.println(statistics);
        return best;
    }
}
