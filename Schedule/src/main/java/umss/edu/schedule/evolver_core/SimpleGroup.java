package umss.edu.schedule.evolver_core;


import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

public class SimpleGroup {
    private Long id;
    private Integer number;
    private Long subject;
    private Collection<SimplePeriod> periods;
    private Long teacher;

    public SimpleGroup(Long id, Integer number, Long subject, Long teacher) {
        this.id = id;
        this.number = number;
        this.subject = subject;
        this.teacher = teacher;
        periods = new ArrayList<>();
    }

    public Long getSubject() {
        return subject;
    }

    public void addPeriod(SimplePeriod p) {
        periods.add(p);
    }

    public void addPeriods(Collection<SimplePeriod> ps) {
        periods.addAll(ps);
    }

    public  int checkIntersections(List<SimpleGroup> groups) {
        int result = 0;
        for(SimpleGroup group: groups) {
            for(SimplePeriod period: group.periods) {
                for(SimplePeriod p: this.periods) {
                    result = p.intersect(period)? result-1 : result;
                }
            }
        }
        return result;
    }

    public int checkSameSubject(List<SimpleGroup> groups) {
        int result = 0;
        for(SimpleGroup group: groups) {
            result = Objects.equals(this.getSubject(), group.getSubject()) ? result - 400 : result;
        }
        return result;
    }

    @Override
    public String toString() {
        return "Grupo { materia:"+ this.subject +
                " periodos= " + this.periods +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof SimpleGroup group)) return false;

        return this.id.equals(group.id);
    }
}
