package org.example.blog_system.Service;

import lombok.RequiredArgsConstructor;
import org.example.blog_system.Model.Comments;
import org.example.blog_system.Model.Post;
import org.example.blog_system.Model.Users;
import org.example.blog_system.Repository.CommentsRepository;
import org.example.blog_system.Repository.PostRepository;
import org.example.blog_system.Repository.UsersRepository;
import org.springframework.stereotype.Service;

import javax.xml.stream.events.Comment;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentsService
{
    private final CommentsRepository commentsRepository;
    private final PostRepository postRepository;
    private final UsersRepository usersRepository;


    public List<Comments> getAllComments(){
        return commentsRepository.findAll();
    }


    public String addComment(Comments comment){
        Users commentor = usersRepository.findUsersById(comment.getUserId());
        Post post = postRepository.findPostsById(comment.getPostId());
        if (post != null && commentor !=null){
            comment.setCommentDate(LocalDateTime.now());
            commentsRepository.save(comment);
            return "success";
        }else if (post == null){
            return "this post does not exist";
        }else {
            return "this user doesnt exist";
        }
    }

    public String updateComment(Integer id, Comments comment){
        Users commentor = usersRepository.findUsersById(comment.getUserId());
        Post post = postRepository.findPostsById(comment.getPostId());
        Comments oldComment = commentsRepository.findCommentsById(id);
        if (oldComment != null){
            if (post != null && commentor != null){
                oldComment.setContent(comment.getContent());
                commentsRepository.save(oldComment);
                return "success";
            }
        }else if (post == null){
            return "this post does not exist";
        }
        return "this user doesnt exist";

    }

    public boolean deleteComment(Integer id){
        Comments comment = commentsRepository.findCommentsById(id);
        if (comment != null){
            commentsRepository.delete(comment);
            return true;
        }
        return false;
    }

    public List<Comments> getCommentsOfPost(Integer postId){
        return commentsRepository.findCommentsByPostId(postId);
    }

    public List<Comments> getCommentsOfUser(Integer userId){
        return commentsRepository.getCommentsByUserId(userId);
    }
}
