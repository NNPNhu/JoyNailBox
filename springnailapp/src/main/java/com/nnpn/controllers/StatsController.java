/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnpn.controllers;

import com.nnpn.services.StatsService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author User
 */
@Controller
@RequestMapping("/stats")
public class StatsController {

    @Autowired
    private StatsService statsService;

    @GetMapping
    public String statsView(Model model) {
        model.addAttribute("mode", "product"); // mặc định
        model.addAttribute("selectedTime", "MONTH");
        model.addAttribute("selectedYear", java.time.Year.now().getValue());
        model.addAttribute("stats", List.of()); // danh sách trống ban đầu
        return "stats"; // trả về stats.html
    }

    @GetMapping("/revenue")
    public String statsForm(Model model) {
        model.addAttribute("mode", "product");
        model.addAttribute("selectedTime", "MONTH");
        model.addAttribute("selectedYear", java.time.Year.now().getValue());
        model.addAttribute("stats", List.of());
        return "stats";
    }

    @PostMapping("/revenue")
    public String statsRevenue(Model model,
            @RequestParam("mode") String mode,
            @RequestParam("time") String time,
            @RequestParam("year") int year) {
        try {
            List<Object[]> stats = "product".equals(mode)
                    ? statsService.statsRevenueByProduct()
                    : statsService.statsRevenueByTime(time, year);

            model.addAttribute("mode", mode);
            model.addAttribute("selectedTime", time);
            model.addAttribute("selectedYear", year);
            model.addAttribute("stats", stats);

            return "stats";
        } catch (Exception ex) {
            ex.printStackTrace(); // ✅ log lỗi ra console
            model.addAttribute("error", "Lỗi khi thống kê: " + ex.getMessage());
            return "stats";
        }
    }

}
