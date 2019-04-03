package com.appzilla.autokartz.Cartz;

public class CartzModel {
    private String cartz_itemName,cartz_itemQuantity;
    private int cartz_itemImage;

    public CartzModel() {
    }

    public CartzModel(String cartz_itemName, String cartz_itemQuantity, int cartz_itemImage) {
        this.cartz_itemName = cartz_itemName;
        this.cartz_itemQuantity = cartz_itemQuantity;
        this.cartz_itemImage = cartz_itemImage;
    }

    public String getCartz_itemName() {
        return cartz_itemName;
    }

    public void setCartz_itemName(String cartz_itemName) {
        this.cartz_itemName = cartz_itemName;
    }

    public String getCartz_itemQuantity() {
        return cartz_itemQuantity;
    }

    public void setCartz_itemQuantity(String cartz_itemQuantity) {
        this.cartz_itemQuantity = cartz_itemQuantity;
    }

    public int getCartz_itemImage() {
        return cartz_itemImage;
    }

    public void setCartz_itemImage(int cartz_itemImage) {
        this.cartz_itemImage = cartz_itemImage;
    }
}
