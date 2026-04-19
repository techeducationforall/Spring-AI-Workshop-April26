package com.example.demo.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;
import org.springframework.ai.chat.prompt.Prompt;

@Service
public class ChatService {

	private final ChatModel chatModel;
	public ChatService(ChatModel chatModel)
	{
		this.chatModel = chatModel;
	}
	
	public String askAI(String prompt)
	{
		OpenAiChatOptions options = new OpenAiChatOptions().builder()
		.model("gpt-5.1")
		.maxCompletionTokens(500)
		.temperature(0.7)
		.build();
		
		ChatResponse response = chatModel.call(new Prompt(prompt,options));
		System.out.println(response);
		return  response.getResult().getOutput().getText();
	}
	
}
