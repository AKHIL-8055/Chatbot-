package com.AI.AkhilAi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class AIController {

    @Autowired
    AIService s;

    @CrossOrigin(origins = "http://localhost:5173")
    @PostMapping("/ask")
    public String askQuestion(@RequestBody Map<String, String> p){
        String question = p.get("question");
        String answer = s.getanswer(question);

        return answer;
    }

    @GetMapping("/ak")
    public String greet(){
        return "AKHIL_AI";
    }


}
