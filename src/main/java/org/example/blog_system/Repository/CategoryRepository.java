package org.example.blog_system.Repository;

import org.example.blog_system.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer>
{
    Category findCategoriesById(Integer id);
}
