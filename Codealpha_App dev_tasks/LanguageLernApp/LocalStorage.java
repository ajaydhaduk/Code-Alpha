package com.example.languageapp.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.languageapp.models.UserProgress;
import com.google.gson.Gson;

public class LocalStorage {

    private static final String PREF_NAME = "language_app_prefs";
    private static final String KEY_PROGRESS = "user_progress";

    private SharedPreferences prefs;
    private Gson gson;

    public LocalStorage(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void saveProgress(UserProgress progress) {
        String json = gson.toJson(progress);
        prefs.edit().putString(KEY_PROGRESS, json).apply();
    }

    public UserProgress loadProgress() {
        String json = prefs.getString(KEY_PROGRESS, null);
        if (json == null) {
            return new UserProgress(0, 0, 0);
        }
        return gson.fromJson(json, UserProgress.class);
    }
}
