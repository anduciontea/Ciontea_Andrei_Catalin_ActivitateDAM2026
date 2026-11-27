package com.example.lab9;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class TempAdapter extends BaseAdapter {
    private Context ctx;
    private int resourceId;
    private List<Temperature> tempList = null;

    public TempAdapter(Context ctx, int resourceId, List<Temperature> tempList) {
        this.ctx = ctx;
        this.resourceId = resourceId;
        this.tempList = tempList;
    }

    @Override
    public int getCount() {
        return tempList.size();
    }

    @Override
    public Object getItem(int position) {
        return tempList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(ctx);
        View v = inflater.inflate(resourceId, parent, false);

        TextView dayDisplay = v.findViewById(R.id.dayTextView);
        TextView minimum = v.findViewById(R.id.minimumValue);
        TextView maximum = v.findViewById(R.id.maximumValue);

        Temperature temp = (Temperature) getItem(position);

        if (temp != null) {
            dayDisplay.setText(String.format("%s%d", ctx.getString(R.string.day), temp.getDay()));
            minimum.setText(String.valueOf(temp.getMinimum()));
            maximum.setText(String.valueOf(temp.getMaximum()));
        }

        return v;
    }
}
