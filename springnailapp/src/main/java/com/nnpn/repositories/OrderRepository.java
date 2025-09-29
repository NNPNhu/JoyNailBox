/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.nnpn.repositories;

import com.nnpn.pojo.SaleOrder;
import com.nnpn.pojo.User;
import java.util.List;

/**
 *
 * @author User
 */
public interface OrderRepository {
    List<SaleOrder> getOrders();
    SaleOrder getOrderById(int id);
    SaleOrder addOrUpdateSaleOrder(SaleOrder p);
    List<SaleOrder> getOrderByUser(User user);
    List<SaleOrder> getOrderByUserAndStatus(User user, String status);
}
