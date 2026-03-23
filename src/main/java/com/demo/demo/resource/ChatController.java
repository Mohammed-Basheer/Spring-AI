package com.demo.demo.resource;

import com.demo.demo.tools.DatabaseTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

@RestController
public class ChatController {
    private static final Logger log = Logger.getLogger(ChatController.class.getName());
    private final ChatClient openAiChatClient;
    private final ChatClient geminiChatClient;
    private final DatabaseTools databaseTools;


    @Autowired
    public ChatController(
                          DatabaseTools databaseTools,
                          OpenAiChatModel openAiModel,
                          GoogleGenAiChatModel geminiModel) {
        this.databaseTools = databaseTools;
        this.openAiChatClient = ChatClient.builder(openAiModel).build();
        this.geminiChatClient = ChatClient.builder(geminiModel).build();
    }

    @GetMapping("/chatgpt")
    public String askGpt(@RequestParam String question) {
        log.info("Received OpenAI question: " + question);
        return openAiChatClient.prompt(question)
                .call()
                .content();
    }


    @GetMapping("/gemini")
    public String askGemini(@RequestParam String question) {
        log.info("Received Gemini question: " + question);
        return geminiChatClient.prompt(question)
                .call()
                .content();
    }

    @GetMapping("/db-query")
    public String dbChat(@RequestParam String question, @RequestParam String model) {
        log.info("Received DB question: " + question);
        ChatClient dbChatClient = "gemini".equalsIgnoreCase(model) ? geminiChatClient : openAiChatClient;
        return dbChatClient.prompt(question)
                .tools(databaseTools)
                .call()
                .content();
    }
}
