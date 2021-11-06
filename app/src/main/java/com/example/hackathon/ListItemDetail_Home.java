package com.example.hackathon;

public class ListItemDetail_Home {

    public String companyName;
    public String jobField;
    public String info;
    public String date;

    public ListItemDetail_Home(String companyName,String jobField, String info, String date) {
        this.companyName = companyName;
        this.jobField = jobField;
        this.info = info;
        this.date = date;
    }

    public String getCompanyName() {
        return companyName;
    }
    public String getJobField() {
        return jobField;
    }
    public String getInfo() {
        return info;
    }
    public String getDate() {
        return date;
    }
}
