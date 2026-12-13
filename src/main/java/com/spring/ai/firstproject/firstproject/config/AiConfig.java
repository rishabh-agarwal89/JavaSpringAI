package com.spring.ai.firstproject.firstproject.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
}
