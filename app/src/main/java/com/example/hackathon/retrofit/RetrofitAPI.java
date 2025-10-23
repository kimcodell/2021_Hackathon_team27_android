package com.example.hackathon.retrofit;

import com.example.hackathon.dto.Company;
import com.example.hackathon.dto.CompanyDetail;
import com.example.hackathon.dto.PostReservation;
import com.example.hackathon.dto.Reservation;
import com.example.hackathon.dto.Video;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

import java.util.List;

public interface RetrofitAPI {
    @GET("/connection-test")
    Call<ResponseBody> getConnectionTest();

    @GET("/company/list")
    Call<List<Company>> getCompanies();

    @GET("/company/{id}/{user_id}")
    Call<CompanyDetail> getCompany(@Path("id") Integer companyId, @Path("user_id") Integer userId);

    @GET("/reservation/list/{user_id}")
    Call<Reservation> getReservation(@Path("user_id") Integer userId);

    @POST("/reservation")
    Call postReservation(@Body PostReservation reservation);

    @GET("/video/list")
    Call<List<Video>> getVideos();
}
