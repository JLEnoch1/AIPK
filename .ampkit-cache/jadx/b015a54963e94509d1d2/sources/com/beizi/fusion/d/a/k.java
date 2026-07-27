package com.beizi.fusion.d.a;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f7255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class f7256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f7257c;
    private Method d;

    public k(Context context) {
        this.f7255a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.f7256b = cls;
            this.f7257c = cls.newInstance();
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            this.d = this.f7256b.getMethod("getOAID", Context.class);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private String a(Context context, Method method) {
        Object obj = this.f7257c;
        if (obj != null && method != null) {
            try {
                return (String) method.invoke(obj, context);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public String a() {
        return a(this.f7255a, this.d);
    }
}
