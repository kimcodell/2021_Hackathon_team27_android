package com.example.hackathon.dto;

import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CompanyDto {
    @SerializedName("company_id")
    private String companyId;

    private String name;

    private String explanation;

    @SerializedName("logo_url")
    private String logoUrl;

    @SerializedName("has_visit")
    private Boolean hasVisit;
}
