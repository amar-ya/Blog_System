package org.example.blog_system.Repository;

import org.example.blog_system.Model.Post;
import org.example.blog_system.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer>
{
    Post findPostsById(Integer id);

    List<Post> findPostsByUserId(Integer userId);


    List<Post> findPostsByCategoryId(Integer categoryId);

    List<Post> findPostsByTitle(String title);

    @Query("select p from Post p where p.publishedAt between :start and :end")
    public List<Post> findPostsBetween(LocalDateTime start, LocalDateTime end);


}
