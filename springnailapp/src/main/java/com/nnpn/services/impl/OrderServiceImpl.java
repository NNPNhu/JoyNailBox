/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.services.impl;

import com.nnpn.pojo.SaleOrder;
import com.nnpn.pojo.User;
import com.nnpn.repositories.OrderRepository;
import com.nnpn.services.OrderService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author User
 */
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepo;

    @Override
    public List<SaleOrder> getOrders() {
        return orderRepo.getOrders();
    }

    @Override
    public SaleOrder getOrderById(int id) {
        return orderRepo.getOrderById(id);
    }

    @Override
    public SaleOrder addOrUpdateSaleOrder(SaleOrder p) {
        return this.orderRepo.addOrUpdateSaleOrder(p);
    }

    @Override
    public List<SaleOrder> getOrdersByUser(User user) {
        return orderRepo.getOrderByUser(user);
    }

    @Override
    public List<SaleOrder> getOrdersByUserAndStatus(User user, String status) {
        if (user == null || status == null) {
            return List.of(); // hoặc throw exception rõ ràng
        }
        return orderRepo.getOrderByUserAndStatus(user, status);
    }

}
