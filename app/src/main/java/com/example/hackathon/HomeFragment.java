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
import com.example.hackathon.dto.CompanyDto;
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
    List<CompanyDto> listViewData = new ArrayList<>();
    private  CompanyListAdapter_Home Adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_home,container, false);

        getTest();
        companylist = (ListView) view.findViewById(R.id.companylist);

        Adapter = new CompanyListAdapter_Home(getContext(),listViewData);




        return view;
    }

    private void getTest() {
        Call<List<CompanyDto>> call = RetrofitClient.getApiService().getCompanies();

        call.enqueue(new Callback<List<CompanyDto>>() {
            @Override
            public void onResponse(Call<List<CompanyDto>> call, Response<List<CompanyDto>> response) {
                Log.d("connection test:", response.body().toString());
                listViewData.addAll(response.body());
                companylist.setAdapter(Adapter);
                companylist.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> parent, View view, int position, long l) {
                        Intent intent = new Intent(getActivity(), DetailActivity.class);
                        startActivity(intent);
                    }
                });
            }

            @Override
            public void onFailure(Call<List<CompanyDto>> call, Throwable t) {
                Log.d("connection test:", "failed");
                t.printStackTrace();
            }
        });
    }
}
