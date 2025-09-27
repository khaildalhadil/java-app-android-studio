package com.example.usermanagement;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Currency;

public class Db extends SQLiteOpenHelper {


    public Db(@Nullable Context context) {
        super(context, "UserLastOne", null, 2);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE UserLastOne (id INTEGER PRIMARY KEY, name text, description text, img int, ginder text)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS UserLastOne");

        this.onCreate(db);
    }

    public Long CreatUser(User user) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("name", user.name);
        values.put("description", user.desc);
        values.put("img", user.img);
        values.put("ginder", user.ginder);

        Long status = db.insert("UserLastOne", null, values);

        db.close();

        return status;
    }

    public ArrayList<User> AllUser() {

        ArrayList<User> users = new ArrayList<User>();
        SQLiteDatabase db = this.getWritableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM UserLastOne", null);

        while(cursor.moveToNext()) {

            String name = cursor.getString(1);
            String desc = cursor.getString(2);
            int img = cursor.getInt(3);
            String ginder = cursor.getString(4);

            User user = new User(name, desc, img, ginder);

            users.add(user);

        }

        return users;
    }

}
