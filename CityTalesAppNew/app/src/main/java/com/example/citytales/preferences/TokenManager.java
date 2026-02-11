//package com.example.citytales.preferences;
//
//import android.content.Context;
//import android.content.SharedPreferences;
//
//public class TokenManager {
//
//    private static final String PREF_NAME = "citytales_prefs";
//    private static final String KEY_TOKEN = "jwt_token";
//
//    public static void saveToken(Context context, String token) {
//        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
//        sp.edit().putString(KEY_TOKEN, token).apply();
//    }
//
//    public static String getToken(Context context) {
//        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
//        return sp.getString(KEY_TOKEN, null);
//    }
//
//    public static void clearToken(Context context) {
//        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
//        sp.edit().remove(KEY_TOKEN).apply();
//    }
//}

package com.example.citytales.preferences;

import android.content.Context;
import android.content.SharedPreferences;

public class TokenManager {

    private static final String PREF_NAME = "citytales_prefs";
    private static final String KEY_TOKEN = "jwt_token";

    public static void saveToken(Context ctx, String token) {
        ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .edit()
                .putString(KEY_TOKEN, token)
                .apply();
    }

    public static String getToken(Context ctx) {
        return ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .getString(KEY_TOKEN, null);
    }

    public static void clearToken(Context ctx) {
        ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .edit()
                .remove(KEY_TOKEN)
                .apply();
    }
}
