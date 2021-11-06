package com.example.hackathon;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class MypageFragment extends Fragment {

    private View view;
    Button findid;
    Button findpw;
    Button future;
    Button past;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_mypage,container, false);
        findid = view.findViewById(R.id.changeinfoButton);

        findid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(), Test.class);
                startActivity(intent);
            }
        });
        findpw = view.findViewById(R.id.loginButton);

        findpw.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(), Test.class);
                startActivity(intent);
            }
        });

        future = view.findViewById(R.id.willgoButton);
        future.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(), MyCompany.class);
                startActivity(intent);
            }
        });

        past = view.findViewById(R.id.wentButton);
        past.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(getActivity(), MyCompany.class);
                startActivity(intent);
            }
        });



        return view;
    }
}
