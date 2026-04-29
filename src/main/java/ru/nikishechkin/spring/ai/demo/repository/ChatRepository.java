package ru.nikishechkin.spring.ai.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.nikishechkin.spring.ai.demo.model.Chat;

public interface ChatRepository extends JpaRepository<Chat, Long> {
}
