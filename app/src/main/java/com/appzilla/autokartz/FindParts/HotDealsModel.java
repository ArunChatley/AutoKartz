package com.appzilla.autokartz.FindParts;

import org.w3c.dom.Text;

public class HotDealsModel {

    private int image;
    private String hotDealItems,headerItem;


    public HotDealsModel() {
    }

    public HotDealsModel(int image, String hotDealItems, String headerItem) {
        this.image = image;
        this.hotDealItems = hotDealItems;
        this.headerItem = headerItem;
    }


    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getHotDealItems() {
        return hotDealItems;
    }

    public void setHotDealItems(String hotDealItems) {
        this.hotDealItems = hotDealItems;
    }

    public String getHeaderItem() {
        return headerItem;
    }

    public void setHeaderItem(String headerItem) {
        this.headerItem = headerItem;
    }
}
