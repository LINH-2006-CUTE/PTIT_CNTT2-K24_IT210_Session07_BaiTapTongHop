package com.example.session07_it210_baitaptonghop.controller;

import com.example.session07_it210_baitaptonghop.model.DailyDishDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/daily")
public class DailyController {

    @ModelAttribute("categories")
    public List<String> getCategories() {
        return Arrays.asList("Điểm tâm", "Bữa trưa", "Ăn vặt", "Đồ uống");
    }

    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("dailyDish", new DailyDishDTO());
        return "daily-special";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("dailyDish") DailyDishDTO dto,
                       @RequestParam("bannerFile") MultipartFile file,
                       RedirectAttributes redirect) {
        if (file.isEmpty()) {
            redirect.addFlashAttribute("error", "Vui lòng chọn ảnh ");
            return "redirect:/daily/form";
        }
        System.out.println("Đã nhận món: " + dto.getName() + "Upload thành công");

        return "redirect:/daily/success";
    }
}