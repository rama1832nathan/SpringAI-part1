package com.example.SpringAi.demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
//import static org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor.;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

    @Bean
    CommandLineRunner commandLineRunner(ChatClient.Builder builder) {

        ChatMemory m = MessageWindowChatMemory.builder().maxMessages(10).build();

        ChatClient c = builder.defaultAdvisors
                (MessageChatMemoryAdvisor.builder(m).build())
                .build();

        return args -> {

            String conversationId = "1";

            String r1 = c.prompt("My name is Ramanathan")
                    .advisors(a -> a.params(java.util.Map.of("chat_memory_conversation_id", conversationId)))
                    .call().content();
            System.out.println(r1);

            String r2 = c.prompt("Whats my name")
                    .advisors(a -> a.params(java.util.Map.of("chat_memory_conversation_id", conversationId)))
                    .call().content();
            System.out.println(r2);


            String r3 = c.prompt("Greet me using my name")
                    .advisors(a -> a.params(java.util.Map.of("chat_memory_conversation_id", conversationId)))
                    .call().content();
            System.out.println(r3);

        };
    }

}
