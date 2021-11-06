package com.example.hackathon.retrofit;

import com.example.hackathon.dto.CompanyDto;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;

import java.util.List;

public interface RetrofitAPI {
    @GET("/connection-test")
    Call<ResponseBody> getConnectionTest();

    @GET("/company/list")
    Call<List<CompanyDto>> getCompanies();

}
