package com.careerpilot;
import java.util.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
@RestController @RequestMapping("/api/jobs")
public class JobController {
 private final JobRepository repo;
 public JobController(JobRepository repo){this.repo=repo;}
 @GetMapping public List<Job> list(){return repo.findAll();}
 private void validate(Job j){if(j.company==null||j.company.isBlank()||j.title==null||j.title.isBlank()||j.status==null||!Set.of("Saved","Applied","Interview","Offer","Rejected").contains(j.status))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Company, title and valid status required");}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Job create(@RequestBody Job j){validate(j);j.id=null;return repo.save(j);}
 @PutMapping("/{id}") public Job update(@PathVariable Long id,@RequestBody Job j){validate(j);if(!repo.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND);j.id=id;return repo.save(j);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){if(!repo.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND);repo.deleteById(id);}
}
