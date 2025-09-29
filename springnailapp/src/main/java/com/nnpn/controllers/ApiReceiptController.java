/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.controllers;

import com.nnpn.pojo.Cart;
import com.nnpn.services.ReceiptService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author admin
 */
@RestController
@RequestMapping("/api")
@CrossOrigin
public class ApiReceiptController {

    @Autowired
    private ReceiptService receiptService;

    @PostMapping("/secure/cart")
    @ResponseStatus(HttpStatus.OK)
    public void addReceipt(@RequestBody List<Cart> carts) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        System.out.println("[DEBUG] current user: " + username);

        System.out.println("[DEBUG] carts size: " + carts.size());

        this.receiptService.addReceipt(carts);
    }
}
