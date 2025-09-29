/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.nnpn.repositories;

import com.nnpn.pojo.Cart;
import java.util.List;

/**
 *
 * @author admin
 */
public interface ReceiptRepository {
    void addReceipt(List<Cart> carts);
}
