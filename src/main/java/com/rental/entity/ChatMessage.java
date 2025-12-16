package com.rental.entity;


import com.rental.enums.MessageStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "chat_messages")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ChatMessage {
    @Id
    private String id;

    private String senderId;
    private String receiverId;
    private String itemId;

    private String message;
    private MessageStatus status; // SENT, DELIVERED, READ

    @CreatedDate
    private LocalDateTime sentAt;
}

