package com.example.knowledgeapp.controller;

import com.example.knowledgeapp.model.Note;
import com.example.knowledgeapp.repository.NoteRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/chat")
@CrossOrigin("*")
public class ChatController {

    private final NoteRepository repo;

    public ChatController(NoteRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/{userId}")
    public String chat(
            @PathVariable Long userId,
            @RequestBody Map<String,String> body
    ) {

        try {

            String question = body.get("question");

            List<Note> notes =
                    repo.findByUserId(userId);

            StringBuilder context =
                    new StringBuilder();

            for (Note note : notes) {

                context.append(note.getContent())
                        .append("\n\n");
            }

            String prompt =
                    "Answer ONLY using the notes below.\n\n"
                            + context
                            + "\nQuestion:\n"
                            + question;

            RestTemplate rt =
                    new RestTemplate();

            Map<String,Object> request =
                    new HashMap<>();

            request.put("model","gemma:2b");
            request.put("prompt",prompt);
            request.put("stream",false);

            Map response =
                    rt.postForObject(
                            "http://localhost:11434/api/generate",
                            request,
                            Map.class
                    );

            return response.get("response")
                    .toString();

        }
        catch(Exception e){

            e.printStackTrace();

            return "ERROR: " + e.getMessage();
        }
    }
}