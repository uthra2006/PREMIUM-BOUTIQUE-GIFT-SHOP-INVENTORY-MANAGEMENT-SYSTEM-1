package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductController 
{
    @Autowired
    private ProductService productService;
    @PostMapping("/products")
    public ResponseEntity<Product>create(@RequestBody Product pobj)
    {
        try
        {
            Product ob= productService.create(pobj);
            return new ResponseEntity<>(ob,HttpStatus.CREATED);
        }
        catch(Exception e)
        {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
    @GetMapping("/products")
    public ResponseEntity<List<Product>>getAll()
    {
        List<Product>list=productService.read();
        if(list.isEmpty())
        {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else
        {
            return new ResponseEntity<>(list,HttpStatus.OK);
        }
    }
    @GetMapping("/products/{productId}")
    public ResponseEntity<Product> getData(@PathVariable Long productId)
    {
        Product o=productService.getByProductId(productId);
        if(o==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(o,HttpStatus.OK);
            
        }
    }
    @PutMapping("/products/{productId}")
    public ResponseEntity<Product> upadte(@PathVariable Long productId,@RequestBody Product pobj)
    {
        Product obj=productService.updateByProductId(productId, pobj);
        if(obj==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(obj,HttpStatus.OK);
            
        }
    }
    @GetMapping("/products/category/{categoryName}")
    public ResponseEntity<List<Product>>getProductByCategory(@PathVariable String categoryName)
    {
        List<Product>list=productService.getProductByCategory(categoryName);
        if(list.isEmpty())
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(list,HttpStatus.OK);
            
        }
    }
    @GetMapping("/products/name/{productName}")
    public ResponseEntity<?> getByProductName(@PathVariable String productName)
    {
        List<Product> o=productService.getByProductName(productName);
        if(o.isEmpty())
        {
            return new ResponseEntity<>("No products found with name: "+productName,HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(o,HttpStatus.OK);
            
        }
    }

}
