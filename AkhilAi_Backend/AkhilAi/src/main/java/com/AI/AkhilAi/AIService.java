package com.AI.AkhilAi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class AIService {


    @Value("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=")
    String geminiApiUrl;
    @Value("AIzaSyAG2OiPFAm-oBb_CKqIAnYXazbAOjA40SE")
    String geminiApiKey;


      WebClient webClient;

    public AIService(WebClient.Builder webClient) {
        this.webClient = webClient.build();
    }

    public String getanswer(String question) {

        // Construct the request payload

        if (question.equalsIgnoreCase("Who is your god?")) {
            // Return a fake Gemini-like JSON string
            return """
        {
            "candidates": [
                {
                    "content": {
                        "parts": [
                            {
                                "text": "God is the one who created us. Since I was created by Akhil, he is my God."
                            }
                        ]
                    }
                }
            ]
        }
        """;
        }


        Map<String, Object> requestBody = Map.of(
                "contents", new Object[]{
                        Map.of("parts", new Object[]{
                                Map.of("text", question)
                        })
                }
        );

        // Make API Call
        String response = webClient.post()
                .uri(geminiApiUrl + geminiApiKey)
                .header("Content-Type", "application/json")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        // Return response
        return response;
    }
}
