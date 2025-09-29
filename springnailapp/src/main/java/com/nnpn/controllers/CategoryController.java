/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.controllers;

import com.nnpn.pojo.Category;
import com.nnpn.services.CategoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 *
 * @author User
 */
@Controller
public class CategoryController {

    @Autowired
    private CategoryService cateService;

    @GetMapping("/categories")
    public String list(Model model) {
        model.addAttribute("categories", cateService.getCates());
        model.addAttribute("category", new Category()); // dùng cho form
        return "categories";
    }

    @GetMapping("/categories/{id}")
    public String edit(Model model, @PathVariable("id") int id) {
        model.addAttribute("categories", cateService.getCates());
        model.addAttribute("category", cateService.getCategoryById(id));
        return "categories";
    }

//    @PostMapping("/categories")
//    public String save(@ModelAttribute Category c) {
//        cateService.addOrUpdateCategory(c);
//        return "redirect:/categories";
//    }

    @PostMapping("/add-cate")
    public String add(@Valid @ModelAttribute Category p, BindingResult result) {
        if (result.hasErrors()) {
            result.getAllErrors().forEach(e -> System.out.println("❌ " + e.toString()));
            return "categoryForm";
        }

        // xử lý lưu danh mục
        this.cateService.addOrUpdateCategory(p);

        return "redirect:/";
    }
     @DeleteMapping("/categories/{categoryId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void destroy(@PathVariable(value = "categoryId") int id) {
        this.cateService.deleleCategory(id);
    }
}
