package com.example.usermanagement;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class MyAdapter extends BaseAdapter {

    Context c;
    ArrayList<User> users;

    public MyAdapter(Context context, ArrayList<User> users) {
        this.c = context;
        this.users = users;
    }

    @Override
    public int getCount() {
        return users.size();
    }

    @Override
    public Object getItem(int position) {
        return users.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        LayoutInflater inflater = LayoutInflater.from(c);
        View view = inflater.inflate(R.layout.list_layout, parent, false);

        ImageView img = view.findViewById(R.id.img);
        img.setImageResource(users.get(position).img);

        TextView header = view.findViewById(R.id.header);
        header.setText(users.get(position).name);

        TextView desc = view.findViewById(R.id.desc);
        desc.setText(users.get(position).desc);

        return view;
    }
}
