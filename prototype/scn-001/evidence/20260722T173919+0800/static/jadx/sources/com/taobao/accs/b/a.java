package com.taobao.accs.b;

import com.taobao.accs.utl.ALog;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f17910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ClassLoader f17911b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17912c = false;

    public static synchronized a a() {
        if (f17910a == null) {
            f17910a = new a();
        }
        return f17910a;
    }

    public synchronized ClassLoader b() {
        if (this.f17911b == null) {
            ALog.d("ACCSClassLoader", "getClassLoader", new Object[0]);
            this.f17911b = a.class.getClassLoader();
        }
        return this.f17911b;
    }
}
