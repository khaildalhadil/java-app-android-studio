package com.example.usermanagement;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;


public class CreateUser extends Fragment {

    String ginder;
    Button saveBtn;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_create_user, container, false);

        EditText name = view.findViewById(R.id.name);
        EditText about = view.findViewById(R.id.about);
        RadioGroup radioGroup = view.findViewById(R.id.group);


        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {

                RadioButton radio = view.findViewById(checkedId);
                ginder = radio.getText().toString();

            }
        });


        saveBtn = view.findViewById(R.id.saveBtn);

        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (name.getText().toString().isEmpty()) {
                    Toast.makeText(getContext(), "Name is Required", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (about.getText().toString().isEmpty()) {
                    Toast.makeText(getContext(), "about is Required", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (ginder.isEmpty()) {
                    Toast.makeText(getContext(), "Name is Required", Toast.LENGTH_SHORT).show();
                    return;
                }

                int img;
                if (ginder.equals("Man")) {
                    img = R.drawable.a;
                } else {
                    img = R.drawable.b;
                }


                User user = new User(name.getText().toString(), about.getText().toString(), img, ginder);
                Db db = new Db(getContext());
                Long l = db.CreatUser(user);
                if (l == 1) {
                    Toast.makeText(getContext(), name.getText().toString() + "Created success", Toast.LENGTH_SHORT).show();
                }


            }
        });


        return view;

    }
}