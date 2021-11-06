package com.example.hackathon.dto;

import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Company {
    @SerializedName("company_id")
    private Integer companyId;

    private String name;

    private String explanation;

    @SerializedName("logo_url")
    private String logoUrl;

    @SerializedName("has_visit")
    private Boolean hasVisit;
}
