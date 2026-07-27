package com.netease.nimlib.v2.h;

import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.v2.a.e;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.netease.nimlib.v2.a.c.b.a<e> f17258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LoginInfo f17259b;

    public a(com.netease.nimlib.v2.a.c.b.a<e> aVar, LoginInfo loginInfo) {
        this.f17258a = aVar;
        this.f17259b = loginInfo;
    }

    public com.netease.nimlib.v2.a.c.b.a<e> a() {
        return this.f17258a;
    }

    public boolean b() {
        LoginInfo loginInfo = this.f17259b;
        return loginInfo != null && loginInfo.valid();
    }
}
