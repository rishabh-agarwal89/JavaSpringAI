package com.spring.ai.firstproject.firstproject.service;

import com.spring.ai.firstproject.firstproject.entity.Tut;

import java.util.List;

public interface ChatService {

    String chat(String query);

    Tut chatTut(String query);

    List<Tut> listChatTut(String query);

    List<Tut> defaultChatOptions(String query);

    String promptTemplate(String query);

    String chatTemplate(String query);

    String systemAndPromptTemplate(String query);

    void saveData(List<String> list);

    public String ragChatTemplate(String query);
}
