package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryService 
{
    @Autowired
    private CategoryRepo categoryRepo;
    public Category create(Category mobj)
    {
        return categoryRepo.save(mobj);
    }
    public List<Category> read()
    {
       return categoryRepo.findAll();
    }
    public Optional<Category> getByCategoryId(Long categoryId)
    {
        Optional<Category>ob=categoryRepo.findByCategoryId(categoryId);
        return ob;
    }
    public Category updateCategory(long categoryId,Category category)
    {
          Optional<Category>catobj=categoryRepo.findById(categoryId);
          if(catobj.isPresent())
          {
            Category existingCategory=catobj.get();
            existingCategory.setCategoryName(category.getCategoryName());
            return categoryRepo.save(existingCategory);
            
          }
          else
          {
              return null;
          }
    }
    public Page<Category> getPage(int offset,int pagesize)
    {
        Pageable page=PageRequest.of(offset, pagesize);
        return categoryRepo.findAll(page);
    }

}
