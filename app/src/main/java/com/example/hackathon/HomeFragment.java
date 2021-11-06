package com.example.hackathon;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.hackathon.retrofit.RetrofitClient;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

public class HomeFragment extends Fragment {
    private View view;
    ListView companylist;
    ArrayList<ListItemDetail_Home> listViewData;
    private  CompanyListAdapter_Home Adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_home,container, false);

        listViewData = new ArrayList<>();
        listViewData.add(new ListItemDetail_Home("네이버", "안드로이드", "판교에 위치, 견학 환영","2021/11/06"));
        listViewData.add(new ListItemDetail_Home("카카오", "안드로이드", "판교에 위치, 견학 환영","2021/11/06"));
        listViewData.add(new ListItemDetail_Home("타다", "안드로이드", "판교에 위치, 견학 환영","2021/11/06"));

        companylist = (ListView) view.findViewById(R.id.companylist);
        Adapter = new CompanyListAdapter_Home(getContext(),listViewData);
        companylist.setAdapter(Adapter);
        companylist.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long l) {
                Intent intent = new Intent(getActivity(), DetailActivity.class);
                startActivity(intent);
            }
        });

        getTest();

        return view;
    }

    private void getTest() {
        Call<ResponseBody> call = RetrofitClient.getApiService().getConnectionTest();

        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    Log.d("connection test:", response.body().string());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Log.d("connection test:", "failed");
                t.printStackTrace();
            }
        });
    }
}
