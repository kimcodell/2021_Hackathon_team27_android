package com.example.hackathon;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class CompanyListAdapter_Home extends ArrayAdapter {

    private Context context;
    private List list;

    class ViewHolder {
        public TextView companyName;
        public TextView jobField;
        public TextView info;
        public TextView date;
    }

    public CompanyListAdapter_Home(Context context, ArrayList list) {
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


        final ListItemDetail_Home data = (ListItemDetail_Home)list.get(position);
        viewHolder.companyName.setText(data.getCompanyName());
        viewHolder.jobField.setText(data.getJobField());
        viewHolder.info.setText(data.getInfo());
        viewHolder.date.setText(data.getDate());

        return convertview;

    }
}
