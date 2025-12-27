package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;

@Service
public class WarehouseService {
     @Autowired
     private WarehouseRepo warehouseRepo;
     public Warehouse create(Warehouse wobj)
     {
        return warehouseRepo.save(wobj);
     }
     public List<Warehouse> read()
     {
        return warehouseRepo.findAll();
     }
     public Warehouse getByWarehouseId(Long warehouseId)
     {
        Optional<Warehouse>ob=warehouseRepo.findById(warehouseId);
        if(ob.isPresent())
        {
             return ob.get();
        }
        else
        {
            return null;
        }
     }
     public Warehouse updateByWarehouseId(Long warehouseId,Warehouse warehouse)
     {
         Optional<Warehouse>ob=warehouseRepo.findById(warehouseId);
         if(ob.isPresent())
         {
             warehouse.setWarehouseId(warehouseId);
             return warehouseRepo.save(warehouse);
         }
         else
         {
            return null;
         }
     }
     public List<Warehouse> getByLocation(String location)
     {
         List<Warehouse>ob=warehouseRepo.findByLocation(location);
         return  ob;
     }
     public List<Warehouse> getByLocationName(String location,String name)
     {
        List<Warehouse>  ob=warehouseRepo.findByLocationName(location, name);
        return ob;
     }
}
