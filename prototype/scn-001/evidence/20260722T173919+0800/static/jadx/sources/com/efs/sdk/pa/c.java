package com.efs.sdk.pa;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ea A[Catch: all -> 0x0105, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0026, B:8:0x002c, B:9:0x0034, B:11:0x003a, B:12:0x004e, B:14:0x0063, B:15:0x0068, B:35:0x00d6, B:36:0x00e4, B:38:0x00ea, B:39:0x00ed, B:34:0x00d3, B:17:0x006e, B:19:0x007e, B:21:0x0084, B:22:0x0091, B:24:0x00a1, B:26:0x00a7, B:27:0x00b4, B:29:0x00be, B:31:0x00c4), top: B:47:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void a(com.efs.sdk.pa.PAFactory r5, java.lang.String r6, java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.efs.sdk.pa.c.a(com.efs.sdk.pa.PAFactory, java.lang.String, java.lang.String):void");
    }

    private static String a(Context context) {
        Class<DeviceConfig> cls;
        Method method;
        if (context == null) {
            return null;
        }
        try {
            cls = DeviceConfig.class;
            String str = DeviceConfig.UNKNOW;
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            method = cls.getMethod("getSid", Context.class);
        } catch (NoSuchMethodException unused2) {
            method = null;
        }
        if (method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, context);
            if (objInvoke != null) {
                return objInvoke.toString();
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused3) {
            return null;
        }
    }
}
