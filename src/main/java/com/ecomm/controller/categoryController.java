package com.ecomm.controller;

import com.ecomm.model.Category;
import com.ecomm.service.categoryservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@RestController
@RequestMapping("api")
public class categoryController {
    @Autowired
    private categoryservice cs;

    @GetMapping("/public/categories")
    public ResponseEntity<List<Category>> getallcategories(){
        return new ResponseEntity<>(cs.getallcategories(),HttpStatus.OK);
    }

    @PostMapping("/public/categories")
    public ResponseEntity<String> createcategory(@RequestBody Category c){
        if (c.getCategoryname() == null || c.getCategoryname().isBlank()) {
            return new ResponseEntity<>("category improper",HttpStatus.NOT_FOUND);
        }
        cs.createcategory(c);
        return new ResponseEntity<>("added",HttpStatus.OK);
    }
    @DeleteMapping("/public/categories/{id}")
    public ResponseEntity<String> deletecategory(@PathVariable Long id){
        try {
            String status = cs.delete(id);
            return new ResponseEntity<>(status, HttpStatus.OK);
        }catch(ResponseStatusException e) {
            return new ResponseEntity<>(e.getReason(),e.getStatusCode());
        }
    }

    @PutMapping("/public/categories/{id}")
    public ResponseEntity<Category> update(@RequestBody Category c,@PathVariable Long id){
        try {
            Category ne = cs.update(c,id);
            return new ResponseEntity<>(ne,HttpStatus.OK);
        }catch(ResponseStatusException e) {
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }


    }


}
