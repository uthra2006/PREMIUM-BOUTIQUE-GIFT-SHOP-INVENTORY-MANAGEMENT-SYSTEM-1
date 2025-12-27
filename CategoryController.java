package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;

@RestController
@RequestMapping("/api")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    @PostMapping("/categories")
    public ResponseEntity<Category>create(@RequestBody Category mobj)
    {
        try
        {
            Category obj=categoryService.create(mobj);
            return new ResponseEntity<>(obj,HttpStatus.CREATED);
        }
        catch(Exception e)
        {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/categories")
    public ResponseEntity<List<Category>>getAll()
    {
        List<Category>list=categoryService.read();
        if(list.isEmpty())
        {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else
        {
           return new ResponseEntity<>(list,HttpStatus.OK);
        }
    }
    @GetMapping("/categories/{categoryId}")
    public ResponseEntity<Optional<Category>>getData(@PathVariable Long categoryId)
    {
        Optional<Category>obj=categoryService.getByCategoryId(categoryId);
        if(obj.isPresent())
        {
            return new ResponseEntity<>(obj,HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @PutMapping("/categories/{categoryId}")
    public ResponseEntity<Category>updateCategory(@PathVariable long categoryId,@RequestBody Category category)
    {
        Category updatedCategory=categoryService.updateCategory(categoryId,category);
        if(updatedCategory==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(updatedCategory,HttpStatus.OK);
        }
    }
    
    @DeleteMapping
    public ResponseEntity<Void>deleteCategory()
    {
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/categories/page/{offset}/{pagesize}")
    public ResponseEntity<Page<Category>>getPageOf(@PathVariable int offset,@PathVariable int pagesize)
    {
        Page pg=categoryService.getPage(offset,pagesize);
        return new ResponseEntity<>(pg,HttpStatus.OK);
        
    }


}

