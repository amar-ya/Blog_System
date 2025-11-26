package org.example.blog_system.Service;

import lombok.RequiredArgsConstructor;
import org.example.blog_system.Model.Category;
import org.example.blog_system.Repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategories(){
        return categoryRepository.findAll();
    }

    public void addCategory(Category category){
        categoryRepository.save(category);
    }

    public boolean updateCategory(Integer id,Category category){
        Category c = categoryRepository.findCategoriesById(id);
        if(c != null){
            c.setName(category.getName());
            categoryRepository.save(c);
            return true;
        }
        return false;
    }

    public boolean deleteCategory(Integer id){
        Category c = categoryRepository.findCategoriesById(id);
        if(c != null){
            categoryRepository.delete(c);
            return true;
        }
        return false;
    }
}
