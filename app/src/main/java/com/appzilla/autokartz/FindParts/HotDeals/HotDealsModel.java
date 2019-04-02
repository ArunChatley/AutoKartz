package com.appzilla.autokartz.FindParts.HotDeals;

public class HotDealsModel {

    private String  hotdeal_imageName;


    public HotDealsModel() {
    }

    public HotDealsModel(String hotdeal_imageName) {
        this.hotdeal_imageName = hotdeal_imageName;
    }

    public String getHotdeal_imageName() {
        return hotdeal_imageName;
    }

    public void setHotdeal_imageName(String hotdeal_imageName) {
        this.hotdeal_imageName = hotdeal_imageName;
    }
}
