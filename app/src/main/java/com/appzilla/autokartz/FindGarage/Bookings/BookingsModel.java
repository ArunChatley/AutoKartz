package com.appzilla.autokartz.FindGarage.Bookings;

public class BookingsModel {

    private String text_bookingsName,text_bookingsDate;

    public BookingsModel() {
    }

    public BookingsModel(String text_bookingsName, String text_bookingsDate) {
        this.text_bookingsName = text_bookingsName;
        this.text_bookingsDate = text_bookingsDate;
    }

    public String getText_bookingsName() {
        return text_bookingsName;
    }

    public void setText_bookingsName(String text_bookingsName) {
        this.text_bookingsName = text_bookingsName;
    }

    public String getText_bookingsDate() {
        return text_bookingsDate;
    }

    public void setText_bookingsDate(String text_bookingsDate) {
        this.text_bookingsDate = text_bookingsDate;
    }
}
