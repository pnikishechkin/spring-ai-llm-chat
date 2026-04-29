package ru.nikishechkin.spring.ai.demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringAiLlmChatApplication {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {
        // return builder.defaultOptions(OllamaOptions.builder().temperature(100))
        return builder.build();
    }

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(SpringAiLlmChatApplication.class, args);
//        ChatClient chatClient = context.getBean(ChatClient.class);
//        System.out.println(
//            chatClient.prompt().user("Дай первую строчку Bohemian Rhapsody").call().content()
//        );
    }
}
