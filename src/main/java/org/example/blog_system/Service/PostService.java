package org.example.blog_system.Service;

import lombok.RequiredArgsConstructor;
import org.example.blog_system.Model.Category;
import org.example.blog_system.Model.Post;
import org.example.blog_system.Model.Users;
import org.example.blog_system.Repository.CategoryRepository;
import org.example.blog_system.Repository.PostRepository;
import org.example.blog_system.Repository.UsersRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService
{
    private final PostRepository postRepository;
    private final UsersRepository usersRepository;
    private final CategoryRepository categoryRepository;

    public List<Post> getAllPosts(){
        return postRepository.findAll();
    }

    public String addNewPost(Post post){
        Users auther = usersRepository.findUsersById(post.getUserId());
        Category category = categoryRepository.findCategoriesById(post.getCategoryId());
        if (auther != null && category != null){
            post.setPublishedAt(LocalDateTime.now());
            postRepository.save(post);
            return "success";
        }else if(auther == null){
            return "invalid user";
        }else {
            return "invalid category";
        }
    }

    public String updatePost(Integer id, Post post){
        Users auther = usersRepository.findUsersById(post.getUserId());
        Category category = categoryRepository.findCategoriesById(post.getCategoryId());
        if (auther != null && category != null){
            Post p = postRepository.findPostsById(id);
            p.setContent(post.getContent());
            p.setTitle(post.getTitle());
            p.setCategoryId(post.getCategoryId());
            postRepository.save(p);
            return "success";
        }else if(auther == null){
            return "invalid user";
        }else {
            return "invalid category";
        }
    }

    public boolean deletePost(Integer id){
        Post post = postRepository.findPostsById(id);
        if (post != null){
            postRepository.delete(post);
            return true;
        }
        return false;
    }

    public List<Post> findPostsByCategoryId(Integer category_Id){
        return postRepository.findPostsByCategoryId(category_Id);
    }

    public List<Post> findPostsByUserId(Integer userId){
        return postRepository.findPostsByUserId(userId);
    }

    public List<Post> findPostsByTitle(String title){
        return postRepository.findPostsByTitle(title);
    }

    public List<Post> findPostBetweenDates(LocalDateTime start, LocalDateTime end){
        return postRepository.findPostsBetween(start, end);
    }
}
