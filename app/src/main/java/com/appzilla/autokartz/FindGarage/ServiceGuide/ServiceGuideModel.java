package com.appzilla.autokartz.FindGarage.ServiceGuide;

public class ServiceGuideModel {

    private String serviceText_header,serviceText;
    private int image;

    public ServiceGuideModel() {
    }

    public ServiceGuideModel(String serviceText_header, String serviceText, int image) {
        this.serviceText_header = serviceText_header;
        this.serviceText = serviceText;
        this.image = image;
    }

    public String getServiceText_header() {
        return serviceText_header;
    }

    public void setServiceText_header(String serviceText_header) {
        this.serviceText_header = serviceText_header;
    }

    public String getServiceText() {
        return serviceText;
    }

    public void setServiceText(String serviceText) {
        this.serviceText = serviceText;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }
}
