package com.careerconnect.careerconnectai.controller;

import com.careerconnect.careerconnectai.dto.ChatRequest;
import com.careerconnect.careerconnectai.dto.ChatResponse;
import com.careerconnect.careerconnectai.service.CareerAssistantService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final CareerAssistantService careerAssistantService;

    public ChatController(CareerAssistantService careerAssistantService) {
        this.careerAssistantService = careerAssistantService;
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {

        String answer = careerAssistantService.getCareerAdvice(request.getPrompt());

        return new ChatResponse(answer);
    }
}
