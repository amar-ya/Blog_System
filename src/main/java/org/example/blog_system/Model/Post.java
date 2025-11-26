package org.example.blog_system.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Post
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "title is required")
    @Column(columnDefinition = "varchar(35) not null")
    @Size(min = 4, max = 35, message = "the title length should be between 4 and 35 characters")
    private String title;
    @Size(min = 5, max = 1000, message = "the content shouldn't be smaller than 5 and longer than 1000")
    @NotEmpty(message = "content is required")
    @Column(columnDefinition = "varchar(1000) not null")
    private String content;
    private LocalDateTime publishedAt = LocalDateTime.now();
    @NotNull(message = "what is the category's ID")
    private Integer categoryId;
    @NotNull(message = "who wrote this post?")
    private Integer userId;
}
