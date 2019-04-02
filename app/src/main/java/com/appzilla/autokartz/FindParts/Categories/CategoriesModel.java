package com.appzilla.autokartz.FindParts.Categories;

import org.w3c.dom.Text;

public class CategoriesModel {

    private int image;
    private int imageBanner [];
    private String categoriesHeader,bannerName;


    public CategoriesModel() {
    }


    public CategoriesModel(int image, String categoriesHeader, String bannerName) {
        this.image = image;
        this.categoriesHeader = categoriesHeader;
        this.bannerName = bannerName;
    }

    public CategoriesModel(int image, int[] imageBanner, String categoriesHeader) {
        this.image = image;
        this.imageBanner = imageBanner;
        this.categoriesHeader = categoriesHeader;
    }

    public String getBannerName() {
        return bannerName;
    }

    public void setBannerName(String bannerName) {
        this.bannerName = bannerName;
    }




    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public int[] getImageBanner() {
        return imageBanner;
    }

    public void setImageBanner(int[] imageBanner) {
        this.imageBanner = imageBanner;
    }

    public String getCategoriesHeader() {
        return categoriesHeader;
    }

    public void setCategoriesHeader(String categoriesHeader) {
        this.categoriesHeader = categoriesHeader;
    }
}
