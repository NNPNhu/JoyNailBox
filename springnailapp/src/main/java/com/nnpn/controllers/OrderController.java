/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.controllers;

import com.nnpn.pojo.SaleOrder;
import com.nnpn.services.OrderService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

/**
 *
 * @author User
 */
@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/orders")
    public String listOrders(Model model) {
        List<SaleOrder> orders = orderService.getOrders();

        Map<Integer, Long> totalMap = new HashMap<>();
        for (SaleOrder o : orders) {
            long total = o.getOrderDetailSet().stream()
                    .mapToLong(d -> d.getUnitPrice() * d.getQuantity())
                    .sum();
            totalMap.put(o.getId(), total);
        }

        model.addAttribute("orders", orders);
        model.addAttribute("totals", totalMap);
        return "orders";
    }

    @GetMapping("/orders/{id}")
    public String orderDetails(@PathVariable("id") int id, Model model) {
        SaleOrder order = orderService.getOrderById(id);
        model.addAttribute("order", order);
        model.addAttribute("details", order.getOrderDetailSet());
        return "order-details";
    }

    @PostMapping("/orders/complete/{id}")
    public String completeOrder(@PathVariable("id") int id) {
        SaleOrder order = orderService.getOrderById(id);
        if (order != null) {
            order.setStatus("COMPLETED");
            orderService.addOrUpdateSaleOrder(order);
        }
        return "redirect:/";
    }

    @PostMapping("/orders/reject/{id}")
    public String rejectOrder(@PathVariable("id") int id) {
        SaleOrder order = orderService.getOrderById(id);
        if (order != null) {
            order.setStatus("REJECTED");
            orderService.addOrUpdateSaleOrder(order);
        }
        return "redirect:/";
    }
}
