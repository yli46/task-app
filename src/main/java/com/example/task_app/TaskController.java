package com.example.task_app;

import com.example.task_app.Task;
import com.example.task_app.TaskRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController @RequestMapping("/tasks") @RequiredArgsConstructor
public class TaskController {
    private final TaskRepository repo;
    @GetMapping public List<Task> list(){return repo.findAll();}
    @PostMapping public Task create(@Valid @RequestBody Task t){return repo.save(t);}
    @DeleteMapping ("/{id}")public void delete(@PathVariable Long id){
        if(!repo.existsById(id)) throw new NoSuchElementException();
        repo.deleteById(id);
    }
    @PutMapping("/{id}") public Task update(@PathVariable Long id, @RequestBody Task t){
        if(!repo.existsById(id)) throw new NoSuchElementException();
        Task existing = repo.findById(id).orElseThrow(NoSuchElementException::new);
        existing.setTitle(t.getTitle());
        existing.setDone(t.isDone());
        return repo.save(existing);}
}