/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.nnpn.repositories;

import com.nnpn.pojo.Category;
import java.util.List;

/**
 *
 * @author admin
 */
public interface CategoryRepository {
    List<Category> getCates();
    Category addOrUpdateCategory(Category c);
    void deleleCategory(int id);
    Category getCategoryById(int id);

}
