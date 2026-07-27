package com.netease.nimlib.biz;

import com.netease.nimlib.sdk.auth.LoginInfo;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LoginInfo f14424a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14425b = false;

    public boolean a() {
        return this.f14425b;
    }

    public LoginInfo b() {
        return this.f14424a;
    }

    public void a(boolean z) {
        this.f14425b = z;
    }

    public void a(LoginInfo loginInfo) {
        this.f14424a = loginInfo;
    }
}
