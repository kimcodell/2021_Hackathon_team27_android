package com.example.hackathon.dto;

import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@Data
@AllArgsConstructor
public class Visit {
    @SerializedName("visit_id")
    private Integer visitId;

    @SerializedName("start_at")
    private Instant startAt;

    private String detail;

    private Integer capacity;

    @SerializedName("num_of_subscriber")
    private Integer numOfSubscriber;
}
