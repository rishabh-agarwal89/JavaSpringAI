package com.spring.ai.firstproject.firstproject.config;

import com.google.errorprone.annotations.InlineMe;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.BaseChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AiConfig {

   /* @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {

        return chatClientBuilder
                .defaultOptions(
                        OpenAiChatOptions.builder()
                                .model("gpt-6-luna")
                                .maxCompletionTokens(1000)
                )
                .build();
    }*/

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {

        return builder
                .defaultOptions(
                        OpenAiChatOptions.builder()
                                .model("gpt-6-luna")
                                .maxCompletionTokens(4000)
                                .reasoningEffort("low") //reasoningEffort controls how much thinking effort an AI reasoning model uses before generating its final answer.
                              //  .build()
                )
                .build();
    }

    //Need to check ChatMemory for useCase of RAG
//    @Bean
//    public ChatMemory chatMemory(){
//        InMemoryChatMemoryRepository inMemoryChatMemoryRepository = new InMemoryChatMemoryRepository()
//        return MessageWindowChatMemory.builder().maxMessages(10).chatMemoryRepository(inMemoryChatMemoryRepository).build();
//    }

//    @Bean
//    public ChatClient chatClient(ChatClient.Builder builer, ChatMemory chatMemory){
//        MessageChatMemoryAdvisor memoryChatMemoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory).build();
//        return builer
//                .defaultSystem(memoryChatMemoryAdvisor, new SimpleLoggerAdvisor(), new SafeGuardAdvisor(List.of("games")))
//            //    .defaultSystem()
//                .defaultOptions(
//                        OpenAiChatOptions.builder()
//                                .model("gpt-6-luna")
//                                .maxCompletionTokens(4000)
//                                .reasoningEffort("low") //reasoningEffort controls how much thinking effort an AI reasoning model uses before generating its final answer.
//                        //  .build()
//                )
//                .build();
//
//
//    }
}
