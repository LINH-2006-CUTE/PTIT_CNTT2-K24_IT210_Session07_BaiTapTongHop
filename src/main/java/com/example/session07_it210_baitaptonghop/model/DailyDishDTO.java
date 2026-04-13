package com.example.session07_it210_baitaptonghop.model;

public class DailyDishDTO {
    private String name;
    private String category;
    public DailyDishDTO() {
    }
    public DailyDishDTO(String name, String category) {
        this.name = name;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}