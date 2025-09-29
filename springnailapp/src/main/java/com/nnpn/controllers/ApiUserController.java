/*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.controllers;

import com.nnpn.pojo.User;
import com.nnpn.services.UserService;
import com.nnpn.util.JwtUtils;
import java.security.Principal;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author admin
 */
@RestController
@RequestMapping("/api")
@CrossOrigin
public class ApiUserController {

    @Autowired
    private UserService userDetailsService;

    @PostMapping(path = "/users",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<User> create(@RequestParam Map<String, String> params, @RequestParam(value = "avatar") MultipartFile avatar) {
        return new ResponseEntity<>(this.userDetailsService.addUser_web(params, avatar), HttpStatus.CREATED);
    }

//    @PostMapping(path = "/users_staff",
//            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
//            produces = MediaType.APPLICATION_JSON_VALUE)
//    public ResponseEntity<User> create_staff(@RequestParam Map<String, String> params, @RequestParam(value = "avatar") MultipartFile avatar) {
//        return new ResponseEntity<>(this.userDetailsService.addUser(user), HttpStatus.CREATED);
//    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User u) {
        System.out.println("Username: " + u.getUsername());
        System.out.println("Password: " + u.getPassword());
        User user = this.userDetailsService.getUserByUsername(u.getUsername());
        System.out.println("Role: " + user.getUserRole());

        if (this.userDetailsService.authenticate_web(u.getUsername(), u.getPassword())) {
            try {
                String token = JwtUtils.generateToken(u.getUsername(), user.getUserRole());
                return ResponseEntity.ok().body(Collections.singletonMap("token", token));
            } catch (Exception e) {
                e.printStackTrace(); // In log ra console để debug

                return ResponseEntity.status(500).body("Lỗi khi tạo JWT");
            }

        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Sai thông tin đăng nhập");
    }

    @RequestMapping("/secure/profile")
    @ResponseBody
    @CrossOrigin
    public ResponseEntity<User> getProfile(Principal principal) {
        return new ResponseEntity<>(this.userDetailsService.getUserByUsername(principal.getName()), HttpStatus.OK);
    }

//    @PostMapping("/users")
//    public ResponseEntity<?> registerUser(
//            @RequestParam("firstName") String firstName,
//            @RequestParam("lastName") String lastName,
//            @RequestParam("email") String email,
//            @RequestParam(value = "phone", required = false) String phone,
//            @RequestParam("username") String username,
//            @RequestParam("password") String password,
//            @RequestParam("avatar") MultipartFile avatar) {
//        System.out.println("Received registration request: " + firstName + " " + lastName); // Debug
//        Map<String, Object> response = userDetailsService.registerUser(
//                firstName, lastName, email, phone, username, password,
//                avatar);
//        if ((boolean) response.get("success")) {
//            return ResponseEntity.ok(response);
//        } else {
//            return ResponseEntity.badRequest().body(response);
//        }
//    }
//
//    @PostMapping("/logins")
//    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginRequest) {
//        System.out.println("[DEBUG] Login request received: " + loginRequest);
//        String username = loginRequest.get("username");
//        String password = loginRequest.get("password");
//
//        // Kiểm tra đầu vào
//        Map<String, Object> response = new HashMap<>();
//        if (username == null || username.trim().isEmpty()) {
//            response.put("success", false);
//            response.put("message", "Tên đăng nhập là bắt buộc.");
//            System.out.println("[DEBUG] Missing or empty username");
//            return ResponseEntity.badRequest().body(response);
//        }
//        if (password == null || password.trim().isEmpty()) {
//            response.put("success", false);
//            response.put("message", "Mật khẩu là bắt buộc.");
//            System.out.println("[DEBUG] Missing or empty password");
//            return ResponseEntity.badRequest().body(response);
//        }
//
//        // Gọi userService để xác thực
//        Map<String, Object> authResult = userDetailsService.authenticateUser(username, password);
//        boolean success = (boolean) authResult.getOrDefault("success", false);
//
//        if (success) {
//            // Sử dụng token từ authResult
//            String token = (String) authResult.getOrDefault("token", "");
//            response.put("success", true);
//            response.put("message", "Đăng nhập thành công!");
//            response.put("token", token);
//
//            // Lấy thông tin user từ authResult
//            Object user = authResult.get("user");
//            if (user != null) {
//                response.put("user", user);
//            } else {
//                response.put("user", new HashMap<>()); // Trả về user rỗng nếu không có
//            }
//            System.out.println("[DEBUG] Login successful for user: " + username);
//            return ResponseEntity.ok(response);
//        } else {
//            // Đăng nhập thất bại, lấy thông báo lỗi từ authResult
//            String errorMessage = (String) authResult.getOrDefault("message", "Đăng nhập thất bại.");
//            response.put("success", false);
//            response.put("message", errorMessage);
//            System.out.println("[DEBUG] Login failed: " + errorMessage);
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
//        }
//    }
//    @RequestMapping("/secure/profile")
//    public ResponseEntity<?> getCurrentUser(@RequestHeader("Authorization") String authHeader) {
//        Map<String, Object> response = new HashMap<>();
//        try {
//            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//                response.put("success", false);
//                response.put("message", "Missing or invalid Authorization header.");
//                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
//            }
//            String token = authHeader.replace("Bearer ", "");
//            String username = JwtUtils.validateTokenAndGetUsername(token);
//            if (username == null) {
//                response.put("success", false);
//                response.put("message", "Token không hợp lệ hoặc đã hết hạn.");
//                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
//            }
//            User user = userDetailsService.getUserByUsername(username);
//            if (user != null) {
//                response.put("success", true);
//                response.put("user", user);
//            } else {
//                response.put("success", false);
//                response.put("message", "Người dùng không tồn tại.");
//            }
//        } catch (Exception e) {
//            response.put("success", false);
//            response.put("message", "Token không hợp lệ: " + e.getMessage());
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
//        }
//        return ResponseEntity.ok(response);
//    }
}
