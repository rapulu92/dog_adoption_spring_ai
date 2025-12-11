package com.deemslab.adoptions;

import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.client.transport.HttpClientSseClientTransport;
import org.springframework.ai.chat.client.advisor.PromptChatMemoryAdvisor;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.annotation.Id;
import org.springframework.data.repository.ListCrudRepository;

import javax.sql.DataSource;

@SpringBootApplication
public class AdoptionsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdoptionsApplication.class, args);
	}

	// Chat memory advisor bean ths is so the ai can
	// remember past conversations. you use id from request to distinguish users

	@Bean
	PromptChatMemoryAdvisor promptChatMemoryAdvisor(DataSource dataSource) {
		var jdbc = JdbcChatMemoryRepository
				.builder()
				.dataSource(dataSource)
				.build();

		var chatMessageWindow = MessageWindowChatMemory
				.builder()
				.chatMemoryRepository(jdbc)
				.build();

		return PromptChatMemoryAdvisor
				.builder(chatMessageWindow)
				.build();
	}

	@Bean
	McpSyncClient mcpSyncClient() {
		var mcp = McpClient
				.sync(HttpClientSseClientTransport.builder("http://localhost:8081").build()).build();
		mcp.initialize();
		return mcp;
	}

}
