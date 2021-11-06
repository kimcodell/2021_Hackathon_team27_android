package com.example.hackathon;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.example.hackathon.dto.CompanyDto;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

public class CompanyListAdapter_Home extends ArrayAdapter {

    private Context context;
    private List<CompanyDto> list;

    class ViewHolder {
        public TextView companyName;
        public TextView jobField;
        public TextView info;
        public TextView date;
    }

    public CompanyListAdapter_Home(Context context, List list) {
        super(context,0,list);
        this.context = context;
        this.list = list;
    }

    @Override
    public View getView(int position, View convertview, ViewGroup parent) {
        final ViewHolder viewHolder;
        if (convertview == null) {
            LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
            convertview = layoutInflater.inflate(R.layout.item_list_company, parent, false);
        }
        viewHolder = new ViewHolder();
        viewHolder.companyName = (TextView) convertview.findViewById(R.id.companyName);
        viewHolder.jobField = (TextView)convertview.findViewById(R.id.jobField);
        viewHolder.info = (TextView)convertview.findViewById(R.id.info);
        viewHolder.date = (TextView)convertview.findViewById(R.id.date);


        final CompanyDto data = list.get(position);
        viewHolder.companyName.setText(data.getName());
        viewHolder.jobField.setText(data.getLogoUrl());
        viewHolder.info.setText(data.getExplanation());
        viewHolder.date.setText(data.getHasVisit().toString());

        return convertview;

    }
}
