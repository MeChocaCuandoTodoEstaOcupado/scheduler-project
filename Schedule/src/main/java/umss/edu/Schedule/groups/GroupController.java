package umss.edu.Schedule.groups;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GroupController {

    @PostMapping("/groups/exec/generateRecommendation")
    public String getRecommendation(@RequestBody Object preferences) {
        return "hello";
    }
}
