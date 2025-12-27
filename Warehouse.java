package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Warehouse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long warehouseId;
    private String name;
    private String location;
    Warehouse()
    {

    }
    Warehouse(String name,String location)
    {
        this.name=name;
        this.location=location;
    }
    public long getWarehouseId()
    {
        return warehouseId;
    }
    public void setWarehouseId(long warehouseId)
    {
        this.warehouseId=warehouseId;
    }
    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public String getLocation()
    {
        return location;
    }
    public void setLocation(String location)
    {
        this.location=location;
    }

}
