package com.example.hackathon;

import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.MediaController;
import android.widget.ProgressBar;
import android.widget.VideoView;
import com.example.hackathon.dto.Company;
import com.example.hackathon.dto.CompanyDetail;
import com.example.hackathon.retrofit.RetrofitClient;
import com.example.hackathon.util.Status;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.util.ArrayList;
import java.util.List;

public class DetailActivity extends AppCompatActivity {

    //Video URL
    String videoUrl1 = "http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4";
    String videoUrl2 = "http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4";

//    WebView myWebView1 = (WebView) findViewById(R.id.webView1);
//    WebView myWebView2 = (WebView) findViewById(R.id.webView2);
//    myWebView1.loadUrl("http://www.example.com");
//    myWebView2.loadUrl("http://www.example.com");

    List<VideoView> videoViews = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Bundle bundle = getIntent().getExtras();
        Integer companyId = Integer.valueOf(bundle.getString("company_id"));
        getCompanyDetail(companyId);

        ProgressBar progressBar1;
        ProgressBar progressBar2;
        // finding videoview by its id
        VideoView videoView1 = findViewById(R.id.videoView1);
        VideoView videoView2 = findViewById(R.id.videoView2);

        // Uri object to refer the
        // resource from the videoUrl
        Uri uri1 = Uri.parse(videoUrl1);
        Uri uri2 = Uri.parse(videoUrl2);

        // sets the resource from the
        // videoUrl to the videoView
        videoView1.setVideoURI(uri1);
        videoView2.setVideoURI(uri2);

        // creating object of
        // media controller class
        MediaController mediaController1 = new MediaController(this);
        MediaController mediaController2 = new MediaController(this);

        // sets the anchor view
        // anchor view for the videoView
        mediaController1.setAnchorView(videoView1);
        mediaController2.setAnchorView(videoView2);

        // sets the media player to the videoView
        mediaController1.setMediaPlayer(videoView1);
        mediaController2.setMediaPlayer(videoView2);

        // sets the media controller to the videoView
        videoView1.setMediaController(mediaController1);
        videoView2.setMediaController(mediaController2);
//
        int mCurrentPosition = 0;

        Button back = (Button) findViewById(R.id.back);

        LinearLayout more_detail = findViewById(R.id.more_detail);
        more_detail.setVisibility(View.INVISIBLE);
        CardView card = findViewById(R.id.cardView);
        HorizontalScrollView videolist = findViewById(R.id.videolist);
        Button detail_button = (Button) findViewById(R.id.detail_button);

        detail_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (more_detail.getVisibility() == View.VISIBLE) {
                    card.setVisibility(View.VISIBLE);
                    videolist.setVisibility(View.VISIBLE);
                    more_detail.setVisibility(View.INVISIBLE);
                    detail_button.setText("자세히");
                } else {
                    card.setVisibility(View.INVISIBLE);
                    videolist.setVisibility(View.INVISIBLE);
                    more_detail.setVisibility(View.VISIBLE);
                    more_detail.bringToFront();
                    detail_button.setText("원래대로");
                }
            }
        });



        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DetailActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }

    private void getCompanyDetail(Integer companyId) {
        Call<CompanyDetail> call = RetrofitClient.getApiService().getCompany(companyId, Status.getUserId());

        call.enqueue(new Callback<CompanyDetail>() {
            @Override
            public void onResponse(Call<CompanyDetail> call, Response<CompanyDetail> response) {
                Log.d("connection test:", response.body().toString());

            }

            @Override
            public void onFailure(Call<CompanyDetail> call, Throwable t) {
                Log.d("connection test:", "failed");
                t.printStackTrace();
            }
        });
    }

}