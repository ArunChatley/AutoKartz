package com.appzilla.autokartz.FindParts.Categories;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class CategoriesModel {

    private int image;
    private String categoriesHeader;
    private ArrayList<String> imgArray;


    public CategoriesModel() {
    }



    public ArrayList<String> getImgArray() {
        return imgArray;
    }

    public void setImgArray(ArrayList<String> imgArray) {
        this.imgArray = imgArray;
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


}
