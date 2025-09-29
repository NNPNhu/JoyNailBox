
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.filters;

import com.nimbusds.jwt.SignedJWT;
import com.nnpn.util.JwtUtils;
import com.nnpn.util.JwtUtils;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 *
 * @author huu-thanhduong
 */
public class JwtFilter implements Filter {

//    @Override
//    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
//        HttpServletRequest httpRequest = (HttpServletRequest) request;
//        if (httpRequest.getRequestURI().startsWith(String.format("%s/api/followed", httpRequest.getContextPath()))) {
//            String header = httpRequest.getHeader("Authorization");
//            if (header == null || !header.startsWith("Bearer ")) {
//                ((HttpServletResponse) response).sendError(HttpServletResponse.SC_UNAUTHORIZED, "Missing or invalid Authorization header.");
//                return;
//            }
//            String token = header.substring(7);
//            try {
//                String username = JwtUtils.validateTokenAndGetUsername(token);
//                if (username != null) {
//                    httpRequest.setAttribute("username", username);
//                    // Thêm kiểm tra role nếu cần
//                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username, null, null);
//                    SecurityContextHolder.getContext().setAuthentication(authentication);
//                    chain.doFilter(request, response);
//                    return;
//                }
//            } catch (Exception e) {
//                // Log lỗi
//            }
//            ((HttpServletResponse) response).sendError(HttpServletResponse.SC_UNAUTHORIZED, "Token không hợp lệ hoặc hết hạn");
//        }
//        chain.doFilter(request, response);
//    }
    private static final List<String> SECURE_API_PATHS = List.of(
            //            "/api/login",
            //            "/api/users",
            // "/api/categories",
            "/api/secure/cart",
            "/api/secure/profile",
            "/api/products/",
            "/api/orders"
    );

//    @Override
//    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
//            throws IOException, ServletException {
//
//        HttpServletRequest httpRequest = (HttpServletRequest) request;
//        HttpServletResponse httpResponse = (HttpServletResponse) response;
//
//        addCorsHeaders(httpRequest, httpResponse);
//
//        if ("OPTIONS".equalsIgnoreCase(httpRequest.getMethod())) {
//            httpResponse.setStatus(HttpServletResponse.SC_OK);
//            return;
//        }
//
//        String contextPath = httpRequest.getContextPath();
//        String requestURI = httpRequest.getRequestURI();
//
//        boolean requiresAuth = SECURE_API_PATHS.stream()
//                .anyMatch(apiPath -> requestURI.startsWith(contextPath + apiPath));
//
//        if (requestURI.equals(contextPath + "/api/login")) {
//            chain.doFilter(request, response);
//            return;
//        }
//
//        if (requiresAuth) {
//            String header = httpRequest.getHeader("Authorization");
//
//            if (header == null || !header.startsWith("Bearer ")) {
//                httpResponse.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Missing or invalid Authorization header.");
//                return;
//            }
//
//            String token = header.substring(7);
//            try {
//                SignedJWT jwt = SignedJWT.parse(token);
//                String username = jwt.getJWTClaimsSet().getSubject();
//                List<String> roles = (List<String>) jwt.getJWTClaimsSet().getClaim("authorities");
//
//                if (username != null && roles != null) {
//                    List<GrantedAuthority> authorities = roles.stream()
//                            .map(SimpleGrantedAuthority::new)
//                            .collect(Collectors.toList());
//
//                    UsernamePasswordAuthenticationToken authToken
//                            = new UsernamePasswordAuthenticationToken(username, null, authorities);
//                    SecurityContextHolder.getContext().setAuthentication(authToken);
//                    chain.doFilter(request, response);
//                    return;
//                }
//
//                httpResponse.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Token không hợp lệ hoặc thiếu quyền");
//
//            } catch (Exception e) {
//                httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//                httpResponse.setContentType("application/json");
//                httpResponse.getWriter().write("{\"error\": \"Token không hợp lệ hoặc lỗi xác thực\"}");
//            }
//            return;
//        }
//
//        chain.doFilter(request, response);
//    }
//   
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        addCorsHeaders(httpRequest, httpResponse); // ✅ Thêm CORS headers luôn

        // Nếu là preflight request (OPTIONS), trả về luôn
        if ("OPTIONS".equalsIgnoreCase(httpRequest.getMethod())) {
            httpResponse.setStatus(HttpServletResponse.SC_OK);
            return;
        }

        String contextPath = httpRequest.getContextPath(); // ví dụ: "/JobSearchWebApp"
        String requestURI = httpRequest.getRequestURI();   // ví dụ: "/JobSearchWebApp/api/followed"

        boolean requiresAuth = SECURE_API_PATHS.stream()
                .anyMatch(apiPath -> requestURI.startsWith(contextPath + apiPath));
        System.out.println("[DEBUG] requiresAuth: " + requiresAuth);
        System.out.println("[DEBUG] Authorization header: " + httpRequest.getHeader("Authorization"));

        System.out.println("[DEBUG] contextPath: " + contextPath);
        System.out.println("[DEBUG] requestURI: " + requestURI);
        SECURE_API_PATHS.forEach(path -> System.out.println("[DEBUG] path check: " + contextPath + path + " vs " + requestURI));

        if (requestURI.equals(contextPath + "/api/login")) {
            chain.doFilter(request, response);
            return;
        }

        if (requiresAuth) {
            String header = httpRequest.getHeader("Authorization");
            if (header == null || !header.startsWith("Bearer ")) {
                httpResponse.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Missing or invalid Authorization header.");
                return;
            }

            String token = header.substring(7);
            try {
                SignedJWT jwt = SignedJWT.parse(token);
                String username = jwt.getJWTClaimsSet().getSubject();

                // Lấy danh sách quyền từ token
                List<String> roles = (List<String>) jwt.getJWTClaimsSet().getClaim("authorities");

                if (username != null && roles != null) {
                    List<GrantedAuthority> authorities = roles.stream()
                            .map(SimpleGrantedAuthority::new)
                            .collect(Collectors.toList());

                    UsernamePasswordAuthenticationToken authentication
                            = new UsernamePasswordAuthenticationToken(username, null, authorities);

                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    chain.doFilter(request, response);
                    return;
                }

                // Nếu không có username hoặc roles
                httpResponse.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Token không hợp lệ hoặc thiếu quyền");
                return;

            } catch (Exception e) {
                addCorsHeaders(httpRequest, httpResponse);
                httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                httpResponse.setContentType("application/json");
                httpResponse.getWriter().write("{\"error\": \"Token không hợp lệ hoặc lỗi xác thực\"}");
                return;
            }
        }

        chain.doFilter(request, response);
    }

    private void addCorsHeaders(HttpServletRequest request, HttpServletResponse response) {
        response.setHeader("Access-Control-Allow-Origin", "http://localhost:3000");
        response.setHeader("Access-Control-Allow-Credentials", "true");
        response.setHeader("Access-Control-Allow-Headers", "Authorization, Content-Type");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, PATCH, DELETE, OPTIONS");
    }

}
