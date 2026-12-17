package com.example.myapplication1;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Penyimpanan akun sederhana memakai SharedPreferences.
 * Catatan: password disimpan apa adanya, cukup untuk latihan, bukan untuk aplikasi produksi.
 */
public final class UserStore {

    private static final String PREF_NAME = "users";
    private static final String KEY_PREFIX = "user_";

    private final SharedPreferences prefs;

    public UserStore(Context context) {
        prefs = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public boolean isRegistered(String username) {
        return prefs.contains(KEY_PREFIX + username);
    }

    public void register(String username, String password) {
        prefs.edit().putString(KEY_PREFIX + username, password).commit();
    }

    public boolean checkLogin(String username, String password) {
        String saved = prefs.getString(KEY_PREFIX + username, null);
        return saved != null && saved.equals(password);
    }
}
