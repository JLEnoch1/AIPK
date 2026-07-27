package defpackage;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class nv0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f24659a = new Object();

    public static void a() {
        synchronized (f24659a) {
        }
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.d("FileDownloadUtils", "paramString---->null");
            return "";
        }
        Log.d("FileDownloadUtils", "paramString:" + str);
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf <= -1) {
            Log.d("FileDownloadUtils", "i <= -1");
            return "";
        }
        String strSubstring = str.substring(iLastIndexOf + 1);
        Log.d("FileDownloadUtils", "paramString.substring(i + 1)------>" + strSubstring);
        return strSubstring;
    }
}
