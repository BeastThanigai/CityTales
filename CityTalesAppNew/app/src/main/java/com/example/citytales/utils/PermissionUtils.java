package com.example.citytales.utils;

import android.app.Activity;
import android.content.pm.PackageManager;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class PermissionUtils {

    public static boolean hasPermission(Activity a, String permission) {
        return ContextCompat.checkSelfPermission(a, permission) == PackageManager.PERMISSION_GRANTED;
    }

    public static void request(Activity a, String permission, int code) {
        ActivityCompat.requestPermissions(a, new String[]{permission}, code);
    }
}
