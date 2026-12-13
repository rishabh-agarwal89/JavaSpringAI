package com.spring.ai.firstproject.firstproject.controller;

import com.spring.ai.firstproject.firstproject.entity.Tut;
import com.spring.ai.firstproject.firstproject.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
public class ChatController {

   // @Autowired
    //Step-1 without service
   // ChatClient chatClient;

    @Autowired
    ChatService chatService;

    //Step-1 without service either ChatClient.Builder or ChatModel
//    public ChatController(ChatClient.Builder builder){//ChatModel chatModel){
//         this.chatClient=builder.build();
//       // System.out.println(chatModel.getClass().getName());
//      //  this.chatClient = ChatClient.builder(chatModel).build();
//    }

    public ChatController(ChatService chatService){
        this.chatService=chatService;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value="q",required=true) String q){
     // Step-1 Without service
     //   var resultResponse = chatClient.prompt(q).call().content();
        return ResponseEntity.ok(chatService.chat(q));
    }

    @GetMapping("/tutEntity")
    public ResponseEntity<Tut> chatEntity(@RequestParam(value="q",required=true) String q){
        // Step-1 Without service
        //   var resultResponse = chatClient.prompt(q).call().content();
        return ResponseEntity.ok(chatService.chatTut(q));
    }

    //prompt: list me 5 programming language
    @GetMapping("/listOfTutEntity")
    public ResponseEntity<List<Tut>> listOfChatEntity(@RequestParam(value="q",required=true) String q){
        // Step-1 Without service
        //   var resultResponse = chatClient.prompt(q).call().content();
        return ResponseEntity.ok(chatService.listChatTut(q));
    }


    //Don't use it as we have moved chatOptions to AiConfig class, and can use ChatClient bean, and can use
    //it throughout project.
    @GetMapping("/chatOptions")
    public ResponseEntity<List<Tut>> defaultChatOptions(@RequestParam(value="q",required=true) String q){
        // Step-1 Without service
        //   var resultResponse = chatClient.prompt(q).call().content();
        return ResponseEntity.ok(chatService.defaultChatOptions(q));
    }

    //Prompt: write a program for prime number
    @GetMapping("/promptTemplate")
    public ResponseEntity<String> getPromptTemplate(@RequestParam(value="q",required=true) String q){
        return ResponseEntity.ok(chatService.promptTemplate(q));
    }

    @GetMapping("/chatTemplate")
    public ResponseEntity<String> chatTemplate(@RequestParam(value="q", required = true) String q){
        return ResponseEntity.ok(chatService.chatTemplate(q));
    }

    @GetMapping("/promptAndChatTemplate")
    public ResponseEntity<String> systemAndPromptTemplate(@RequestParam(value="q", required = true) String q){
        return ResponseEntity.ok(chatService.systemAndPromptTemplate(q));
    }

    @GetMapping("/ragChatTemplate")
    public ResponseEntity<String> getRagChatTemplate(@RequestParam(value="q", required = true) String q){
        return  ResponseEntity.ok(chatService.ragChatTemplate(q));
    }
}
