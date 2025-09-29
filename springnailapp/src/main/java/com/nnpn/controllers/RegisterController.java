/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.controllers;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nnpn.services.UserService;
import com.nnpn.pojo.User;
import com.nnpn.repositories.UserRepository;
import com.nnpn.util.CloudinaryUtil;

@Controller
public class RegisterController {

    @Autowired
    private UserService userService;

    @Autowired
    private CloudinaryUtil cloudinaryUtil;

    @Autowired
    private UserRepository userRepository;

    public UserRepository getUserRepository() {
        return userRepository;
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        // Hiển thị form đăng ký
        model.addAttribute("user", new User());
        return "register"; // Trả về file register.html trong templates
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("email") String email,
            @RequestParam(value = "phone", required = false) String phone,
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            @RequestParam("role") String role,
            @RequestParam("avatar") MultipartFile avatar,
            RedirectAttributes redirectAttributes) {

        try {
//            // Kiểm tra tính duy nhất của username và email
//            if (userService.getUserRepository().existsByUsername(username)
//                    || userService.getUserRepository().existsByEmail(email)) {
//                redirectAttributes.addFlashAttribute("error", "Tên đăng nhập hoặc email đã tồn tại.");
//                return "redirect:/register";
//            }
            // Kiểm tra dữ liệu bắt buộc cho người dùng
            if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || username.isEmpty()
                    || password.isEmpty() || avatar.isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Tất cả thông tin người dùng và ảnh đại diện đều bắt buộc.");
                return "redirect:/register";
            }

            // Upload avatar lên Cloudinary
            String avatarUrl = cloudinaryUtil.uploadToCloudinary(avatar);
            if (avatarUrl == null) {
                redirectAttributes.addFlashAttribute("error", "Lỗi khi upload ảnh đại diện.");
                return "redirect:/register";
            }

            // Lưu thông tin người dùng
            User user = new User();
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setEmail(email);
            user.setPhone(phone);
            user.setUsername(username);
            user.setPassword(password);
            user.setUserRole(role);
            user.setAvatar(avatarUrl);
//            if (role.equals("EMPLOYER")) {
//                user.setActive(false); // Chờ phê duyệt
//            }
            userService.addUser(user);

            // Lấy user từ database để đảm bảo có ID
            User savedUser = userService.getUserByUsername(username);
            if (savedUser == null || savedUser.getId() == null) {
                redirectAttributes.addFlashAttribute("error", "Lỗi khi lưu thông tin người dùng.");
                return "redirect:/register";
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Đăng ký thất bại: " + e.getMessage());
            return "redirect:/register";
        }
        return "redirect:/login";

    }
}
