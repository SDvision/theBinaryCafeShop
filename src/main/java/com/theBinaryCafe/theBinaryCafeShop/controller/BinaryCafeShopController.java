package com.theBinaryCafe.theBinaryCafeShop.controller;

import com.theBinaryCafe.theBinaryCafeShop.dto.OrderResponse;
import com.theBinaryCafe.theBinaryCafeShop.entity.Order;
import com.theBinaryCafe.theBinaryCafeShop.entity.User;
import com.theBinaryCafe.theBinaryCafeShop.repository.OrderRepository;
import com.theBinaryCafe.theBinaryCafeShop.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/binarycafe")
class BinaryCafeShopController {

    @Autowired
    private UserRepository users;

    @Autowired
    private OrderRepository orders;

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to The Binary Cafe Shop!";
    }

    @PostMapping("/test/dev-endpoint")
    public String testDevEndpoint() {
        if (users.existsByEmail("demo@cafe.dev")) return "Demo user already exists";
        User demoDevUser = new User("Demo User", "demo@cafe.dev", "{bcrypt}dummy-hash");
        users.save(demoDevUser);
        orders.save(new Order(demoDevUser.getId(), "ESPRESSO", "focus-deep", "PLXXXX"));
        return "OK";
    }

    @GetMapping("/test/get-orders")
    public String findTestDevOrders() {
        User user = users.findByEmail("demo@cafe.dev").orElseThrow();
        return orders.findByUserIdOrderByCreatedAtDesc(user.getId())
                .stream()
                .map(order -> new OrderResponse(
                    order.getId(),
                    order.getCoffeeType(),
                    order.getMusicMood(),
                    order.getPlaylistId(),
                    order.getStatus(),
                    order.getCreatedAt()
                ))
                .toList()
                .toString();
    }
}