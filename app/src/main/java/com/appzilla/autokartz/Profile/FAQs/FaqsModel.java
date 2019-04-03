package com.appzilla.autokartz.Profile.FAQs;

public class FaqsModel {
    private String faqs_header,faqs_answer;

    public FaqsModel() {
    }

    public FaqsModel(String faqs_header, String faqs_answer) {
        this.faqs_header = faqs_header;
        this.faqs_answer = faqs_answer;
    }


    public String getFaqs_header() {
        return faqs_header;
    }

    public void setFaqs_header(String faqs_header) {
        this.faqs_header = faqs_header;
    }

    public String getFaqs_answer() {
        return faqs_answer;
    }

    public void setFaqs_answer(String faqs_answer) {
        this.faqs_answer = faqs_answer;
    }
}
