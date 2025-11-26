package org.example.blog_system.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.blog_system.Api.ApiResponse;
import org.example.blog_system.Model.Category;
import org.example.blog_system.Service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController
{
    private final CategoryService categoryService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllCategories(){
        List<Category> categories = categoryService.getAllCategories();
        if (categories.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No categories found"));
        }else {
            return ResponseEntity.status(200).body(categories);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }else {
            categoryService.addCategory(category);
            return ResponseEntity.status(201).body(new ApiResponse("Category added successfully"));
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Integer id,@RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }else {
            boolean result = categoryService.updateCategory(id, category);
            if(result){
                return ResponseEntity.status(201).body(new ApiResponse("Category updated successfully"));
            }else {
                return ResponseEntity.status(400).body(new ApiResponse("Category not found"));
            }
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Integer id){
        boolean result = categoryService.deleteCategory(id);
        if(result){
            return ResponseEntity.status(200).body(new ApiResponse("Category deleted successfully"));
        }else {
            return ResponseEntity.status(400).body(new ApiResponse("Category not found"));
        }
    }
}
