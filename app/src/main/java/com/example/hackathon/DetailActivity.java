package com.example.hackathon;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.MediaController;
import android.widget.ProgressBar;
import android.widget.VideoView;

public class DetailActivity extends AppCompatActivity {

    //Video URL
    String videoUrl = "http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ProgressBar progressBar;
        // finding videoview by its id
        VideoView videoView = findViewById(R.id.videoView);

        // Uri object to refer the
        // resource from the videoUrl
        Uri uri = Uri.parse(videoUrl);

        // sets the resource from the
        // videoUrl to the videoView
        videoView.setVideoURI(uri);

        // creating object of
        // media controller class
        MediaController mediaController = new MediaController(this);

        // sets the anchor view
        // anchor view for the videoView
        mediaController.setAnchorView(videoView);

        // sets the media player to the videoView
        mediaController.setMediaPlayer(videoView);

        // sets the media controller to the videoView
        videoView.setMediaController(mediaController);
//
        int mCurrentPosition = 0;

        LinearLayout more_detail = findViewById(R.id.more_detail);
        more_detail.setVisibility(View.INVISIBLE);
        CardView card = findViewById(R.id.cardView);
        HorizontalScrollView videolist = findViewById(R.id.videolist);
        Button detail_button = (Button) findViewById(R.id.detail_button);
        detail_button.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                if (more_detail.getVisibility() == View.VISIBLE) {
                    card.setVisibility(View.VISIBLE);
                    videolist.setVisibility(View.VISIBLE);
                    more_detail.setVisibility(View.INVISIBLE);
                    detail_button.setText("자세히");
                }
                else {
                    card.setVisibility(View.INVISIBLE);
                    videolist.setVisibility(View.INVISIBLE);
                    more_detail.setVisibility(View.VISIBLE);
                    more_detail.bringToFront();
                    detail_button.setText("원래대로");
                }
            }
        });
    }



}