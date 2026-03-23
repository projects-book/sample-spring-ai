package com.sample.spring.ai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/openai")
public class OpenAIController {

    private ChatClient chatClient;

    @Autowired
    private VectorStore vectorStore;

    @Autowired
    @Qualifier("openAiEmbeddingModel")
    private EmbeddingModel embeddingModel;

    public OpenAIController(OpenAiChatModel chatModel) {
        this.chatClient = ChatClient.create(chatModel);
    }

//    ChatMemory chatMemory = MessageWindowChatMemory.builder().build();
//
//    public OpenAIController(ChatClient.Builder builder)
//    {
//        this.chatClient = builder
//                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
//                .build();
//    }

    @GetMapping("/{message}")
    public ResponseEntity<String> getMessage(@PathVariable String message) {
        return ResponseEntity.ok(chatClient.prompt(message).call().content());
    }


    @PostMapping("/recommend")
    public ResponseEntity<String> recommend(@RequestParam String type, @RequestParam String year, @RequestParam String language){

        String template = """
                I want to watch a {type} movie tonight with good rating,
                looking for movies around this year {year},
                This language I am looking is {language},
                Suggest me one specific movie and tell me the cast and length of the movie.
                """;


        PromptTemplate promptTemplate = new PromptTemplate(template);
        Prompt prompt = promptTemplate.create(Map.of("type", type, "year", year, "language", language));

        String response  = chatClient
                .prompt(prompt)
                .call()
                .content();

        return ResponseEntity.ok(response);

    }

    @PostMapping("/ask")
    public ResponseEntity<String> askUsingRAG(@RequestParam String query){
        System.out.println("Query is :: "+query);
        return ResponseEntity.ok(chatClient
                .prompt(query)
                .advisors(QuestionAnswerAdvisor.builder(vectorStore).build())
                .call()
                .content());
    }



}
