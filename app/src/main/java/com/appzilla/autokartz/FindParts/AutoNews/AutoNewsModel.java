package com.appzilla.autokartz.FindParts.AutoNews;

public class AutoNewsModel {

    private String autoNewsText_header,autoNewsText;
    private int image;

    public AutoNewsModel() {
    }

    public AutoNewsModel(String autoNewsText_header, String autoNewsText, int image) {
        this.autoNewsText_header = autoNewsText_header;
        this.autoNewsText = autoNewsText;
        this.image = image;
    }

    public String getAutoNewsText_header() {
        return autoNewsText_header;
    }

    public void setAutoNewsText_header(String autoNewsText_header) {
        this.autoNewsText_header = autoNewsText_header;
    }

    public String getAutoNewsText() {
        return autoNewsText;
    }

    public void setAutoNewsText(String autoNewsText) {
        this.autoNewsText = autoNewsText;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }
}
