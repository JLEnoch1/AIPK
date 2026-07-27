package com.baidu.mshield.b.d;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f5532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f5533b;

    public a(Context context, Handler handler) {
        try {
            this.f5533b = context;
            this.f5532a = new b(context, handler);
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
        }
    }

    public String a() {
        return this.f5532a.a();
    }

    public String a(String str, byte[] bArr) throws Throwable {
        if (str != null) {
            return !com.baidu.mshield.b.e.a.d(this.f5533b) ? "" : this.f5532a.a(str, bArr);
        }
        throw new IllegalArgumentException("postToServerForm request null");
    }
}
