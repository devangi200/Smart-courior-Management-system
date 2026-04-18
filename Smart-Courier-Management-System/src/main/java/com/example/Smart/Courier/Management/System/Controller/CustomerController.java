package com.example.Smart.Courier.Management.System.Controller;

import com.example.Smart.Courier.Management.System.DTO.OrderRequestDTO;
import com.example.Smart.Courier.Management.System.DTO.TrackPackageDTO;
import com.example.Smart.Courier.Management.System.Model.Orders;
import com.example.Smart.Courier.Management.System.Service.CustomerService.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("customer")
@PreAuthorize("hasRole('CUSTOMER')")
public class CustomerController {
    @Autowired
    OrderService orderService;
    @PostMapping("/place-order")
    public ResponseEntity<String> placeOrder(@RequestBody OrderRequestDTO orderRequestDTO) {
        try {
            Orders order = orderService.placeOrder(orderRequestDTO);
            return ResponseEntity.ok("Order placed successfully with Order Number: " + order.getOrderNumber());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
    @GetMapping("/track/{trackingNumber}")
    public ResponseEntity<TrackPackageDTO> trackPackage(@PathVariable String trackingNumber) {
        TrackPackageDTO pkg =orderService.trackOrder(trackingNumber);
        return ResponseEntity.ok(pkg);
    }
}
