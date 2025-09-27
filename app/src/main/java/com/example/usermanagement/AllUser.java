package com.example.usermanagement;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class AllUser extends Fragment {

    ListView listView;
    ArrayList<User> users;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {




        View view = inflater.inflate( R.layout.fragment_all_user, container, false);

        listView = view.findViewById(R.id.listView);

        users = new ArrayList<User>();
        Db db = new Db(getContext());

        users = db.AllUser();

        TextView text = view.findViewById(R.id.text);
        if (users.size() <= 0) {
            text.setText("There No User Register Yet To Add User Click The Icon Below ...");
        } else {
            text.setText("");
            text.setVisibility(View.GONE);
            MyAdapter adapter = new MyAdapter(getContext(), users);
            listView.setAdapter(adapter);
        }



        return view;
    }
}