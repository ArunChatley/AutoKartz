package com.appzilla.autokartz.FindParts;

import org.w3c.dom.Text;

public class CategoriesModel {

    private int image,image_two;
    private String categoriesHeader,categoriesItem;


    public CategoriesModel() {
    }

    public CategoriesModel(int image, int image_two, String categoriesHeader, String categoriesItem) {
        this.image = image;
        this.image_two = image_two;
        this.categoriesHeader = categoriesHeader;
        this.categoriesItem = categoriesItem;
    }

    public int getImage_two() {
        return image_two;
    }

    public void setImage_two(int image_two) {
        this.image_two = image_two;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getCategoriesHeader() {
        return categoriesHeader;
    }

    public void setCategoriesHeader(String categoriesHeader) {
        this.categoriesHeader = categoriesHeader;
    }

    public String getCategoriesItem() {
        return categoriesItem;
    }

    public void setCategoriesItem(String categoriesItem) {
        this.categoriesItem = categoriesItem;
    }
}
