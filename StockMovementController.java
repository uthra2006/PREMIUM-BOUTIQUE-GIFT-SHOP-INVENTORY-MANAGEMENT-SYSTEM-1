package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.service.StockMovementService;

@RestController
@RequestMapping("/api")
public class StockMovementController {
    @Autowired
    private StockMovementService sMovementService;
    
}
