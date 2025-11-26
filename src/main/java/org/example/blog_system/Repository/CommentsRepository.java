package org.example.blog_system.Repository;

import org.example.blog_system.Model.Comments;
import org.example.blog_system.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentsRepository extends JpaRepository<Comments, Integer>
{
    Comments findCommentsById(Integer id);

    List<Comments> findCommentsByPostId(Integer postId);

    @Query("select c from Comments c where c.userId = :id")
    List<Comments> getCommentsByUserId(Integer id);
}
