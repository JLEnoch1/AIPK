package com.bytedance.sdk.component.tl.xt.xt;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.tl.j.m;
import com.bytedance.sdk.component.tl.j.up;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static boolean cw(up upVar) {
        m mVarXt = upVar.xt();
        return (mVarXt == null || TextUtils.isEmpty(mVarXt.r())) ? false : true;
    }

    public static long j(int i, Context context, up upVar) {
        return xt(i, context, upVar);
    }

    public static boolean m(up upVar) {
        m mVarXt = upVar.xt();
        return (mVarXt == null || TextUtils.isEmpty(mVarXt.m())) ? false : true;
    }

    public static boolean r(up upVar) {
        m mVarXt = upVar.xt();
        return (mVarXt == null || TextUtils.isEmpty(mVarXt.up())) ? false : true;
    }

    public static boolean up(up upVar) {
        m mVarXt = upVar.xt();
        return (mVarXt == null || TextUtils.isEmpty(mVarXt.cw())) ? false : true;
    }

    private static long xt(int i, Context context, up upVar) {
        if (context == null) {
            return i;
        }
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = runtime.freeMemory() / 1048576;
        long jMaxMemory = (runtime.maxMemory() / 1048576) - (runtime.totalMemory() / 1048576);
        if (jMaxMemory <= 0) {
            if (jFreeMemory <= 2) {
                return 1L;
            }
            return jFreeMemory <= 10 ? Math.min(i, 10) : Math.min((jFreeMemory / 2) * 10, i);
        }
        long j = ((jFreeMemory + jMaxMemory) - 10) / 2;
        if (j <= 2) {
            return 1L;
        }
        return j <= 10 ? Math.min(i, 10) : Math.min(j * 10, i);
    }

    public static boolean j(up upVar) {
        m mVarXt = upVar.xt();
        return (mVarXt == null || TextUtils.isEmpty(mVarXt.j())) ? false : true;
    }

    public static boolean xt(up upVar) {
        m mVarXt = upVar.xt();
        return (mVarXt == null || TextUtils.isEmpty(mVarXt.xt())) ? false : true;
    }
}
