package com.example.hackathon;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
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

import java.util.ArrayList;
import java.util.List;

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
        listViewData.add(new ListItemDetail_Home("네이버", "안드로이드", "판교에 위치, 견학 환영","20201/11/06"));

        companylist = (ListView) view.findViewById(R.id.companylist);
        Adapter = new CompanyListAdapter_Home(getContext(),listViewData);
        companylist.setAdapter(Adapter);
        companylist.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long l) {
                Intent intent = new Intent(getActivity(), Test.class);
                startActivity(intent);
            }
        });
        return view;
    }
}
