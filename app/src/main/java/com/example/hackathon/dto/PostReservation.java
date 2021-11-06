package com.example.hackathon.dto;

import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PostReservation {
    @SerializedName("visit_id")
    private Integer visitId;

    @SerializedName("user_id")
    private Integer userId;
}
