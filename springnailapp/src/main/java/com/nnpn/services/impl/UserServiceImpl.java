/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.services.impl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.nnpn.pojo.User;
import com.nnpn.repositories.UserRepository;
import com.nnpn.services.UserService;
import com.nnpn.util.CloudinaryUtil;
import com.nnpn.util.JwtUtils;
import jakarta.transaction.Transactional;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private CloudinaryUtil cloudinaryUtil;

    @Autowired
    private Cloudinary cloudinary;

    @Autowired
    private JwtUtils jwtUtil;

    @Override
    public User getUserByUsername(String username) {
        return this.userRepository.getUserByUsername(username);
    }

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("Đang cố gắng tải người dùng: " + username);
        User u = userRepository.getUserByUsername(username);
        if (u == null) {
            throw new UsernameNotFoundException("Tên đăng nhập không tồn tại: " + username);
        }
        if (!u.getActive()) {
            throw new UsernameNotFoundException("Tài khoản chưa được kích hoạt: " + username);
        }

        List<GrantedAuthority> authorities = new ArrayList<>();
        authorities.add(new SimpleGrantedAuthority(u.getUserRole()));
        System.out.println("Authorities: " + authorities);
        // Trả về UserDetails
        return new org.springframework.security.core.userdetails.User(
                u.getUsername(),
                u.getPassword(),
                authorities
        );
    }

    @Override
    @Transactional
    public User addUser(User user) {
        return this.userRepository.addUser(user);
    }

    @Override
    @Transactional
    public void save(User user) {
        this.userRepository.save(user); // Lưu người dùng vào bảng user
    }

    // Getter để truy cập UserRepository từ Controller
    @Override
    public UserRepository getUserRepository() {
        return userRepository;
    }

    @Override
    @Transactional
    public User getUserById(int id) {
        return userRepository.getUserById(id);
    }

    @Override
    public Map<String, Object> authenticateUser(String username, String password) {
        Map<String, Object> response = new HashMap<>();
        // Tìm user theo username
        User user = userRepository.getUserByUsername(username);
        if (user == null) {
            response.put("success", false);
            response.put("message", "Tên đăng nhập không tồn tại.");
            return response;
        }
        // Kiểm tra mật khẩu
        if (!passwordEncoder.matches(password, user.getPassword())) {
            response.put("success", false);
            response.put("message", "Mật khẩu không đúng.");
            return response;
        }
        // Tạo token
        try {
            String token = jwtUtil.generateToken(user.getUsername(), user.getUserRole());
            response.put("success", true);
            response.put("message", "Đăng nhập thành công!");
            response.put("token", token);
            response.put("user", user); // Đảm bảo user được thêm vào response

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Lỗi khi tạo token: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Map<String, Object> registerUser(
            String firstName,
            String lastName,
            String email,
            String phone,
            String username,
            String password,
            String role,
            MultipartFile avatar
    ) {

        Map<String, Object> response = new HashMap<>();

        try {
            // Kiểm tra tính duy nhất của username và email
//            if (userRepository.existsByUsername(username) || userRepository.existsByEmail(email)) {
//                response.put("success", false);
//                response.put("message", "Tên đăng nhập hoặc email đã tồn tại.");
//                return response;
//            }

            // Kiểm tra dữ liệu bắt buộc cho người dùng
            if (firstName == null || firstName.trim().isEmpty() || lastName == null || lastName.trim().isEmpty()
                    || email == null || email.trim().isEmpty() || username == null || username.trim().isEmpty()
                    || password == null || password.trim().isEmpty()
                    || avatar == null || avatar.isEmpty()) {
                response.put("success", false);
                response.put("message", "Tất cả thông tin người dùng và ảnh đại diện đều bắt buộc.");
                return response;
            }

            // Kiểm tra dữ liệu bắt buộc cho EMPLOYER
            // Upload avatar lên Cloudinary
            String avatarUrl = cloudinaryUtil.uploadToCloudinary(avatar);
            if (avatarUrl == null) {
                response.put("success", false);
                response.put("message", "Lỗi khi upload ảnh đại diện.");
                return response;
            }

            // Lưu thông tin người dùng
            User user = new User();
            user.setFirstName(firstName.trim());
            user.setLastName(lastName.trim());
            user.setEmail(email.trim());
            user.setPhone(phone != null ? phone.trim() : null);
            user.setUsername(username.trim());
            user.setPassword(password); // Mã hóa mật khẩu tại tầng service
            user.setUserRole(role);
            user.setAvatar(avatarUrl);

            userRepository.addUser(user);

            // Lấy user từ database để đảm bảo có ID
            User savedUser = userRepository.getUserByUsername(username);
            if (savedUser == null || savedUser.getId() == null) {
                response.put("success", false);
                response.put("message", "Lỗi khi lưu thông tin người dùng.");
                return response;
            }

            response.put("success", true);
            response.put("message", "Đăng ký thành công! Nếu bạn là nhà tuyển dụng, vui lòng đợi quản trị viên xét duyệt.");
            response.put("user", savedUser); // Trả về thông tin user (có thể tùy chỉnh)
            return response;

        } catch (IOException e) {
            response.put("success", false);
            response.put("message", "Lỗi khi upload file: " + e.getMessage());
            return response;
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Đăng ký thất bại: " + e.getMessage());
            return response;
        }
    }

    @Override
    public User addUser_web(Map<String, String> params, MultipartFile avatar) {
        User u = new User();
        u.setFirstName(params.get("firstName"));
        u.setLastName(params.get("lastName"));
        u.setEmail(params.get("email"));
        u.setPhone(params.get("phone"));
        u.setUsername(params.get("username"));
        u.setPassword(this.passwordEncoder.encode(params.get("password")));
        u.setUserRole("CUSTOMER");

        if (!avatar.isEmpty()) {
            try {
                Map res = cloudinary.uploader().upload(avatar.getBytes(), ObjectUtils.asMap("resource_type", "auto"));
                u.setAvatar(res.get("secure_url").toString());
            } catch (IOException ex) {
                Logger.getLogger(ProductServiceImpl.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        return this.userRepository.addUser_web(u);
    }

    @Override
    public boolean authenticate_web(String username, String password) {
        return this.userRepository.authenticate_web(username, password);
    }
}
