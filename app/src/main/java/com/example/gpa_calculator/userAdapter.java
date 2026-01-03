package com.example.gpa_calculator;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class userAdapter {
    private databaseHelper helper;

    public userAdapter(Context context) {
        helper = new databaseHelper(context);
    }

    public long addUser(String username, String password, String email) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(databaseContract.users.COL_USERNAME, username);
        values.put(databaseContract.users.COL_EMAIL, email);
        values.put(databaseContract.users.COL_PASSWORD, password);
        return db.insert(databaseContract.users.TABLE_NAME, null, values);
    }

    public boolean validateUser(String username,String password){
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.query(
                databaseContract.users.TABLE_NAME,        // table name
                null,                                     // columns (null = all)
                databaseContract.users.COL_USERNAME + "=? AND " + databaseContract.users.COL_PASSWORD + "=?", // WHERE clause
                new String[]{username, password},                   // WHERE arguments
                null, null, null
        );
        boolean isValid = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return isValid;
    }

    public boolean userAlreadyExists(String username) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.query(
                databaseContract.users.TABLE_NAME,        // table name
                null,                                     // columns (null = all)
                databaseContract.users.COL_USERNAME + "=?", // WHERE clause
                new String[]{username},                   // WHERE arguments
                null, null, null
        );
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }
    // Check if email exists
    public boolean emailExists(String email){
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.query(
                databaseContract.users.TABLE_NAME,
                null,
                databaseContract.users.COL_EMAIL + "=?",
                new String[]{email},
                null, null, null
        );
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }
    //Update password
    public void updatePassword(String email, String newPassword){
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(databaseContract.users.COL_PASSWORD, newPassword);
        db.update(
                databaseContract.users.TABLE_NAME,
                values,
                databaseContract.users.COL_EMAIL + "=?",
                new String[]{email}
        );
        db.close();
    }

}
