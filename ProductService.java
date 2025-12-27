package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductService {
    @Autowired
    private ProductRepo productRepo;
    public Product create(Product pobj)
    {
        return productRepo.save(pobj);
    }
    public List<Product> read()
    {
        return productRepo.findAll();
    }
    public Product getByProductId(Long productId)
    {
        Optional<Product>ob=productRepo.findByProductId(productId);
        if(ob.isPresent())
        {
            return ob.get();
        }
        else
        {
            return null;
        }
    }
    public Product updateByProductId(Long productId,Product product)
    {
        Optional<Product>ob=productRepo.findByProductId(productId);
        if(ob.isPresent())
        {
            product.setProductId(productId);
            return productRepo.save(product);
        }
        else
        {
            return null;
        }
    }
    public List<Product>getProductByCategory(String categoryName)
    {
        return productRepo.findProductByCategory(categoryName);
    }
    public List<Product> getByProductName(String productName)
    {
          return productRepo.findByProductName(productName);
    }
    

}
