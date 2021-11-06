package com.example.hackathon.retrofit;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;

public interface RetrofitAPI {
    @GET("/connection-test")
    Call<ResponseBody> getConnectionTest();
}
