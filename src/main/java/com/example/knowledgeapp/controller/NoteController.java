package com.example.knowledgeapp.controller;

import com.example.knowledgeapp.model.Note;
import com.example.knowledgeapp.repository.NoteRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notes")
@CrossOrigin("*")
public class NoteController {

    private final NoteRepository repo;

    public NoteController(NoteRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Note addNote(@RequestBody Note note) {
        return repo.save(note);
    }

    @GetMapping("/{userId}")
    public List<Note> getNotes(@PathVariable Long userId) {
        return repo.findByUserId(userId);
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable Long id) {
        repo.deleteById(id);
    }

    @PutMapping("/{id}")
    public Note update(@PathVariable Long id, @RequestBody Note updated) {
        Note n = repo.findById(id).orElseThrow();
        n.setContent(updated.getContent());
        return repo.save(n);
    }
}