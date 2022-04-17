package com.bnhap.groupon.beans.Category;

public class Category {

    int id;
    String categoryName;

    public Category(int id, String categoryName) {
        this(categoryName);
        this.id = id;

    }
    public Category(String categoryName) {
        this.categoryName = categoryName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCategoryName() {
        return categoryName;
    }


    @Override
    public String toString() {
        return "Category{" +
                "id=" + id +
                ", categoryName=" + categoryName +
                '}';
    }

}
