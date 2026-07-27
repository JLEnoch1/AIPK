package com.netease.nimlib.i;

import com.netease.nimlib.sdk.v2.V2NIMErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<l> f15181a = new ThreadLocal<>();

    public static final void a(l lVar) {
        f15181a.set(lVar);
    }

    protected l b() {
        return f15181a.get();
    }

    public static final void a() {
        f15181a.remove();
    }

    protected boolean a(String str, String str2) {
        if (!com.netease.nimlib.c.n()) {
            return false;
        }
        com.netease.nimlib.log.c.b.a.f("ServiceRemoteImpl", String.format("%s %s in V2", str, str2));
        b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_MISUSE).o();
        return true;
    }

    protected boolean a(int i, String str) {
        b().a(i, str).o();
        return true;
    }

    protected boolean a(l lVar, int i, String str) {
        lVar.a(i, str).o();
        return true;
    }

    protected boolean a(V2NIMErrorCode v2NIMErrorCode) {
        b().a(v2NIMErrorCode).o();
        return true;
    }

    protected boolean a(Object obj) {
        b().a(200).a(obj).o();
        return true;
    }

    protected boolean a(l lVar, Object obj) {
        lVar.a(200).a(obj).o();
        return true;
    }
}
