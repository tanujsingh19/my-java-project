package com.zestyzone.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    @PostMapping
    public Map<String, String> chat(@RequestBody Map<String, String> request) {

        String msg = request.get("message").toLowerCase();

        String reply = getReply(msg);

        Map<String, String> response = new HashMap<>();
        response.put("reply", reply);

        return response;
    }

    private String getReply(String msg) {

        // 👋 Greeting
        if (msg.contains("hi") || msg.contains("hello") || msg.contains("hey")) {
            return "👋 Welcome to ZestyZone! How can I help you?";
        }

        // 🍕 Menu
        if (msg.contains("menu")) {
            return "🍕 Pizza - ₹199\n🍔 Burger - ₹99\n🍝 Pasta - ₹149\n🥤 Cold Drink - ₹49";
        }

        // 🍕 Pizza
        if (msg.contains("pizza")) {
            return "🍕 Pizza: Margherita, Cheese Burst, Farm House";
        }

        // 🍔 Burger
        if (msg.contains("burger")) {
            return "🍔 Burger: Veg, Cheese, Chicken Burger";
        }

        // 💰 Price
        if (msg.contains("price") || msg.contains("cost")) {
            return "💰 Pizza ₹199, Burger ₹99, Pasta ₹149";
        }

        // 🛒 Order
        if (msg.contains("order")) {
            return "🛒 Go to cart page to place your order!";
        }

        if (msg.contains("suggest the best food")) {
            return "🍕 Pizza, 🍔 Burger, 🍛 Biryani";
        }

        // ❓ Default
        return "🤖 Sorry, I didn't understand. Try: menu, pizza, burger, order";
    }
}