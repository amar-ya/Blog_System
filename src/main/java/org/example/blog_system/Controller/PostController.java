package org.example.blog_system.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.blog_system.Api.ApiResponse;
import org.example.blog_system.Model.Post;
import org.example.blog_system.Repository.PostRepository;
import org.example.blog_system.Service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/post")
@RequiredArgsConstructor
public class PostController
{
    private final PostService postService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllPosts(){
        List<Post> posts = postService.getAllPosts();
        if (posts.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No posts found"));
        }else {
            return ResponseEntity.status(200).body(posts);
        }
    }

    @PostMapping("/publish")
    public ResponseEntity<?> publishPost(@RequestBody @Valid Post post, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }else {
            String publish = postService.addNewPost(post);
            if (publish.equals("success")){
                return ResponseEntity.status(200).body(new ApiResponse("Post added successfully"));
            }else {
                return ResponseEntity.status(400).body(new ApiResponse(publish));
            }
        }
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Integer id, @RequestBody @Valid Post post, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }else {
            String editPost = postService.updatePost(id, post);
            if (!editPost.equals("success")){
                return ResponseEntity.status(400).body(new ApiResponse(editPost));
            }else {
                return ResponseEntity.status(200).body(new ApiResponse("Post updated successfully"));
            }
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Integer id){
        boolean deleted = postService.deletePost(id);
        if (deleted){
            return ResponseEntity.status(200).body(new ApiResponse("Post deleted successfully"));
        }else {
            return ResponseEntity.status(400).body(new ApiResponse("Post not found"));
        }
    }

    @GetMapping("/get/category/{id}")
    public ResponseEntity<?> getPostsByCategoryId(@PathVariable Integer id){
        List<Post> posts = postService.findPostsByCategoryId(id);
        if (posts.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No posts found"));
        }else {
            return ResponseEntity.status(200).body(posts);
        }
    }

    @GetMapping("/get/user/{id}")
    public ResponseEntity<?> getPostByUserId(@PathVariable Integer id){
        List<Post> posts = postService.findPostsByUserId(id);
        if (posts.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No posts found"));
        }else {
            return ResponseEntity.status(200).body(posts);
        }
    }

    @GetMapping("/get/title/{title}")
    public ResponseEntity<?> getPostByTitle(@PathVariable String title){
        List<Post> posts = postService.findPostsByTitle(title);
        if (posts.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No posts found"));
        }else {
            return ResponseEntity.status(200).body(posts);
        }
    }

    @GetMapping("/get/date/{start}/{end}")
    public ResponseEntity<?> getPostByDate(@PathVariable LocalDateTime start, @PathVariable LocalDateTime end){
        List<Post> p = postService.findPostBetweenDates(start, end);
        if (p.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No posts found"));
        }else {
            return ResponseEntity.status(200).body(p);
        }
    }


}
