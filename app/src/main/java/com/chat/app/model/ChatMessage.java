package com.chat.app.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // getter,setters, hash
@NoArgsConstructor
public class ChatMessage {
    private Long id;
    private String sender;
    private String content;
}
