package org.example.blog_system.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Users
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "username is required")
    @Column(columnDefinition = "varchar(20) not null")
    private String username;
    @NotEmpty(message = "password is required")
    @Pattern(regexp = "^[a-zA-Z0-9]+$",message = "password should only contains small/capital letters and numbers")
    @Column(columnDefinition = "varchar(20) not null")
    private String password;
    @Email
    @Column(columnDefinition = "varchar(35) unique")
    private String email;
    private LocalDateTime registeredAt = LocalDateTime.now();
}
