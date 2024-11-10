package umss.edu.schedule.degree;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import umss.edu.schedule.level.LevelService;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
public class DegreeController {

  @Autowired
  private DegreeRepository degreeRepository;
  @Autowired
  private LevelService levelService;

  @PostMapping("/degrees/exec/update-degree-offer")
  public String updateOffer(@RequestBody Degree degree) {
    var savedDegree = degreeRepository.findByCode(degree.getCode());
    if (savedDegree != null) {
      degree.setId(savedDegree.getId());
    }
    savedDegree = degreeRepository.save(degree);
    var levels = degree.getLevels();
    if(levels != null && !levels.isEmpty()) {
      savedDegree.setLevels(null);
      Degree finalSavedDegree = savedDegree;
      levels.forEach(level -> level.setDegree(finalSavedDegree));
      levelService.saveLevels(degree.getLevels());
    }
    return savedDegree.toString();
  }
}
