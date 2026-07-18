package com.careerconnect.careerconnectai.adapter;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.Map;

@Component
public class OllamaChatClient implements ChatClient {

    private final RestClient restClient;

    public OllamaChatClient(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public String chat(String prompt) {

        Map<String, Object> body = new HashMap<>();
        body.put("model", "llama3.2:3b");
        body.put("prompt", prompt);
        body.put("stream", false);

        Map response = restClient.post()
                .uri("/api/generate")
                .body(body)
                .retrieve()
                .body(Map.class);

        return response.get("response").toString();
    }
}