package org.example.blog_system.Repository;

import org.example.blog_system.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<Users, Integer>
{
    Users findUsersById(Integer id);

    @Query("select u from Users u where u.id = (select c.userId from Comments c where c.id = :id)")
    Users findUserByCommentId(Integer id);

    @Query("select u from Users u where u.id = (select p.userId from Post p where p.id = :id)")
    Users findUserByPost(Integer id);
}
