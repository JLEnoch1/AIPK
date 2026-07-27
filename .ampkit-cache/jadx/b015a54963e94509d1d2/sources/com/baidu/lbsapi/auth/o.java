package com.baidu.lbsapi.auth;

import com.baidu.lbsapi.auth.g;

/* JADX INFO: loaded from: classes.dex */
class o implements g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f3844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LBSAuthManager f3845b;

    o(LBSAuthManager lBSAuthManager, String str) {
        this.f3845b = lBSAuthManager;
        this.f3844a = str;
    }

    @Override // com.baidu.lbsapi.auth.g.a
    public void a(String str) {
        this.f3845b.a(str, this.f3844a);
    }
}
