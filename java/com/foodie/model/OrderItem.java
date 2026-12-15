package com.foodie.model;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.math.BigDecimal;

@Entity @Table(name="order_items")
public class OrderItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @JsonIgnore @ManyToOne(optional=false) private CustomerOrder order;
 @ManyToOne(optional=false) private FoodItem food;
 @Column(nullable=false) private int quantity;
 @Column(nullable=false, precision=10, scale=2) private BigDecimal unitPrice;
 public Long getId(){return id;} public CustomerOrder getOrder(){return order;} public void setOrder(CustomerOrder v){order=v;}
 public FoodItem getFood(){return food;} public void setFood(FoodItem v){food=v;}
 public int getQuantity(){return quantity;} public void setQuantity(int v){quantity=v;}
 public BigDecimal getUnitPrice(){return unitPrice;} public void setUnitPrice(BigDecimal v){unitPrice=v;}
}
