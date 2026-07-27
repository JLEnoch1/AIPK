package com.example.flutter_official_webview.download;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.example.flutter_official_webview.download.b;
import defpackage.de2;
import defpackage.ow0;
import defpackage.v54;
import defpackage.xv0;

/* JADX INFO: loaded from: classes3.dex */
public class c {
    public static String a(@NonNull String str, @NonNull String str2, String str3) {
        if (str3 != null) {
            return str3;
        }
        return v54.f26991a.b(str) + "." + str2;
    }

    public static b b(@NonNull Context context, @NonNull String str, String str2, String str3, b.c cVar) {
        String strB = xv0.b(context, str);
        if (!TextUtils.isEmpty(strB)) {
            if (cVar != null) {
                cVar.onComplete(strB);
            }
            return null;
        }
        if (e(str, str3)) {
            String strD = d(str, str3);
            xv0.e(context, str, strD);
            if (cVar != null) {
                cVar.onComplete(strD);
            }
        } else {
            if (de2.g(context)) {
                return new b(context, str).j(str2, null).h(cVar).k(null).i("cai", a(str, str3, str2)).startService();
            }
            cVar.b("网络异常");
        }
        return null;
    }

    public static boolean c(@NonNull String str, @NonNull String str2) {
        return ow0.f("cai", v54.f26991a.b(str) + "." + str2);
    }

    public static String d(@NonNull String str, @NonNull String str2) {
        return ow0.d("cai", v54.f26991a.b(str) + "." + str2);
    }

    public static boolean e(@NonNull String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = ow0.c(str);
        }
        return c(str, str2);
    }
}
