package com.example.chatapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.chatapp.model.Message;

public interface MessageRepository extends JpaRepository<Message, Long> {
    @Query("""
            SELECT m FROM Message m 
            WHERE (m.senderId = :user1Id AND m.receiverId = :user2Id )
            OR (m.senderId = :user2Id AND m.receiverId = :user1Id)
            ORDER BY m.createdAt ASC
            """)
            List<Message> findConversation(
                @Param("user1Id") Long user1Id,
                @Param("user2Id") Long user2Id
            );
}
