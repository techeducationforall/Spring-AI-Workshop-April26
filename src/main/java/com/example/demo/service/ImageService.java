package com.example.demo.service;


import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.stereotype.Service;

@Service
public class ImageService {
	private final OpenAiImageModel imageModel;
	public ImageService(OpenAiImageModel  imageModel) {
		this.imageModel = imageModel;
	}
	
	public String generateImage(String prompt) {
		
		OpenAiImageOptions imageOptions = OpenAiImageOptions.builder()
				.quality("hd")
				.N(1)
				.height(1024)
				.width(1024)
				//.size("1024x1024")
				.build();
		
		
		ImageResponse response = imageModel.call(new ImagePrompt(prompt, imageOptions));
		System.out.println(response.getResult());
		return response.getResult().getOutput().getUrl();
	}

}
