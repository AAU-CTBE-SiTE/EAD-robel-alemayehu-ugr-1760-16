package et.edu.aau.aiservice.controller;

import et.edu.aau.aiservice.dto.AskRequest;
import et.edu.aau.aiservice.dto.AskResponse;
import et.edu.aau.aiservice.service.AiQaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiQaService aiQaService;

    public AiController(AiQaService aiQaService) {
        this.aiQaService = aiQaService;
    }

    @PostMapping("/ask")
    public ResponseEntity<AskResponse> askPost(@RequestBody AskRequest request) {
        String answer = aiQaService.answerQuestion(request.question());
        return ResponseEntity.ok(new AskResponse(request.question(), answer));
    }

    @GetMapping("/ask")
    public ResponseEntity<AskResponse> askGet(@RequestParam String question) {
        String answer = aiQaService.answerQuestion(question);
        return ResponseEntity.ok(new AskResponse(question, answer));
    }
}
