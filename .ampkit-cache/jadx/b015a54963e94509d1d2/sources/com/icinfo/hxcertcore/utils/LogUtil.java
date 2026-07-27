package com.icinfo.hxcertcore.utils;

import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes4.dex */
public class LogUtil {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static LogUtil f12960b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12961a;

    public LogUtil(String str) {
        this.f12961a = str;
    }

    public static void a(int i, Object obj) {
        String str;
        if (f12960b == null) {
            f12960b = new LogUtil("@tool@");
        }
        LogUtil logUtil = f12960b;
        logUtil.getClass();
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace == null) {
            str = null;
        } else {
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (!stackTraceElement.isNativeMethod() && !stackTraceElement.getClassName().equals(Thread.class.getName()) && !stackTraceElement.getClassName().equals(logUtil.getClass().getName())) {
                    str = logUtil.f12961a + "[ " + Thread.currentThread().getName() + ": " + stackTraceElement.getFileName() + Constants.COLON_SEPARATOR + stackTraceElement.getLineNumber() + " " + stackTraceElement.getMethodName() + " ]";
                    break;
                }
            }
            str = null;
        }
        if (str != null) {
            obj = str + " - " + obj;
        }
        if (i == 2) {
            Log.v("HXCERTCORELOG", obj.toString());
            return;
        }
        if (i == 3) {
            Log.d("HXCERTCORELOG", obj.toString());
            return;
        }
        if (i == 4) {
            Log.i("HXCERTCORELOG", obj.toString());
        } else if (i == 5) {
            Log.w("HXCERTCORELOG", obj.toString());
        } else {
            if (i != 6) {
                return;
            }
            Log.e("HXCERTCORELOG", obj.toString());
        }
    }
}
