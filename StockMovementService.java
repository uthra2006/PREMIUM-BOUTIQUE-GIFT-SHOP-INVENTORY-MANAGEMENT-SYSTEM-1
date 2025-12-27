package com.examly.springapp.service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.StockMovement;
import com.examly.springapp.repository.StockMovementRepo;

@Service

public class StockMovementService {
    @Autowired
    private StockMovementRepo sMovementRepo;
    public List<StockMovement>getAll()
    {
        return sMovementRepo.findAll();
    }
}
