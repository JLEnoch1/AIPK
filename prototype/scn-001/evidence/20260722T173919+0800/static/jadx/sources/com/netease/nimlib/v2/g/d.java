package com.netease.nimlib.v2.g;

import com.netease.nimlib.sdk.v2.V2NIMErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<com.netease.nimlib.i.a> f17226a = new ThreadLocal<>();

    public static final void a(com.netease.nimlib.i.a aVar) {
        f17226a.set(aVar);
    }

    public static final void d() {
        f17226a.remove();
    }

    protected com.netease.nimlib.i.a e() {
        return f17226a.get();
    }

    protected boolean a(int i, String str) {
        e().a(i, str).o();
        return true;
    }

    protected boolean a(V2NIMErrorCode v2NIMErrorCode) {
        e().a(v2NIMErrorCode).o();
        return true;
    }

    protected boolean a(f fVar, int i, String str) {
        fVar.a(i, str).o();
        return true;
    }

    protected boolean a(f fVar, Object obj) {
        fVar.a(200).a(obj).o();
        return true;
    }
}
