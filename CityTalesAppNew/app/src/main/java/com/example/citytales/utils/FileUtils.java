package com.example.citytales.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.OpenableColumns;

import java.io.*;

public class FileUtils {

    public static File uriToTempFile(Context context, Uri uri) throws IOException {
        String fileName = "temp_" + System.currentTimeMillis();

        // try to detect original extension
        try (Cursor cursor = context.getContentResolver().query(uri, null, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) {
                int idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
                if (idx >= 0) {
                    String original = cursor.getString(idx);
                    if (original.contains(".")) {
                        fileName = original;
                    }
                }
            }
        }

        File temp = new File(context.getCacheDir(), fileName);
        InputStream in = context.getContentResolver().openInputStream(uri);
        OutputStream out = new FileOutputStream(temp);

        byte[] buf = new byte[8192];
        int len;
        while ((len = in.read(buf)) > 0) {
            out.write(buf, 0, len);
        }

        in.close();
        out.close();

        return temp;
    }
}
