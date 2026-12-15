package com.foodie;

import com.foodie.model.FoodItem;
import com.foodie.model.User;
import com.foodie.repository.FoodItemRepository;
import com.foodie.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class FoodOrderingApplication {
    public static void main(String[] args) { SpringApplication.run(FoodOrderingApplication.class, args); }

    @Bean
    CommandLineRunner seed(FoodItemRepository foods, UserRepository users, PasswordEncoder encoder) {
        return args -> {
            if (users.findByEmail("admin@foodie.com").isEmpty()) {
                User admin = new User();
                admin.setName("Foodie Admin");
                admin.setEmail("admin@foodie.com");
                admin.setPassword(encoder.encode("Admin@123"));
                admin.setRole("ADMIN");
                users.save(admin);
            }
            if (foods.count() == 0) {
                add(foods, "Classic Veg Burger", "Crispy veggie patty with lettuce and house sauce.", "Burgers", 149, "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=800");
                add(foods, "Margherita Pizza", "Tomato, mozzarella and fresh basil.", "Pizza", 249, "https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=800");
                add(foods, "Paneer Tikka Bowl", "Smoky paneer, rice and mint yogurt dressing.", "Bowls", 219, "https://images.unsplash.com/photo-1512058564366-18510be2db19?w=800");
                add(foods, "Chocolate Brownie", "Warm chocolate brownie dessert.", "Desserts", 99, "https://images.unsplash.com/photo-1606313564200-e75d5e30476c?w=800");
                add(foods, "Masala Dosa", "Golden dosa served with chutneys and sambar.", "South Indian", 120, "https://images.unsplash.com/photo-1668236543090-82eba5ee5976?w=800");
            }
        };
    }
    private void add(FoodItemRepository repo, String name, String desc, String category, double price, String image) {
        FoodItem f = new FoodItem(); f.setName(name); f.setDescription(desc); f.setCategory(category);
        f.setPrice(java.math.BigDecimal.valueOf(price)); f.setImageUrl(image); f.setAvailable(true); repo.save(f);
    }
}
