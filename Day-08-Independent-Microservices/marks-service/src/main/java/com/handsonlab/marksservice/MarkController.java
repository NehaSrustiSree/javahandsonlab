package com.handsonlab.marksservice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/marks")
public class MarkController {
    private final MarkRepository marks;
    public MarkController(MarkRepository marks) { this.marks = marks; }
    @GetMapping public List<Mark> findAll() { return marks.findAll(); }
    @GetMapping("/{id}") public Mark findById(@PathVariable long id) {
        return marks.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Mark create(@RequestBody Mark mark) { return marks.save(mark); }
    @PutMapping("/{id}") public Mark update(@PathVariable long id, @RequestBody Mark input) {
        Mark existing = findById(id);
        existing.setStudentId(input.getStudentId());
        existing.setCourseId(input.getCourseId());
        existing.setScore(input.getScore());
        return marks.save(existing);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) { marks.delete(findById(id)); }
}
