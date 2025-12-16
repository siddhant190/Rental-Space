package com.rental.entity;

import jakarta.validation.constraints.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Data
@Document(collection = "users")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {

    @Id
    private String id;

    private String name;

    @Indexed(unique = true, sparse = true)
    private String email;

    private String password; //only for email login

    @Indexed(unique = true, sparse = true) @Size(min = 10, max = 10)
    private String mobile;

    @Builder.Default
    private boolean isGoogleUser = false;

    @Builder.Default
    private boolean isMobileUser = false;

    @Builder.Default
    private boolean isVerified = false;

    private List<String> favoriteItemIds = new ArrayList<>();

    @Builder.Default
    private Set<String> roles = Set.of("USER");

    @CreatedDate
    private LocalDateTime createdAt;
    @LastModifiedDate
    private LocalDateTime updatedAt;

}
