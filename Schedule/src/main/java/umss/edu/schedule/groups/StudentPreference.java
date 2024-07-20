package umss.edu.schedule.groups;

import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
public class StudentPreference implements Serializable {
    private Set<Long> subjects = new HashSet<>();
}
