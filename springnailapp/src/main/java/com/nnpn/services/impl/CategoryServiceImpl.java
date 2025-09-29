/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.services.impl;

import com.cloudinary.utils.ObjectUtils;
import com.nnpn.pojo.Category;
import com.nnpn.pojo.Category;
import com.nnpn.repositories.CategoryRepository;
import com.nnpn.services.CategoryService;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author admin
 */
@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryRepository cateRepo;

    @Override
    public List<Category> getCates() {
        return this.cateRepo.getCates();
    }
     @Override
    public Category addOrUpdateCategory(Category p) {
        return this.cateRepo.addOrUpdateCategory(p);
    }
       @Override
    public void deleleCategory(int id) {
        this.cateRepo.deleleCategory(id);
    }
      @Override
    public Category getCategoryById(int id) {
        return this.cateRepo.getCategoryById(id);
    }
}
