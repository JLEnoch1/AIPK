package com.baidu.liantian.m;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f4002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Class<?> f4003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Method f4004c;
    Method d;
    Method e;

    final String a(Context context, Method method) {
        Object obj = this.f4002a;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception e) {
            Log.d("IdentifierManager", "invoke exception!", e);
            return null;
        }
    }
}
