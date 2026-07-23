package com.picxin.testauth.Utill;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;

import com.picxin.testauth.R;

public class SessionManager {

    private final SharedPreferences sharedPreferences;
    private final Context context;

    public SessionManager(Context context) {
        this.context = context;
        sharedPreferences = context.getSharedPreferences(
                context.getString(R.string.app_name),
                Context.MODE_PRIVATE
        );
    }

    public String getToken() {
        return sharedPreferences.getString(
                context.getString(R.string.token),
                null
        );
    }
}