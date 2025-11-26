package org.example.blog_system.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.blog_system.Api.ApiResponse;
import org.example.blog_system.Model.Users;
import org.example.blog_system.Service.UsersService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UsersController
{
    private final UsersService usersService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers(){
        List<Users> users = usersService.getAllUsers();
        if (users.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("there is no registered users yet"));
        }else {
            return ResponseEntity.status(200).body(users);
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody @Valid Users users, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }else {
            usersService.registerUser(users);
            return ResponseEntity.status(201).body(new ApiResponse("User registered successfully"));
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody @Valid Users users, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }else {
            boolean result = usersService.updateUser(id, users);
            if (result){
                return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));
            }else {
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));
            }
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        boolean result = usersService.deleteUser(id);
        if (result){
            return ResponseEntity.status(200).body(new ApiResponse("User deleted successfully"));
        }else {
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
    }

    @GetMapping("/get/post/{id}")
    public ResponseEntity<?> findAuthorOfPost(@PathVariable Integer id){
        Users u = usersService.getUserByPost(id);
        if (u != null){
            return ResponseEntity.status(200).body(u);
        }else {
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
    }

    @GetMapping("/get/comment/{id}")
    public ResponseEntity<?> findAuthorOfComment(@PathVariable Integer id){
        Users u = usersService.getUserByComment(id);
        if (u != null){
            return ResponseEntity.status(200).body(u);
        }else {
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
    }
}
