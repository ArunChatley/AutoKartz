package com.appzilla.autokartz.FindParts.Categories;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class CategoriesModel {

    private int image;
    private String categoriesHeader;
    private ArrayList<String> imgArray;


    public CategoriesModel() {
    }

    public CategoriesModel(int image, String categoriesHeader, ArrayList<String> imgArray) {
        this.image = image;
        this.categoriesHeader = categoriesHeader;
        this.imgArray = imgArray;
    }

//    public CategoriesModel(int image, String categoriesHeader, String[] bannerName) {
//        this.image = image;
//        this.categoriesHeader = categoriesHeader;
//        this.bannerName = bannerName;
//    }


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
