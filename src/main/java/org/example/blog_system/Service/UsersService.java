package org.example.blog_system.Service;

import lombok.RequiredArgsConstructor;
import org.example.blog_system.Model.Post;
import org.example.blog_system.Model.Users;
import org.example.blog_system.Repository.CommentsRepository;
import org.example.blog_system.Repository.PostRepository;
import org.example.blog_system.Repository.UsersRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UsersService
{
    private final UsersRepository usersRepository;


    public List<Users> getAllUsers(){
        return usersRepository.findAll();
    }

    public void registerUser(Users user){
        user.setRegisteredAt(LocalDateTime.now());
        usersRepository.save(user);
    }

    public boolean updateUser(Integer id, Users user){
        Users u = usersRepository.findUsersById(id);
        if(u != null){
            u.setEmail(user.getEmail());
            u.setPassword(user.getPassword());
            u.setUsername(user.getUsername());
            usersRepository.save(u);
            return true;
        }
        return false;
    }

    public boolean deleteUser(Integer id){
        Users u = usersRepository.findUsersById(id);
        if(u != null){
            usersRepository.delete(u);
            return true;
        }
        return false;
    }

    public Users getUserByPost(Integer id){
        return usersRepository.findUserByPost(id);
    }

    public Users getUserByComment(Integer id){
        return usersRepository.findUserByCommentId(id);
    }


}
