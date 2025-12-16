package com.rental.dto;

import lombok.Data;

@Data
public class ChatMessageDTO {
    private String receiverId;
    private String itemId;
    private String message;
}
