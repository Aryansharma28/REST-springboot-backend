package com.ecomm.service;

import com.ecomm.model.Category;
import com.ecomm.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class categoryserviceimpl implements categoryservice{
//    private java.util.List<Category> categories = new ArrayList<>();
    private Long nxtid  = 1L;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> getallcategories() {
        return categoryRepository.findAll();
    }

    @Override
    public void createcategory(Category category) {
        category.setCategoryid(nxtid++);
        categoryRepository.save(category);
    }
    @Override
    public String delete(Long id){
        List<Category> categories = categoryRepository.findAll();
        Category c = categories.stream()
                .filter(ca->ca.getCategoryid().equals(id))
                .findFirst().orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"category not found"));

        categoryRepository.delete(c);
        return "category deleted: " + id;
    }
    @Override
    public Category update(Category c,Long id){

        Optional<Category> categories = categoryRepository.findById(id);

        Category svo = categories.orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"resouce not found"));

        Optional<Category> cat = categories.stream()
                .filter( ca->ca.getCategoryid().equals(id))
                .findFirst();

        if (cat.isPresent()){
            Category curr = cat.get();
            curr.setCategoryname(c.getCategoryname());
            return categoryRepository.save(curr);
        }
        else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"category not found");
        }
    }

}
