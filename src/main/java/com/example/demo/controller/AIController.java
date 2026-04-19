package com.example.demo.controller;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.AudioService;
import com.example.demo.service.ChatService;
import com.example.demo.service.ImageService;

@RestController
public class AIController {
	
	@Autowired
	private ChatService chatService;
	
	@Autowired
	private AudioService audioService;
	
	@Autowired
	private ImageService imageService;
	
	@GetMapping("/hello")
	public String hello() {
		return "Hello, from Cloud Platform!";
	}
	
	
	//localhost:8080/ask?prompt=what is your version?
	//localhost:8080/ask?prompt=Give top 10 java interview questions in html format
	@GetMapping("/ask")
	public String askAI(@RequestParam String prompt)
	{
	return chatService.askAI(prompt);
	}
	
	//localhost:8080/generate-audio?text=Hey are you my chatbot?
	@GetMapping("/generate-audio")
	public String generateAudio(@RequestParam String text) throws IOException
	{
		return audioService.convertTextToSpeech(text);
	}
	
	//localhost:8080/generate-image?prompt=generate an image of a cat sitting on a laptop
	//generate an image to promote java full stack development program which is starting from 25th april
	//It will generate a url copy and paste in browser to see the image
	@GetMapping("/generate-image")
	public String generateImage(@RequestParam String prompt) throws IOException
	{
		return imageService.generateImage(prompt);
	}
}
