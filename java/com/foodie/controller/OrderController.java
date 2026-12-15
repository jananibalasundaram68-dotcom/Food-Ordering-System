package com.foodie.controller;
import com.foodie.model.*;
import com.foodie.repository.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.*;

@RestController @RequestMapping("/api")
public class OrderController {
 private final OrderRepository orders; private final UserRepository users; private final FoodItemRepository foods;
 public OrderController(OrderRepository o,UserRepository u,FoodItemRepository f){orders=o;users=u;foods=f;}
 public record ItemRequest(Long foodId,int quantity){}
 public record CreateOrderRequest(String deliveryAddress,List<ItemRequest> items){}
 public record StatusRequest(String status){}
 @PostMapping("/orders") public ResponseEntity<?> create(@RequestBody CreateOrderRequest req,java.security.Principal principal){
  if(req.deliveryAddress()==null||req.deliveryAddress().isBlank()||req.items()==null||req.items().isEmpty())return ResponseEntity.badRequest().body(Map.of("message","Delivery address and at least one item are required"));
  User customer=users.findByEmail(principal.getName()).orElseThrow();
  CustomerOrder order=new CustomerOrder();order.setCustomer(customer);order.setDeliveryAddress(req.deliveryAddress());order.setPaymentMethod("CASH_ON_DELIVERY");
  BigDecimal total=BigDecimal.ZERO;
  for(ItemRequest item:req.items()){
   if(item.quantity()<1||item.quantity()>50) return ResponseEntity.badRequest().body(Map.of("message","Invalid quantity"));
   FoodItem food=foods.findById(item.foodId()).orElse(null);
   if(food==null||!food.isAvailable())return ResponseEntity.badRequest().body(Map.of("message","A selected food item is unavailable"));
   OrderItem oi=new OrderItem();oi.setOrder(order);oi.setFood(food);oi.setQuantity(item.quantity());oi.setUnitPrice(food.getPrice());
   order.getItems().add(oi);total=total.add(food.getPrice().multiply(BigDecimal.valueOf(item.quantity())));
  }
  order.setTotal(total);return ResponseEntity.status(HttpStatus.CREATED).body(orders.save(order));
 }
 @GetMapping("/orders/my") public List<CustomerOrder> mine(java.security.Principal p){User u=users.findByEmail(p.getName()).orElseThrow();return orders.findByCustomerIdOrderByCreatedAtDesc(u.getId());}
 @GetMapping("/admin/orders") public List<CustomerOrder> all(){return orders.findAllByOrderByCreatedAtDesc();}
 @PatchMapping("/admin/orders/{id}/status") public ResponseEntity<?> status(@PathVariable Long id,@RequestBody StatusRequest req){
  Set<String> allowed=Set.of("PLACED","CONFIRMED","PREPARING","OUT_FOR_DELIVERY","DELIVERED","CANCELLED");
  if(req.status()==null||!allowed.contains(req.status()))return ResponseEntity.badRequest().body(Map.of("message","Invalid status"));
  return orders.findById(id).map(o->{o.setStatus(req.status());return ResponseEntity.ok(orders.save(o));}).orElse(ResponseEntity.notFound().build());
 }
}
