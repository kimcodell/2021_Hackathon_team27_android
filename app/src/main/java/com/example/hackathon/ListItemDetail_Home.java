package com.example.hackathon;

public class ListItemDetail_Home {

    public String companyName;
    public String groupPeople;
    public ListItemDetail_Home(String groupTittle, String groupPeople) {
        this.companyName = groupTittle;
        this.groupPeople = groupPeople;
    }

    public String getGroupTittle() {
        return companyName;
    }

    public String getGroupPeople() {
        return groupPeople;
    }
}
