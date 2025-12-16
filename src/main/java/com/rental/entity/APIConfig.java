package com.rental.entity;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "api_config")
@NoArgsConstructor
@AllArgsConstructor
public class APIConfig {

    private String key;
    private String value;
}
