package com.netease.nimlib.sdk.util;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.netease.nimlib.log.c.b.a;

/* JADX INFO: loaded from: classes4.dex */
public class UriUtils {
    private static final String TAG = "UriUtils";

    private UriUtils() {
    }

    public static Bitmap generateVideoThumbnail(Context context, Uri uri, int i, int i2) {
        StringBuilder sb;
        Bitmap frameAtTime = null;
        if (context == null || uri == null) {
            return null;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(context, uri);
            frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L, 2);
            if (frameAtTime != null) {
                frameAtTime = Bitmap.createScaledBitmap(frameAtTime, i, i2, true);
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Throwable th) {
                th = th;
                sb = new StringBuilder();
                sb.append("MediaMetadataRetriever release error:");
                sb.append(th);
                a.d(TAG, sb.toString(), th);
            }
        } catch (Throwable th2) {
            try {
                a.d(TAG, "generateVideoThumbnail error:" + th2, th2);
                try {
                    mediaMetadataRetriever.release();
                } catch (Throwable th3) {
                    th = th3;
                    sb = new StringBuilder();
                    sb.append("MediaMetadataRetriever release error:");
                    sb.append(th);
                    a.d(TAG, sb.toString(), th);
                }
            } catch (Throwable th4) {
                try {
                    mediaMetadataRetriever.release();
                } catch (Throwable th5) {
                    a.d(TAG, "MediaMetadataRetriever release error:" + th5, th5);
                }
                throw th4;
            }
        }
        return frameAtTime;
    }

    public static String getFileExtensionFromUri(Context context, Uri uri) {
        String path;
        if (context == null || uri == null) {
            return "";
        }
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri));
        if (extensionFromMimeType == null && (path = uri.getPath()) != null) {
            extensionFromMimeType = MimeTypeMap.getFileExtensionFromUrl(path);
        }
        return TextUtils.isEmpty(extensionFromMimeType) ? "" : extensionFromMimeType;
    }

    public static String getFileNameFromUri(Context context, Uri uri) {
        Cursor cursorQuery;
        String string = null;
        if (context == null || uri == null) {
            return null;
        }
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        a.d(TAG, "getFileNameFromUri error:" + th, th);
                        if (cursorQuery != null) {
                        }
                        return string;
                    } finally {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
        return string;
    }

    public static long getFileSizeFromUri(Context context, Uri uri) {
        if (context != null && uri != null) {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            j = cursorQuery.moveToFirst() ? cursorQuery.getLong(cursorQuery.getColumnIndex("_size")) : 0L;
            cursorQuery.close();
        }
        return j;
    }

    public static boolean isContentUri(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return "content".equals(Uri.parse(str).getScheme());
        } catch (Throwable th) {
            a.d(TAG, "Content URI not valid", th);
            return false;
        }
    }

    public static boolean isFileExists(Context context, Uri uri) {
        if (context != null && uri != null) {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return true;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        return false;
    }

    public static boolean isFileOrContentUri(String str) {
        boolean zEquals;
        boolean zEquals2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            zEquals = "file".equals(uri.getScheme());
            try {
                zEquals2 = "content".equals(uri.getScheme());
            } catch (Throwable th) {
                th = th;
                a.d(TAG, "Content URI not valid", th);
                zEquals2 = false;
            }
        } catch (Throwable th2) {
            th = th2;
            zEquals = false;
        }
        return zEquals || zEquals2;
    }

    public static boolean isFileUri(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return "file".equals(Uri.parse(str).getScheme());
        } catch (Throwable th) {
            a.d(TAG, "File URI not valid", th);
            return false;
        }
    }

    public static Uri string2Uri(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Uri.parse(str);
        } catch (Throwable th) {
            a.d(TAG, "stringToUri failed，uriString = " + str, th);
            return null;
        }
    }

    public static boolean isContentUri(Uri uri) {
        if (uri == null) {
            return false;
        }
        return "content".equals(uri.getScheme());
    }

    public static boolean isFileUri(Uri uri) {
        if (uri == null) {
            return false;
        }
        return "file".equals(uri.getScheme());
    }

    public static boolean isFileOrContentUri(Uri uri) {
        if (uri == null) {
            return false;
        }
        return "file".equals(uri.getScheme()) || "content".equals(uri.getScheme());
    }
}
