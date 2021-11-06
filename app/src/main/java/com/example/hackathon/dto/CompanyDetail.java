package com.example.hackathon.dto;

import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class CompanyDetail {
    @SerializedName("company_id")
    private Integer companyId;

    private String name;

    private String explanation;

    @SerializedName("website_url")
    private String websiteUrl;

    @SerializedName("logo_url")
    private String logoUrl;

    @SerializedName("is_reservation")
    private Boolean isReservation;

    @SerializedName("video_list")
    private List<Video> videoList;

    private Visit visit;
}
