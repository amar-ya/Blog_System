package org.example.blog_system.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.blog_system.Api.ApiResponse;
import org.example.blog_system.Model.Comments;
import org.example.blog_system.Model.Post;
import org.example.blog_system.Service.CommentsService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/comment")
@RequiredArgsConstructor
public class CommentsController
{
    private final CommentsService commentsService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllComments(){
        List<Comments> comments = commentsService.getAllComments();
        if (comments.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No comments found"));
        }else {
            return ResponseEntity.status(200).body(comments);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<?> addComment(@RequestBody @Valid Comments comments, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }else {
            String comment = commentsService.addComment(comments);
            if (comment.equals("success")){
                return ResponseEntity.status(201).body(new ApiResponse("Comment added successfully"));
            }else {
                return ResponseEntity.status(400).body(new ApiResponse(comment));
            }
        }
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<?> editComment(@PathVariable Integer id,@RequestBody @Valid Comments comments, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }else {
            String result = commentsService.updateComment(id, comments);
            if (result.equals("success")){
                return ResponseEntity.status(200).body(new ApiResponse("Comment edited successfully"));
            }else {
                return ResponseEntity.status(400).body(new ApiResponse(result));
            }
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Integer id){
        boolean deleted = commentsService.deleteComment(id);
        if (deleted){
            return ResponseEntity.status(200).body(new ApiResponse("Comment deleted successfully"));
        }else {
            return ResponseEntity.status(400).body(new ApiResponse("Comment not found"));
        }
    }

    @GetMapping("/get/category/{id}")
    public ResponseEntity<?> getPostsByCategoryId(@PathVariable Integer id){
        List<Comments> comments = commentsService.getCommentsOfPost(id);
        if (comments.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No posts found"));
        }else {
            return ResponseEntity.status(200).body(comments);
        }
    }


    @GetMapping("/get/user-id/{id}")
    public ResponseEntity<?> getCommentsByUserId(@PathVariable Integer id){
        List<Comments> comments = commentsService.getCommentsOfUser(id);
        if (comments.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No comments found"));
        }else {
            return ResponseEntity.status(200).body(comments);
        }
    }


}
