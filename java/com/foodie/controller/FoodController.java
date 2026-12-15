package com.foodie.controller;
import com.foodie.model.FoodItem;
import com.foodie.repository.FoodItemRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api")
public class FoodController {
 private final FoodItemRepository foods;
 public FoodController(FoodItemRepository f){foods=f;}
 @GetMapping("/foods") public List<FoodItem> all(){return foods.findByAvailableTrue();}
 @GetMapping("/foods/{id}") public ResponseEntity<FoodItem> one(@PathVariable Long id){return foods.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @PostMapping("/admin/foods") public FoodItem create(@RequestBody FoodItem f){return foods.save(f);}
 @PutMapping("/admin/foods/{id}") public ResponseEntity<FoodItem> update(@PathVariable Long id,@RequestBody FoodItem data){
  return foods.findById(id).map(f->{f.setName(data.getName());f.setDescription(data.getDescription());f.setCategory(data.getCategory());f.setPrice(data.getPrice());f.setImageUrl(data.getImageUrl());f.setAvailable(data.isAvailable());return ResponseEntity.ok(foods.save(f));}).orElse(ResponseEntity.notFound().build());
 }
 @DeleteMapping("/admin/foods/{id}") public ResponseEntity<?> delete(@PathVariable Long id){if(!foods.existsById(id))return ResponseEntity.notFound().build();foods.deleteById(id);return ResponseEntity.noContent().build();}
}
