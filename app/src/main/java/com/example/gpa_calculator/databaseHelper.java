package com.example.gpa_calculator;

import static java.sql.Types.NULL;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.Context;
public class databaseHelper extends SQLiteOpenHelper {
        private static final String dbName = "AridGPA_Calculator.db";
        private static final int dbVersion = 4;

        public databaseHelper(Context context){
            super(context, dbName, null, dbVersion);
        }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String Create_Users_Table = "CREATE TABLE " + databaseContract.users.TABLE_NAME + "(" +
                databaseContract.users._ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                databaseContract.users.COL_USERNAME + " TEXT NOT NULL, " +
                databaseContract.users.COL_PASSWORD + " TEXT NOT NULL, " +
                databaseContract.users.COL_EMAIL + " TEXT" + ")";
        db.execSQL(Create_Users_Table);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 4) {
            db.execSQL("ALTER TABLE " + databaseContract.users.TABLE_NAME +
                    " ADD COLUMN " + databaseContract.users.COL_EMAIL + " TEXT");
        }
    }
}
