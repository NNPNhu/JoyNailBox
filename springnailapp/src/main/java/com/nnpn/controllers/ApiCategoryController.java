/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.controllers;

import com.nnpn.pojo.Category;
import com.nnpn.services.CategoryService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author huu-thanhduong
 */
@RestController
@RequestMapping("/api")
@CrossOrigin
public class ApiCategoryController {
    @Autowired
    private CategoryService cateService;
    @GetMapping("/categories")
    public ResponseEntity<List<Category>> list() {
        return new ResponseEntity<>(this.cateService.getCates(), HttpStatus.OK);
    }
    
//      @DeleteMapping("/categorys/{categoryId}")
//    @ResponseStatus(HttpStatus.NO_CONTENT)
//    public void destroy(@PathVariable(value = "categoryId") int id) {
//        this.cateService.deleleCategory(id);
//    }
//     @GetMapping("/categories")
//    public String addView(Model model) {
//        model.addAttribute("category", new Category());
//        return "categories";
//    }

//    @PostMapping("/add")
//    public String add(@Valid @ModelAttribute Category p, BindingResult result) {
//        if (result.hasErrors()) {
//            result.getAllErrors().forEach(e -> System.out.println("❌ " + e.toString()));
//            return "categoryForm";
//        }
//        // xử lý lưu sản phẩm
//
//        this.cateService.addOrUpdateCategory(p);
//
//        return "redirect:/";
//    }

//    @GetMapping("/categorys/{categoryId}")
//    public String updateView(Model model, @PathVariable(value = "categoryId") int id) {
//        model.addAttribute("category", this.cateService.getCategoryById(id));
//
//        return "categories";
//    }
//    

    
    @GetMapping("/categories/{categoryId}")
    public ResponseEntity<Category> retrieve(@PathVariable(value = "categoryId") int id) {
        return new ResponseEntity<>(this.cateService.getCategoryById(id), HttpStatus.OK);
    }
}
