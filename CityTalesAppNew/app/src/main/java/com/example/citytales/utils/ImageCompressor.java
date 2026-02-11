package com.example.citytales.utils;

import android.content.Context;
import android.graphics.*;
import java.io.*;

public class ImageCompressor {

    public static File compress(Context ctx, File originalFile, int maxWidth, int quality) throws IOException {

        BitmapFactory.Options opts = new BitmapFactory.Options();
        opts.inJustDecodeBounds = false;
        Bitmap bitmap = BitmapFactory.decodeFile(originalFile.getAbsolutePath(), opts);

        int width = bitmap.getWidth();
        int height = bitmap.getHeight();

        float scale = 1f;
        if (width > maxWidth) {
            scale = (float) maxWidth / width;
        }

        int newWidth = Math.round(scale * width);
        int newHeight = Math.round(scale * height);

        Bitmap scaledBitmap = Bitmap.createScaledBitmap(bitmap, newWidth, newHeight, true);

        File compressed = new File(ctx.getCacheDir(), "compressed_" + System.currentTimeMillis() + ".jpg");
        FileOutputStream fos = new FileOutputStream(compressed);
        scaledBitmap.compress(Bitmap.CompressFormat.JPEG, quality, fos);
        fos.flush();
        fos.close();

        bitmap.recycle();
        scaledBitmap.recycle();

        return compressed;
    }
}
