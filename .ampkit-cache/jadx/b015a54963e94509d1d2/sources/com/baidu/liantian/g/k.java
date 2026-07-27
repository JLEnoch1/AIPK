package com.baidu.liantian.g;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.baidu.liantian.jni.Asc;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static String a(Context context, String str) {
        String strE;
        try {
            try {
                strE = Settings.System.getString(context.getContentResolver(), "bd_setting_i");
            } catch (Throwable unused) {
                e.a();
                strE = "";
            }
            if (TextUtils.isEmpty(strE)) {
                strE = h.e(context);
            }
            return TextUtils.isEmpty(str) ? Asc.fai(strE, e.g(context)[0], context.getPackageName()) : Asc.fai(strE, str, context.getPackageName());
        } catch (Throwable unused2) {
            e.a();
            return "";
        }
    }
}
