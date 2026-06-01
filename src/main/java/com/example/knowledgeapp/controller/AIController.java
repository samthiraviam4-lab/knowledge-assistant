package com.example.knowledgeapp.controller;

import com.example.knowledgeapp.model.Note;
import com.example.knowledgeapp.repository.NoteRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/ai")
@CrossOrigin("*")
public class AIController {

    private final NoteRepository repo;

    public AIController(NoteRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/summarize/{id}")
    public String summarize(@PathVariable Long id) {

        try {

            Note note = repo.findById(id).orElseThrow();

            RestTemplate rt = new RestTemplate();

            Map<String,Object> request = new HashMap<>();

            request.put("model","gemma:2b");

            request.put(
                    "prompt",
                    "Summarize this note in 1 or 2 sentences only:\n\n"
                            + note.getContent()
            );

            request.put("stream", false);

            Map response =
                    rt.postForObject(
                            "http://localhost:11434/api/generate",
                            request,
                            Map.class
                    );

            String summary =
                    response.get("response")
                            .toString()
                            .trim();

            note.setSummary(summary);

            repo.save(note);

            return summary;

        }
        catch (Exception e) {

            e.printStackTrace();

            return "AI ERROR: " + e.getMessage();
        }
    }
}