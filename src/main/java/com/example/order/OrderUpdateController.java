package com.example.order;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/orders")
public class OrderUpdateController {

    @PostMapping("/update")
    public ResponseEntity<String> handleOrderUpdate(@RequestBody OrderUpdateRequest request) {
        log.info("Received update for Order ID: {}", request.getOrderId());
        return ResponseEntity.ok("Order update for " + request.getOrderId() + " processed.");
    }
}
