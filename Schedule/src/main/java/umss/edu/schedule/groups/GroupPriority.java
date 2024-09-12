package umss.edu.schedule.groups;

import lombok.Data;

import java.io.Serializable;

@Data
public class GroupPriority implements Serializable {
  private Long groupId;
  private Long subjectId;
  private PriorityLevel level;
}
