/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.services;

import com.nnpn.pojo.User;
import com.nnpn.repositories.UserRepository;
import java.util.List;
import java.util.Map;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author admin
 */
//public interface UserService extends UserDetailsService {
//    User getUserByUsername(String username);
//    User addUser(Map<String, String> params, MultipartFile avatar);
//    boolean authenticate(String username, String password);
//}

public interface UserService extends UserDetailsService {

    User getUserByUsername(String username);

    User getUserById(int id);

//    User authenticate(String username, String password);

    User addUser(User user);

    void save(User user);

    UserRepository getUserRepository();

    UserDetails loadUserByUsername(String username);

//    List<Feedback> getFeedbacks(int productId);

    Map<String, Object> authenticateUser(String username, String password);

    Map<String, Object> registerUser(
            String firstName,
            String lastName,
            String email,
            String phone,
            String username,
            String password,
            String role,
            MultipartFile avatar
    );
           
    User addUser_web(Map<String, String> params, MultipartFile avatar);
    boolean authenticate_web(String username, String password);

}
