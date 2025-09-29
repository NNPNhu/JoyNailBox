/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.controllers;

import com.nnpn.pojo.Comment;
import com.nnpn.pojo.Product;
import com.nnpn.services.ProductService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author admin
 */
@Controller
public class ProductController {

    @Autowired
    private ProductService prodService;

    @GetMapping("/products")
    public String addView(Model model) {
        model.addAttribute("product", new Product());
        return "products";
    }

    @PostMapping("/add")
    public String add(@Valid @ModelAttribute Product p, BindingResult result) {
        if (result.hasErrors()) {
            result.getAllErrors().forEach(e -> System.out.println("❌ " + e.toString()));
            return "productForm";
        }
        // xử lý lưu sản phẩm

        this.prodService.addOrUpdateProduct(p);

        return "redirect:/";
    }

    @GetMapping("/products/{productId}")
    public String updateView(Model model, @PathVariable(value = "productId") int id) {
        model.addAttribute("product", this.prodService.getProductById(id));

        return "products";
    }


    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<?> deleteComment(@PathVariable("commentId") int commentId) {
        boolean deleted = prodService.deleteComment(commentId);
        if (deleted) {
            return ResponseEntity.noContent().build(); // HTTP 204
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Không tìm thấy đánh giá");
        }
    }

    @GetMapping("/products/{productId}/comments")
    public String viewComments(Model model, @PathVariable("productId") int productId) {
        Product product = prodService.getProductById(productId);
        List<Comment> comments = prodService.getComments(productId);

        model.addAttribute("product", product);
        model.addAttribute("comments", comments);
        return "comments";
    }

}
