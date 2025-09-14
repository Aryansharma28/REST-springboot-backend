package com.ecomm.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "cate")
public class Category {
    @Id
    private Long categoryid;
    private String categoryname; // <-- make this String

    // Jackson needs a no-args constructor
    public Category() {}

    public Category(Long categoryid, String categoryname) {
        this.categoryid = categoryid;
        this.categoryname = categoryname;
    }

    public Long getCategoryid() { return categoryid; }
    public void setCategoryid(Long categoryid) { this.categoryid = categoryid; }

    public String getCategoryname() { return categoryname; }
    public void setCategoryname(String categoryname) { this.categoryname = categoryname; }
}
