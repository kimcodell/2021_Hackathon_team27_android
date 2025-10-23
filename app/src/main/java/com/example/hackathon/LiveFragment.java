package com.example.hackathon;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.VideoView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.hackathon.dto.Company;
import com.example.hackathon.dto.Video;
import com.example.hackathon.retrofit.RetrofitClient;
//import com.squareup.picasso.Picasso;
//import com.squareup.picasso.PicassoProvider;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LiveFragment extends Fragment {

    private Activity mActivity = null;

    private View view;
    VideoView video1;
    ImageView imageView;
    ImageView imageView2;

    private String myUrl = "http://";// 접속 URL (내장HTML의 경우 왼쪽과 같이 쓰고 아니면 걍 URL)

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_live,container, false);

        imageView = (ImageView) view.findViewById(R.id.webView);//xml 자바코드 연결
//        Picasso.get().load("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRlUGQ0CPnNfpS22vp0nBg1t9Ryw-mGkjMzMA&usqp=CAU").into(imageView);
//        mWebView.getSettings().setJavaScriptEnabled(true);//자바스크립트 허용
//        mWebView.loadUrl("https://www.youtube.com/watch?v=COxGIk7KBfY");//웹뷰 실행
//        mWebView.setWebChromeClient(new WebChromeClient());//웹뷰에 크롬 사용 허용//이 부분이 없으면 크롬에서 alert가 뜨지 않음
//        mWebView.setWebViewClient(new WebViewClientClass());//새창열기 없이 웹뷰 내에서 다시 열기//페이지 이동 원활히 하기위해 사용

        imageView2 = (ImageView) view.findViewById(R.id.webView1);//xml 자바코드 연결
//        Picasso.get().load("http://talkimg.imbc.com/TVianUpload/tvian/TViews/image/2021/03/02/AY13Cho7CmAR637503176089836063.jpg").into(imageView2);

//        mWebView1.getSettings().setJavaScriptEnabled(true);//자바스크립트 허용
//        mWebView1.loadUrl("https://www.youtube.com/watch?v=PYt-XP7Ap8I");//웹뷰 실행
//        mWebView1.setWebChromeClient(new WebChromeClient());//웹뷰에 크롬 사용 허용//이 부분이 없으면 크롬에서 alert가 뜨지 않음
//        mWebView1.setWebViewClient(new WebViewClientClass());//새창열기 없이 웹뷰 내에서 다시 열기//페이지 이동 원활히 하기위해 사용
        getVideos();

        return view;
    }

    private void getVideos() {
        Call<List<Video>> call = RetrofitClient.getApiService().getVideos();

        call.enqueue(new Callback<List<Video>>() {
            @Override
            public void onResponse(Call<List<Video>> call, Response<List<Video>> response) {
                Log.d("load video data:", response.body().toString());
                //Adapter.addAll(response.body());
            }

            @Override
            public void onFailure(Call<List<Video>> call, Throwable t) {
                Log.d("load video data:", "failed");
                t.printStackTrace();
            }
        });
    }
}
