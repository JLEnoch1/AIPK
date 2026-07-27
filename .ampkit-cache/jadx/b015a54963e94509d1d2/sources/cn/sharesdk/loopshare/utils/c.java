package cn.sharesdk.loopshare.utils;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static String a(Intent intent) {
        Uri data;
        String path = (intent == null || (data = intent.getData()) == null) ? null : data.getPath();
        if (path == null) {
            path = "";
        }
        return path.startsWith(HXBridgeUtil.SPLIT_MARK) ? path.substring(1, path.length()) : path;
    }

    public static boolean b(Intent intent) {
        if (intent == null) {
            return false;
        }
        return b(intent.getData());
    }

    public static String c(Uri uri) {
        String string = uri != null ? uri.toString() : null;
        return string == null ? "" : string;
    }

    public static boolean d(Uri uri) {
        if (uri == null) {
            return false;
        }
        String scheme = uri.getScheme();
        return ("http".equals(scheme) || "https".equals(scheme)) && !TextUtils.isEmpty(uri.getPath());
    }

    public static boolean e(Uri uri) {
        if (uri == null) {
            return false;
        }
        String scheme = uri.getScheme();
        String queryParameter = uri.getQueryParameter("params");
        String queryParameter2 = uri.getQueryParameter("data");
        if (TextUtils.isEmpty(scheme)) {
            return false;
        }
        return (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2)) ? false : true;
    }

    public static String c(Intent intent) {
        Uri data;
        if (intent == null || (data = intent.getData()) == null) {
            return null;
        }
        return data.getScheme();
    }

    public static boolean b(Uri uri) {
        return e(uri) || d(uri);
    }

    public static String a(Uri uri) {
        if (uri != null) {
            return uri.getPath();
        }
        return null;
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        return d(uri) || e(uri);
    }
}
