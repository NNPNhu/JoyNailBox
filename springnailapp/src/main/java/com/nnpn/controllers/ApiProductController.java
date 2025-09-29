/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.controllers;

import com.nnpn.pojo.Comment;
import com.nnpn.pojo.Product;
import com.nnpn.pojo.User;
import com.nnpn.repositories.UserRepository;
import com.nnpn.services.ProductService;
import com.nnpn.services.UserService;
import java.security.Principal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author admin
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class ApiProductController {

    @Autowired
    private ProductService prodService;
    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepo;

    @DeleteMapping("/del-products/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void destroy(@PathVariable(value = "productId") int id) {
        this.prodService.deleleProduct(id);
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> list(@RequestParam Map<String, String> params) {
        return new ResponseEntity<>(this.prodService.getProducts(params), HttpStatus.OK);
    }

    @GetMapping("/products/{productId}")
    public ResponseEntity<Product> retrieve(@PathVariable(value = "productId") int id) {
        return new ResponseEntity<>(this.prodService.getProductById(id), HttpStatus.OK);
    }

    @GetMapping("/products/{productId}/comments")
    public ResponseEntity<List<Comment>> getComments(@PathVariable(value = "productId") int id) {
        return new ResponseEntity<>(this.prodService.getComments(id), HttpStatus.OK);
    }

    @PostMapping(value = "/comments/{productId}", consumes = {"application/json", "application/json;charset=UTF-8"})
    public ResponseEntity<Map<String, Object>> addComment(
            @PathVariable("productId") int productId,
            @RequestBody Map<String, String> payload) {

        Map<String, Object> response = new HashMap<>();

        try {
            // Lấy thông tin người dùng từ Authentication
            Product product = prodService.getProductById(productId);

            // Kiểm tra nội dung bình luận
            String content = payload.get("content");
            if (content == null || content.trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "Nội dung bình luận không được để trống.");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }

            // Tạo đối tượng Comment
            Comment comment = new Comment();
            comment.setContent(content.trim());
            comment.setCreatedDate(new Date());
            comment.setProductId(product);

            // Lưu bình luận vào cơ sở dữ liệu
            prodService.addComment(comment);

            // Trả về phản hồi
            response.put("success", true);
            response.put("message", "Bình luận đã được gửi thành công!");
            response.put("comment", comment);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Lỗi khi gửi bình luận: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

}
