package ru.nikishechkin.spring.ai.demo.services;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.nikishechkin.spring.ai.demo.model.Chat;
import ru.nikishechkin.spring.ai.demo.model.ChatEntry;
import ru.nikishechkin.spring.ai.demo.model.Role;
import ru.nikishechkin.spring.ai.demo.repository.ChatRepository;

import java.util.List;

import static ru.nikishechkin.spring.ai.demo.model.Role.ASSISTANT;
import static ru.nikishechkin.spring.ai.demo.model.Role.USER;

@Service
public class ChatService {

    @Autowired
    private ChatRepository chatRepository;

    @Autowired
    private ChatService myProxy;

    @Autowired
    private ChatClient chatClient;

    public List<Chat> getAllChats() {
        return chatRepository.findAll(
            Sort.by(Sort.Direction.DESC, "createdAt")
        );
    }

    public Object getChat(Long chatId) {
        return chatRepository.findById(chatId).orElseThrow();
    }

    public Chat createNewChat(String title) {
        Chat chat = Chat.builder().title(title).build();
        return chatRepository.save(chat);
    }

    public void deleteChat(Long chatId) {
        chatRepository.deleteById(chatId);
    }

    @Transactional
    public void proceedInteraction(Long chatId, String prompt) {
        myProxy.addChatEntry(chatId, prompt, USER);
        String answer = chatClient.prompt().user(prompt).call().content();
        myProxy.addChatEntry(chatId, answer, ASSISTANT);
    }

    @Transactional
    public void addChatEntry(Long chatId, String prompt, Role role) {
        Chat chat = chatRepository.findById(chatId).orElseThrow();
        chat.addEntry(ChatEntry.builder().role(role).content(prompt).build());
    }
}
