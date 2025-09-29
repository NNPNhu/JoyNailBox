/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.configs;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.nnpn.filters.ApiAuthenticationFilter;
import com.nnpn.filters.JwtFilter;
//import com.nnpn.util.JwtRequestFilter;
import com.nnpn.util.JwtUtils;
import java.util.Properties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpMethod;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.handler.HandlerMappingIntrospector;

/**
 *
 * @author admin
 */
@Configuration
@EnableWebSecurity
@EnableTransactionManagement
@ComponentScan(basePackages = {
    "com.nnpn.controllers",
    "com.nnpn.repositories",
    "com.nnpn.services"
})
public class SpringSecurityConfigs {

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private Environment environment;

//    @Autowired
//    private JwtRequestFilter jwtRequestFilter;
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public HandlerMappingIntrospector mvcHandlerMappingIntrospector() {
        return new HandlerMappingIntrospector();
    }

    @Bean
    public Cloudinary cloudinary() {
        Cloudinary cloudinary
                = new Cloudinary(ObjectUtils.asMap(
                        "cloud_name", "dlujkp27n",
                        "api_key", "249677818335624",
                        "api_secret", "88ZX0HPUwOMHSUVEDq7FJl1VGHk",
                        "secure", true));
        return cloudinary;
    }

    @Bean
    public MultipartResolver multipartResolver() {
        return new StandardServletMultipartResolver();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationManager authenticationManager) throws Exception {
        http.cors().and().csrf(c -> c.disable())
                .authorizeHttpRequests(requests -> requests
                .requestMatchers("/", "/home", "/index", "/login", "/register", "/js/**").permitAll()
                // products
                .requestMatchers("/add").hasAuthority("ADMIN")
//                //categories
                .requestMatchers("/add-cate").hasAuthority("ADMIN")
                //comments
                .requestMatchers("/comments/**").hasAnyAuthority("ADMIN","STAFF")
                .requestMatchers("/products/*/comments").hasAnyAuthority("ADMIN","STAFF")
                // orders
                .requestMatchers("/orders").hasAnyAuthority("ADMIN","STAFF")
                // stats
                .requestMatchers("/stats", "/stats/**").hasAuthority("ADMIN")
                // API phân quyền
                .requestMatchers("/api/orders/pending").hasAuthority("CUSTOMER")
                .requestMatchers("/api/orders/completed").hasAuthority("CUSTOMER")
                .requestMatchers("/api/orders/rejected").hasAuthority("CUSTOMER")
                .requestMatchers("/api/products/*/comments").permitAll()
                .requestMatchers("/api/del-products/*").hasAuthority("ADMIN")

                .requestMatchers("/api/comments/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/orders/**").permitAll()
                // Các endpoint dành riêng cho ADMIN
                .requestMatchers(HttpMethod.PATCH, "/api/orders/**").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/orders/**").hasAnyAuthority("ADMIN","STAFF")
                .requestMatchers("/api/categories").permitAll()
                .requestMatchers("/api/login").permitAll()
                .requestMatchers("/api/secure/**").hasAuthority("CUSTOMER")
                .requestMatchers("/api/users").permitAll()
                .requestMatchers("/api/users/**").permitAll()
                .requestMatchers("/api/stats/**").hasAuthority("ADMIN")
                .anyRequest().permitAll()
                )
                // .addFilterBefore(new ApiAuthenticationFilter(authenticationManager), UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(new JwtFilter(), UsernamePasswordAuthenticationFilter.class)
                .httpBasic(Customizer.withDefaults())
                .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .successHandler((request, response, authentication) -> {
                    System.out.println("[DEBUG] Login success for user: " + authentication.getName() + ", role: " + authentication.getAuthorities());
                    String role = authentication.getAuthorities().stream()
                            .findFirst()
                            .map(gr -> gr.getAuthority())
                            .orElse("");
                    if (role.equals("ADMIN")) {
                        response.sendRedirect("/SaleWebApp/admin/dashboard");
                    } else {
                        response.sendRedirect("/SaleWebApp/");
                    }
                })
                .defaultSuccessUrl("/", true)
                .failureHandler((request, response, exception) -> {
                    String errorMessage = "Tên đăng nhập hoặc mật khẩu không đúng";
                    
                    request.getSession().setAttribute("error", errorMessage);
                    response.sendRedirect("/SaleWebApp/login?error=true");
                })
                .permitAll()
                )
                .logout(logout -> logout
                .logoutSuccessUrl("/").permitAll()
                )
                .exceptionHandling(e -> e
                .accessDeniedPage("/login")
                );

        return http.build();
    }
//     @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//            .cors(Customizer.withDefaults()) // ✅ Quan trọng để bật CORS
//            .csrf(csrf -> csrf.disable())
//            .authorizeHttpRequests(auth -> auth
//                .requestMatchers("/", "/home", "/index", "/login", "/register", "/js/**").permitAll()
//                // Admin page
//                .requestMatchers("/admin/**").hasRole("ADMIN")
//
//                // Web pages: products, comments, categories, orders
//                .requestMatchers("/add").hasAuthority("ADMIN")
//                .requestMatchers("/products/update-active").hasAuthority("ADMIN")
//                .requestMatchers("/comments/**").hasAuthority("ADMIN")
//                .requestMatchers("/products/*/comments").hasAuthority("ADMIN")
//                .requestMatchers("/add-cate").hasAuthority("ADMIN")
//                .requestMatchers("/orders").hasAuthority("ADMIN")
//                .requestMatchers("/jobapplications/**").hasAuthority("EMPLOYER")
//                .requestMatchers("/stats", "/stats/**").hasAuthority("ADMIN")
//
//                // API phân quyền
//                .requestMatchers("/api/orders/pending").hasAuthority("CUSTOMER")
//                .requestMatchers("/api/orders/completed").hasAuthority("CUSTOMER")
//                .requestMatchers("/api/orders/rejected").hasAuthority("CUSTOMER")
//
//                .requestMatchers(HttpMethod.GET, "/api/orders/**").permitAll()
//                .requestMatchers(HttpMethod.PATCH, "/api/orders/**").hasAuthority("ADMIN")
//                .requestMatchers(HttpMethod.POST, "/api/orders/**").hasAuthority("ADMIN")
//
//                .requestMatchers("/api/comments/**").hasAuthority("CUSTOMER") // ✅ Quan trọng
//                .requestMatchers("/api/categories").permitAll()
//
//                .requestMatchers("/api/login").permitAll()
//                .requestMatchers("/api/secure/**").hasAuthority("CUSTOMER")
//                .requestMatchers("/api/users/**").permitAll()
//                .requestMatchers("/api/stats/**").hasAuthority("ADMIN")
//
//                .anyRequest().permitAll()
//            )
//            .addFilterBefore(new JwtFilter(), UsernamePasswordAuthenticationFilter.class) // ✅ Filter kiểm tra token
//            .httpBasic(Customizer.withDefaults())
//            .formLogin(form -> form
//                .loginPage("/login")
//                .loginProcessingUrl("/login")
//                .successHandler((request, response, authentication) -> {
//                    System.out.println("[DEBUG] Login success for user: " + authentication.getName() + ", role: " + authentication.getAuthorities());
//                    String role = authentication.getAuthorities().stream()
//                            .findFirst()
//                            .map(GrantedAuthority::getAuthority)
//                            .orElse("");
//                    if ("ADMIN".equals(role)) {
//                        response.sendRedirect("/SaleWebApp/admin/dashboard");
//                    } else {
//                        response.sendRedirect("/SaleWebApp/");
//                    }
//                })
//                .defaultSuccessUrl("/", true)
//                .failureHandler((request, response, exception) -> {
//                    String errorMessage = "Tên đăng nhập hoặc mật khẩu không đúng";
//                    if (exception.getMessage().contains("chưa được kích hoạt")) {
//                        errorMessage = "Tài khoản chưa được kích hoạt";
//                    } else if (exception.getMessage().contains("chưa được phê duyệt")) {
//                        errorMessage = "Tài khoản EMPLOYER chưa được phê duyệt";
//                    }
//                    request.getSession().setAttribute("error", errorMessage);
//                    response.sendRedirect("/SaleWebApp/login?error=true");
//                })
//                .permitAll()
//            )
//            .logout(logout -> logout
//                .logoutSuccessUrl("/").permitAll()
//            )
//            .exceptionHandling(e -> e
//                .accessDeniedPage("/login")
//            );
//
//        return http.build();
//    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());
    }

    @Bean
    public JwtUtils jwtUtils() {
        return new JwtUtils();
    }

    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:3000")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS")
                .allowedHeaders("*") // Cho phép tất cả header
                .allowCredentials(true) //Cho phép gửi cookie/token
                .maxAge(3600); // Thời gian cache preflight (tùy chọn);
    }
}
