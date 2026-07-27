package com.umeng.commonsdk.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f18681b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f18682a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f18683c;

    private b(Context context) {
        this.f18682a = context;
        this.f18683c = new c(context);
    }

    public static synchronized b a(Context context) {
        if (f18681b == null) {
            f18681b = new b(context.getApplicationContext());
        }
        return f18681b;
    }

    public c a() {
        return this.f18683c;
    }
}
