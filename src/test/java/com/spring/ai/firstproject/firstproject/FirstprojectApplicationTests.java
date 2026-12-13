package com.spring.ai.firstproject.firstproject;

import com.spring.ai.firstproject.firstproject.helper.Helper;
import com.spring.ai.firstproject.firstproject.service.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FirstprojectApplicationTests {

	@Autowired
	private ChatService chatService;

	@Test
	void saveDataToVectorDatabase(){
		System.out.println("saving data to database");
		this.chatService.saveData(Helper.getData());
		System.out.println("data is saved successfully!!");
	}

}
