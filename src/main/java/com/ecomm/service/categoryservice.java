package com.ecomm.service;


import com.ecomm.model.Category;
import java.util.List;   // ✅ use this instead of java.awt.*


public interface categoryservice {
    List<Category> getallcategories();
    void createcategory(Category category);

    String delete(Long id);
    Category update(Category category,Long id);
}
