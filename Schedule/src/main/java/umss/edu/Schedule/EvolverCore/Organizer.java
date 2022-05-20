package umss.edu.Schedule.EvolverCore;

import io.jenetics.EnumGene;
import io.jenetics.engine.Codec;
import io.jenetics.engine.Codecs;
import io.jenetics.engine.Problem;
import io.jenetics.util.ISeq;
import umss.edu.Schedule.groups.Group;

import java.util.function.Function;

import static java.util.Objects.requireNonNull;

public class Organizer implements Problem<ISeq<Group>, EnumGene<Group>, Integer> {
    private int numberOfSubjects = 6;
    private final ISeq<Group> _points;

    public Organizer(final ISeq<Group> points) {
        _points = requireNonNull(points);
    }
    public void setNumberOfSubjects(int numberOfSubjects) {
        this.numberOfSubjects = numberOfSubjects;
    }

    @Override
    public Codec<ISeq<Group>, EnumGene<Group>> codec() {
        return Codecs.ofSubSet(_points, numberOfSubjects);
    }

    @Override
    public Function<ISeq<Group>, Integer> fitness() {
        return horario ->{
            int a = 1;
            for (Group mat: horario
            ) {
                a += 1;
            }
            return -a;
        };
    }
}
