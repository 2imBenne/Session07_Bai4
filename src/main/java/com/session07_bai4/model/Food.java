package com.session07_bai4.model;

import java.math.BigDecimal;

public class Food {
    private Long id;
    private String name;
    private String category;
    private BigDecimal price;
    private String description;
    private String imageFileName;
    private String imagePhysicalPath;

    public Food() {
    }

    public Food(Long id, String name, String category, BigDecimal price, String description, String imageFileName, String imagePhysicalPath) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.description = description;
        this.imageFileName = imageFileName;
        this.imagePhysicalPath = imagePhysicalPath;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageFileName() {
        return imageFileName;
    }

    public void setImageFileName(String imageFileName) {
        this.imageFileName = imageFileName;
    }

    public String getImagePhysicalPath() {
        return imagePhysicalPath;
    }

    public void setImagePhysicalPath(String imagePhysicalPath) {
        this.imagePhysicalPath = imagePhysicalPath;
    }

    @Override
    public String toString() {
        return "Food{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", description='" + description + '\'' +
                ", imageFileName='" + imageFileName + '\'' +
                ", imagePhysicalPath='" + imagePhysicalPath + '\'' +
                '}';
    }
}
