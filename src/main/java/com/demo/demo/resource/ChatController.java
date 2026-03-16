package com.demo.demo.resource;

//import com.demo.demo.tools.DatabaseTools;
import com.demo.demo.tools.DatabaseTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

@RestController
public class ChatController {
    private static final Logger log = Logger.getLogger(ChatController.class.getName());
    private final ChatClient chatClient;
    private final DatabaseTools databaseTools;

    @Autowired
    public ChatController(ChatClient.Builder geminiChatClientBuilderDatabaseTools, DatabaseTools databaseTools) {
        this.chatClient = geminiChatClientBuilderDatabaseTools.build();
        this.databaseTools = databaseTools;

    }

    @GetMapping("/db-query")
    public String dbChat(@RequestParam String question) {
        log.info("Received DB question: " + question);
    return chatClient.prompt(question)
                .tools(databaseTools)
                .call()
                .content();
    }


    @GetMapping("/chat")
    public String chat(@RequestParam String question) {
        log.info("Received question: " + question);
        return chatClient.prompt(question)
                .call()
                .content();
    }
}
