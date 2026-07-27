package com.baidu.lbsapi.auth;

import com.baidu.lbsapi.auth.e;

/* JADX INFO: loaded from: classes.dex */
class n implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f3842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LBSAuthManager f3843b;

    n(LBSAuthManager lBSAuthManager, String str) {
        this.f3843b = lBSAuthManager;
        this.f3842a = str;
    }

    @Override // com.baidu.lbsapi.auth.e.a
    public void a(String str) {
        this.f3843b.a(str, this.f3842a);
    }
}
