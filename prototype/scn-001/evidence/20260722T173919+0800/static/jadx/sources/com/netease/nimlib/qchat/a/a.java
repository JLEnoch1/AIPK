package com.netease.nimlib.qchat.a;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f16180c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f16182b;

    public static a a() {
        return f16180c;
    }

    public boolean b() {
        b bVar = this.f16182b;
        return bVar != null && bVar.e();
    }

    public synchronized void c() {
        b bVar = this.f16182b;
        if (bVar != null) {
            bVar.i();
            this.f16182b = null;
        }
    }

    public b d() {
        b bVar = this.f16182b;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalStateException("QChatMessageDatabase is not opened. Please login qchat first!");
    }

    public String e() {
        return this.f16181a;
    }

    public synchronized boolean a(Context context, String str) {
        b bVar;
        this.f16181a = str;
        try {
            bVar = this.f16182b;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("db", "open msg database error", th);
        }
        if (bVar == null || !bVar.e()) {
            this.f16182b = new b(context, str, "", false);
        }
        return b();
    }
}
