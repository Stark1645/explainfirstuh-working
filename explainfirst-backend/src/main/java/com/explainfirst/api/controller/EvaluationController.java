package com.explainfirst.api.controller;

import com.explainfirst.api.dto.EvaluationRequest;
import com.explainfirst.api.dto.EvaluationResultDTO;
import com.explainfirst.api.entity.Evaluation;
import com.explainfirst.api.entity.User;
import com.explainfirst.api.repository.UserRepository;
import com.explainfirst.api.service.EvaluationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class EvaluationController {

    @Autowired
    private EvaluationService evaluationService;
    
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/evaluate")
    public ResponseEntity<EvaluationResultDTO> evaluate(
            @RequestBody EvaluationRequest request) {
        
        // Create a mock user for testing
        User mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("testuser");
        mockUser.setEmail("test@example.com");

        EvaluationResultDTO result = evaluationService.performAudit(request, mockUser);
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/evaluate/history")
    public ResponseEntity<List<Evaluation>> getEvaluationHistory(Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        List<Evaluation> history = evaluationService.getUserEvaluationHistory(user.getId());
        return ResponseEntity.ok(history);
    }
}
