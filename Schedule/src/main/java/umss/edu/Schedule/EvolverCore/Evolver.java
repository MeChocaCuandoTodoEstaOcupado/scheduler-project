package umss.edu.Schedule.EvolverCore;

import io.jenetics.*;
import io.jenetics.engine.Engine;
import io.jenetics.engine.EvolutionStatistics;
import io.jenetics.internal.collection.Array;
import io.jenetics.internal.collection.ArrayISeq;
import io.jenetics.util.ISeq;
import umss.edu.Schedule.groups.Group;

import java.io.IOException;

import static io.jenetics.engine.EvolutionResult.toBestPhenotype;

public class Evolver {
    static EvolutionStatistics<Integer, ?> statistics;
    static byte[] json={};
    public static Phenotype<EnumGene<Group>, Integer> evolve(int numMaterias) throws IOException {

        ISeq<Group> materias = new ArrayISeq<>( Array.ofLength(0));
        final Organizer tsm =
                new Organizer(materias);
        tsm.setNumberOfSubjects(numMaterias);
        final Engine<EnumGene<Group>, Integer> engine = Engine.builder(tsm)
                .optimize(Optimize.MINIMUM)
                .alterers(
                        new SwapMutator<>(0.15),
                        new PartiallyMatchedCrossover<>(0.15))
                .build();

        statistics = EvolutionStatistics.ofNumber();

        final Phenotype<EnumGene<Group>, Integer> best = engine.stream()
                .limit(2_000)
                .peek(statistics)
                .collect(toBestPhenotype());
        System.out.println(statistics);
        return best;
    }
}
