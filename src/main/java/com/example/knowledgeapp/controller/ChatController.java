package com.example.knowledgeapp.controller;

import com.example.knowledgeapp.model.Note;
import com.example.knowledgeapp.repository.NoteRepository;
import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Value;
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

    @Value("${gemini.api.key}")
    private String apiKey;

    public ChatController(NoteRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/{userId}")
    public String chat(
            @PathVariable Long userId,
            @RequestBody Map<String, String> body
    ) {

        try {

            String question = body.get("question");

            List<Note> notes = repo.findByUserId(userId);

            StringBuilder context = new StringBuilder();

            for (Note note : notes) {

                context.append(note.getContent())
                        .append("\n");

            }

            String prompt =
                    "Answer ONLY using these notes.\n\n"
                            + context
                            + "\n\nQuestion:\n"
                            + question;

            Map<String, Object> textPart = new HashMap<>();
            textPart.put("text", prompt);

            Map<String, Object> part = new HashMap<>();
            part.put("parts", List.of(textPart));

            Map<String, Object> request = new HashMap<>();
            request.put("contents", List.of(part));

            RestTemplate rt = new RestTemplate();

            String url =
                    "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key="
                            + apiKey;

            String response =
                    rt.postForObject(
                            url,
                            request,
                            String.class
                    );

            return response;

        } catch (Exception e) {

            e.printStackTrace();

            return "ERROR: " + e.getMessage();
        }
    }
}