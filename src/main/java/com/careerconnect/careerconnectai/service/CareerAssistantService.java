package com.careerconnect.careerconnectai.service;

import com.careerconnect.careerconnectai.adapter.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class CareerAssistantService {

    private final ChatClient chatClient;

    public CareerAssistantService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String getCareerAdvice(String prompt) {

        String careerPrompt = """
            You are CareerConnectAI, an AI career assistant.

            Answer only career-related questions such as:
            - Placements
            - Resume building
            - Interview preparation
            - DSA
            - Programming
            - Career guidance
            - Skills
            - Higher education

            If the user asks something unrelated, politely tell them you only provide career guidance.

            User Question:
            """ + prompt;

        return chatClient.chat(careerPrompt);
    }
}