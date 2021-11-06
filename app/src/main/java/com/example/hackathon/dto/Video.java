package com.example.hackathon.dto;

import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Video {
    @SerializedName("video_id")
    private Integer videoId;

    @SerializedName("thumbnails_image")
    private String thumbnailsImage;

    @SerializedName("video_url")
    private String videoUrl;
}
