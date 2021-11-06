package com.example.hackathon;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.hackathon.dto.Company;
import com.example.hackathon.retrofit.RetrofitClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {
    private View view;
    ListView companylist;
    List<Company> listViewData = new ArrayList<>();
    private  CompanyListAdapter_Home Adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_home,container, false);


        companylist = (ListView) view.findViewById(R.id.companylist);

        Adapter = new CompanyListAdapter_Home(getContext(),listViewData);

        companylist.setAdapter(Adapter);
        if (listViewData.isEmpty()) {
            getCompanies();
        }
        companylist.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long l) {
                Intent intent = new Intent(getActivity(), DetailActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("company_id", String.valueOf(position));
                intent.putExtras(bundle);
                startActivity(intent);
            }
        });

        return view;
    }

    private void getCompanies() {
        Call<List<Company>> call = RetrofitClient.getApiService().getCompanies();

        call.enqueue(new Callback<List<Company>>() {
            @Override
            public void onResponse(Call<List<Company>> call, Response<List<Company>> response) {
                Log.d("connection test:", response.body().toString());
                Adapter.addAll(response.body());
            }

            @Override
            public void onFailure(Call<List<Company>> call, Throwable t) {
                Log.d("connection test:", "failed");
                t.printStackTrace();
            }
        });
    }
}
