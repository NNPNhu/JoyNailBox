/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.nnpn.services;

import com.nnpn.pojo.SaleOrder;
import com.nnpn.pojo.User;
import java.util.List;

/**
 *
 * @author User
 */
public interface OrderService {

    List<SaleOrder> getOrders();

    SaleOrder getOrderById(int id);

    SaleOrder addOrUpdateSaleOrder(SaleOrder p);

    List<SaleOrder> getOrdersByUser(User user);

    List<SaleOrder> getOrdersByUserAndStatus(User user, String status);
}
