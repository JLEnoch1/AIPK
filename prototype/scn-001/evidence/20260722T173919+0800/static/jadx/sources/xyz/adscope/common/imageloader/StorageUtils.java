package xyz.adscope.common.imageloader;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class StorageUtils {
    public static File getCacheDirectory(Context context) {
        if (context == null) {
            return null;
        }
        try {
            File externalCacheDir = ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) ? context.getExternalCacheDir() : null;
            return externalCacheDir == null ? context.getCacheDir() : externalCacheDir;
        } catch (Throwable unused) {
            return context.getCacheDir();
        }
    }

    public static File getFilesCacheDirectory(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return new File(context.getFilesDir(), str);
        } catch (Throwable unused) {
            return new File(context.getFilesDir(), str);
        }
    }

    public static File getFilesDirectory(Context context) {
        if (context == null) {
            return null;
        }
        try {
            File externalFilesDir = ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) ? context.getExternalFilesDir(null) : null;
            return externalFilesDir == null ? context.getFilesDir() : externalFilesDir;
        } catch (Throwable unused) {
            return context.getFilesDir();
        }
    }
}
