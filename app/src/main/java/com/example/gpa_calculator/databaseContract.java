package com.example.gpa_calculator;

import android.provider.BaseColumns;
public final class databaseContract {
    private databaseContract(){}
    // Users table
    public static class users implements BaseColumns{
        public static final String TABLE_NAME = "users";
        public static final String COL_USERNAME = "username";
        public static final String COL_EMAIL = "email";
        public static final String COL_PASSWORD = "password";
    }
}
