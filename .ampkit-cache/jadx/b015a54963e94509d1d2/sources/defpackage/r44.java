package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import com.taobao.accs.common.Constants;
import java.net.MalformedURLException;
import java.net.URL;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class r44 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Uri f25803a = Uri.withAppendedPath(ContactsContract.AUTHORITY_URI, "display_photo");

    @Nullable
    public static String a(ContentResolver contentResolver, Uri uri) throws Throwable {
        int columnIndex;
        Cursor cursor = null;
        string = null;
        string = null;
        String string = null;
        if (!h(uri)) {
            if (i(uri)) {
                return uri.getPath();
            }
            return null;
        }
        try {
            Cursor cursorQuery = contentResolver.query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_data")) != -1) {
                        string = cursorQuery.getString(columnIndex);
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery == null) {
                return string;
            }
            cursorQuery.close();
            return string;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Nullable
    public static String b(@Nullable Uri uri) {
        if (uri == null) {
            return null;
        }
        return uri.getScheme();
    }

    public static Uri c(int i) {
        return new Uri.Builder().scheme(Constants.SEND_TYPE_RES).path(String.valueOf(i)).build();
    }

    public static boolean d(@Nullable Uri uri) {
        return "data".equals(b(uri));
    }

    public static boolean e(@Nullable Uri uri) {
        return "asset".equals(b(uri));
    }

    public static boolean f(Uri uri) {
        String string = uri.toString();
        return string.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) || string.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString());
    }

    public static boolean g(Uri uri) {
        return h(uri) && "com.android.contacts".equals(uri.getAuthority()) && !uri.getPath().startsWith(f25803a.getPath());
    }

    public static boolean h(@Nullable Uri uri) {
        return "content".equals(b(uri));
    }

    public static boolean i(@Nullable Uri uri) {
        return "file".equals(b(uri));
    }

    public static boolean j(@Nullable Uri uri) {
        return Constants.SEND_TYPE_RES.equals(b(uri));
    }

    public static boolean k(@Nullable Uri uri) {
        String strB = b(uri);
        return "https".equals(strB) || "http".equals(strB);
    }

    public static boolean l(@Nullable Uri uri) {
        return "android.resource".equals(b(uri));
    }

    @Nullable
    public static URL m(@Nullable Uri uri) {
        if (uri == null) {
            return null;
        }
        try {
            return new URL(uri.toString());
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }
}
