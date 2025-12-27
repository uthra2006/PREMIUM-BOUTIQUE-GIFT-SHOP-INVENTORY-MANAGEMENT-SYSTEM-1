package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class StockMovement 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long movementId;
    private int quantity;
    private String movementType;
    @ManyToOne
    @JoinColumn(name="productId")
    private Product productId;
    @ManyToOne
    @JoinColumn(name="warehouseId")
    private Warehouse warehouseId;
    public StockMovement()
    {

    }
    public StockMovement(int quantity,String movementType,Product productId,Warehouse warehouseId)
    {
        this.quantity=quantity;
        this.movementType=movementType;
        this.productId=productId;
        this.warehouseId=warehouseId;
    }
    
    public long getMovementId()
    {
        return movementId;
    }
    public void setMovementId(long movementId)
    {
        this.movementId=movementId;
    }
    public int getQuantity()
    {
        return quantity;
    }
    public void setQuantity(int quantity)
    {
        this.quantity=quantity;
    }
    public String getMovementType()
    {
        return movementType;
    }
    public void setMovementType(String movementType)
    {
        this.movementType=movementType;
    }
    public Product getProductId()
   {
        return productId;
   }
   public void setProductId(Product productId)
   {
        this.productId=productId;
   }
   public Warehouse getWarehouseId()
    {
        return warehouseId;
    }
    public void setWarehouseId(Warehouse warehouseId)
    {
        this.warehouseId=warehouseId;
    }


}
