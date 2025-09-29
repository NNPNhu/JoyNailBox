/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.nnpn.repositories;

import com.nnpn.pojo.Comment;
import com.nnpn.pojo.Product;
import java.util.List;
import java.util.Map;

/**
 *
 * @author admin
 */
public interface ProductRepository {

    List<Product> getProducts(Map<String, String> params);

    Product getProductById(int id);

    Product addOrUpdateProduct(Product p);

    void deleleProduct(int id);

    List<Comment> getComments(int productId);

    void addComment(Comment c);

    boolean deleteComment(int commentId);

}
