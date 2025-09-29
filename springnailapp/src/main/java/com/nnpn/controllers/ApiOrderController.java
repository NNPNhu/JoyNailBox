/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.controllers;

import com.nnpn.pojo.SaleOrder;
import com.nnpn.pojo.User;
import com.nnpn.services.OrderService;
import com.nnpn.services.UserService;
import java.security.Principal;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author User
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class ApiOrderController {

    @Autowired
    OrderService orderService;

    @Autowired
    private UserService userService;

    @PostMapping("/orders/complete/{id}")
    public String completeOrder(@PathVariable("id") int id) {
        SaleOrder order = orderService.getOrderById(id);
        if (order != null) {
            order.setStatus("COMPLETED");
            orderService.addOrUpdateSaleOrder(order);
        }
        return "redirect:/SaleWebApp/orders";
    }

    @PostMapping("/orders/reject/{id}")
    public String rejectOrder(@PathVariable("id") int id) {
        SaleOrder order = orderService.getOrderById(id);
        if (order != null) {
            order.setStatus("REJECTED");
            orderService.addOrUpdateSaleOrder(order);
        }
        return "redirect:/SaleWebApp/orders";
    }

//    @GetMapping("/orders")
//    public ResponseEntity<List<SaleOrder>> getOrders(Principal principal) {
//        String username = principal.getName();
//        User user = userService.getUserByUsername(username);
//
//        List<SaleOrder> orders = orderService.getOrdersByUser(user);
//        return ResponseEntity.ok(orders);
//    }
    @GetMapping("/orders/pending")
    public ResponseEntity<List<SaleOrder>> getPendingOrders(Principal principal) {
        User user = userService.getUserByUsername(principal.getName());
        System.out.println("[DEBUG] Order pending: current user: " + user.getUsername());

        List<SaleOrder> orders = orderService.getOrdersByUserAndStatus(user, "PENDING");
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/orders/completed")
    public ResponseEntity<?> getCompletedOrders(Principal principal) {
        try {
            User user = userService.getUserByUsername(principal.getName());
            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            System.out.println("[DEBUG] Order completed current user: " + username);

            if (user == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Không tìm thấy người dùng");
            }

            List<SaleOrder> orders = orderService.getOrdersByUserAndStatus(user, "COMPLETED");
            return ResponseEntity.ok(orders);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Lỗi server: " + e.getMessage());
        }
    }

    @GetMapping("/orders/rejected")
    public ResponseEntity<List<SaleOrder>> getRejectedOrders(Principal principal) {
        User user = userService.getUserByUsername(principal.getName());

        List<SaleOrder> orders = orderService.getOrdersByUserAndStatus(user, "REJECTED");
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/orders/{id}")
    public ResponseEntity<?> getOrderDetails(@PathVariable("id") int id) {
        SaleOrder order = orderService.getOrderById(id);
        if (order == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Không tìm thấy đơn hàng");
        }

        return ResponseEntity.ok(order);
    }

}
