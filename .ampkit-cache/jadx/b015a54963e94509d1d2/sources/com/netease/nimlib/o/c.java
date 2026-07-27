package com.netease.nimlib.o;

import android.R;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.media.ThumbnailUtils;
import android.net.Uri;
import com.netease.nimlib.sdk.util.UriUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static int[] a(Context context, Uri uri) {
        if (context == null) {
            return new int[]{0, 0};
        }
        try {
            return a(context.getContentResolver().openInputStream(uri));
        } catch (FileNotFoundException e) {
            com.netease.nimlib.log.b.a("decodeBound error uri = " + uri, e);
            return new int[]{0, 0};
        }
    }

    public static int[] a(InputStream inputStream) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(inputStream, null, options);
        return new int[]{options.outWidth, options.outHeight};
    }

    public static int[] a(File file) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (FileNotFoundException e) {
            e = e;
        }
        try {
            int[] iArrA = a(fileInputStream);
            try {
                fileInputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            return iArrA;
        } catch (FileNotFoundException e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            e.printStackTrace();
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            return new int[]{0, 0};
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static void a(String str, String str2) {
        if (com.netease.nimlib.net.a.c.a.d(str2)) {
            return;
        }
        com.netease.nimlib.net.a.c.a.a(ThumbnailUtils.createVideoThumbnail(str, 1), str2, true);
    }

    public static void a(Uri uri, String str) {
        Context contextB;
        if (com.netease.nimlib.net.a.c.a.d(str) || (contextB = com.netease.nimlib.c.b()) == null) {
            return;
        }
        int dimensionPixelSize = contextB.getResources().getDimensionPixelSize(R.dimen.thumbnail_width);
        int dimensionPixelSize2 = contextB.getResources().getDimensionPixelSize(R.dimen.thumbnail_height);
        if (dimensionPixelSize == 0 || dimensionPixelSize2 == 0) {
            dimensionPixelSize = 512;
            dimensionPixelSize2 = 384;
        }
        com.netease.nimlib.net.a.c.a.a(UriUtils.generateVideoThumbnail(contextB, uri, dimensionPixelSize, dimensionPixelSize2), str, true);
    }
}
