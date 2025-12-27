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

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.service.WarehouseService;

@RestController
@RequestMapping("/api")
public class WarehouseController 
{
    @Autowired
    private WarehouseService warehouseService;
    @PostMapping("/warehouses")
    public ResponseEntity<Warehouse>create(@RequestBody Warehouse warehouse)
    {
         try{
            Warehouse obj=warehouseService.create(warehouse);
            return new ResponseEntity<>(obj,HttpStatus.CREATED);
         }
         catch(Exception e)
         {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
         }
    }
    @GetMapping("/warehouses")
    public ResponseEntity<List<Warehouse>>getAll()
    {
        List<Warehouse> obj=warehouseService.read();
        if(obj==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(obj,HttpStatus.OK);
        }
    }
    
    @GetMapping("/warehouses/{warehouseId}")
    public ResponseEntity<Warehouse>getdata(@PathVariable Long warehouseId)
    {
        Warehouse obj=warehouseService.getByWarehouseId(warehouseId);
        if(obj==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(obj,HttpStatus.OK);
        }
    }
    @PutMapping("/warehouses/{warehouseId}")
    public ResponseEntity<Warehouse>update(@PathVariable Long warehouseId,@RequestBody Warehouse warehouse)
    {
        Warehouse obj=warehouseService.updateByWarehouseId(warehouseId,warehouse);
        if(obj==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            return new ResponseEntity<>(obj,HttpStatus.OK);
        }
    }
     @GetMapping("/warehouses/location/{location}")
    public ResponseEntity<?>getLocation(@PathVariable String location)
    {
        List<Warehouse> obj=warehouseService.getByLocation(location);
        if(obj.isEmpty())
        {
            return new ResponseEntity<>("No warehouses found at location: "+location,HttpStatus.NO_CONTENT);
        }
        else
        {
            return new ResponseEntity<>(obj,HttpStatus.OK);
        }
    }
    @GetMapping("/warehouses/location/{location}/name/{name}")
    public ResponseEntity<List<Warehouse>>getLocationNameWarehouse(@PathVariable String location,@PathVariable String name)
    {
        List<Warehouse> obj=warehouseService.getByLocationName(location,name);
        if(obj.isEmpty())
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        
        else
        {
            return new ResponseEntity<>(obj,HttpStatus.OK);
        }
    }
    
   
    

}
