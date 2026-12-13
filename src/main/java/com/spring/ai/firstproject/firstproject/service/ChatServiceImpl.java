package com.spring.ai.firstproject.firstproject.service;

import com.spring.ai.firstproject.firstproject.entity.Tut;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import javax.print.Doc;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.stream.Collectors;

@Service
public class ChatServiceImpl implements ChatService{

    @Value("classpath:/prompts/user-message.st")
    private Resource userMessage;

    @Value("classpath:/prompts/system-message.st")
    private Resource systemMessage;

    ChatClient chatClient;

    VectorStore vectorStore;

    //If we are not using OpenAiChatOptions
//    public ChatServiceImpl(ChatClient.Builder chatClient){
//        this.chatClient=chatClient.build();
//    }

    public ChatServiceImpl(ChatClient chatClient, VectorStore vectorStore){
        this.chatClient= chatClient;
        this.vectorStore=vectorStore;
    }

    @Override
    public String chat(String query) {
      String prompt = "tell me about Virat Kholi in 2 lines?";

      //call the llm for response
        //useCase1:
        //way-1 to user prompt()
//        String content = chatClient
//                .prompt()
//                .user(prompt)
//                .system("As a expert in cricket")
//                .call()
//                .content();

        //way-2 to use prompt by passing prompt object.
        //useCase2:
        Prompt prompt1 = new Prompt(query);//prompt);
//      String content=chatClient
//                .prompt(prompt1)
//                .call()
//                .content();

        //useCase-3: How to get chatResponse, as of now we're getting String output but we want via chatReponse.
        String content = chatClient
                .prompt(prompt1)
                .call()
                .chatResponse()
                .getResult()
                .getOutput()
                .getText();

        //useCase4:
        //Try to get metadata.
//        var metadata = chatClient
//                .prompt(prompt1)
//                .call()
//                .chatResponse()
//                .getMetadata();
//
//        System.out.println(metadata);


        return content;
      //  return "";
    }

    @Override
    public Tut chatTut(String query) {
        Prompt prompt1 = new Prompt(query);
        //useCase5: Consider useCase3 where we want to store our input data from llm not in string
        // but in java object.
        Tut tut = chatClient
                .prompt(prompt1)
                .call()
                .entity(Tut.class); //we will entity type -> class

        return tut;

    }

    @Override
    public List<Tut> listChatTut(String query) {
        Prompt prompt1 = new Prompt(query);
        //useCase6: Instead of Tut if we want list of Tut
        List<Tut> listOfTut = chatClient
                .prompt(prompt1)
                .call()
                .entity(new ParameterizedTypeReference<List<Tut>>() {}); //we will have list of Tut


        return listOfTut;
    }

    //useCase-7: ChatOptions UseCase where we can we multiple default Options for one specific query.
    //prompt: tell me about java in 50 words
    // If we want below options to be used by all chatClient users, then we need to have it at constructor level.
    public List<Tut> defaultChatOptions(String query) {
        Prompt prompt1 = new Prompt(query, OpenAiChatOptions.builder()
                .model("gpt-6-luna")
              //  .temperature(0.3)
                .maxCompletionTokens(200)
                .build());
        //useCase6: Instead of Tut if we want list of Tut
        List<Tut> listOfTut = chatClient
                .prompt(prompt1)
                .call()
                .entity(new ParameterizedTypeReference<List<Tut>>() {}); //we will have list of Tut


        return listOfTut;
    }

    //use8: Fluent API
    public String promptTemplate(String query){

        Prompt prompt = new Prompt(query);
        //modify this prompt and add extra things to prompt and make it more interactive
        String queryStr = "As an expert in coding and programming. Always write program in java. Now reply this question:{query}";

        var tutorials = chatClient
                .prompt()
                .user(u -> u.text(queryStr).param("query", query))
                .call()
                .content();

        return tutorials;
    }

    //use 9: PromptTemplate
    public String chatTemplate(String query){
        //first step
        PromptTemplate strTemplate = PromptTemplate.builder()
                .template("What is {techName}? tell me also about {techExmple}").build();

        //render the template
        String renderedMessage = strTemplate.render(Map.of(
                "techName", "Spring",
                "techExmple", "Spring exception"
        ));

        Prompt prompt = new Prompt(renderedMessage);
        return this.chatClient.prompt(prompt).call().content();
    }

    //useCase 10: PromptTemplate and SystemTemplate
//    public String systemAndPromptTemplate(String query){
//
//        //System Template
//        var systemPromptTemplate= SystemPromptTemplate
//                .builder()
//                .template("You are helpful coding assistant. You are expert in coding")
//                .build();
//
//        var systemMessage = systemPromptTemplate.createMessage();
//
//        //Prompt Template
//        var userPromptTemplate = PromptTemplate
//                .builder()
//                .template("What is {techName}? tell me also about {techExample}")
//                .build();
//        var userMessage = userPromptTemplate.createMessage(Map.of(
//                "techName", "Spring",
//                "techExample", "Spring exception"
//        ));
//        Prompt prompt = new Prompt(systemMessage, userMessage);
//        return this.chatClient.prompt(prompt).call().content();
//    }

    //chatgpt code
    //useCase 10: PromptTemplate and SystemTemplate
    public String systemAndPromptTemplate(String query) {

        // System Prompt
        SystemPromptTemplate systemPromptTemplate =
                SystemPromptTemplate.builder()
                        .template("""
                            You are a helpful coding assistant.
                            You are an expert in programming and software development.
                            """)
                        .build();

        var systemMessage = systemPromptTemplate.createMessage();

        // User Prompt
        PromptTemplate userPromptTemplate =
                PromptTemplate.builder()
                        .template("""
                            What is {techName}?
                            Also explain {techExample}.
                            """)
                        .build();

        var userMessage = userPromptTemplate.createMessage(
                Map.of(
                        "techName", query,
                        "techExample", "Spring exception"
                )
        );

        // Combine messages
        Prompt prompt = new Prompt(
                List.of(systemMessage, userMessage)
        );

        // Call LLM
        String response = chatClient.prompt(prompt)
                .call()
                .content();

        System.out.println("AI Response: " + response);

        return response;
    }



//chatgpt-2 , as previous systemAndPromptTemplate method was returing empty response due to less max token configured.
//    public String systemAndPromptTemplate(String query) {
//
//        ChatResponse response = chatClient.prompt()
//                .system("You are a helpful coding assistant.")
//                .user("What is " + query + "? Explain with an example.")
//                .call()
//                .chatResponse();
//
//        if (response == null || response.getResult() == null) {
//            System.out.println("No generation returned by model");
//            return "";
//        }
//
//        var generation = response.getResult();
//        var output = generation.getOutput();
//        var metadata = generation.getMetadata();
//
//        System.out.println("Response ID: " + response.getMetadata().getId());
//        System.out.println("Model output: " + output.getText());
//        System.out.println("Finish reason: " + metadata.getFinishReason());
//        System.out.println("Finish category: " + metadata.getFinishReasonCategory());
//        System.out.println("Reasoning parts: " + output.getReasoning().size());
//        System.out.println("Tool calls: " + output.getToolCalls().size());
//
//        return output.getText();
//    }

    //useCase11: Saving data into vector db
    @Override
    public void saveData(List<String> list) {
       List<Document> documentList =list.stream().map(item -> new Document(item))
               .collect(Collectors.toList());
       this.vectorStore.add(documentList);
    }

    //useCase12: Fetching Data from vector db --> rag.
    @Override
    public String ragChatTemplate(String query) {

        //load data from vector database
        SearchRequest searchRequest = SearchRequest.builder()
                .topK(5)
                .similarityThreshold(0.5)
                .query(query)
                .build();
        //similar result user query
        List<Document> documents = this.vectorStore.similaritySearch(searchRequest);
        List<String> docoumentList = documents.stream()
                .map(item-> item.getText()).collect(Collectors.toList());
        //pass in context
        String contextData = String.join(", ", docoumentList);

        System.out.println("Context Data:"+ contextData);


        return this.chatClient
                .prompt()
                .system(system ->
                        system.text(this.systemMessage).param("documents",contextData))
                .user(user ->
                        user.text(this.userMessage).param("query", query))
                .call()
                .content();
    }
}
