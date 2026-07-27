package com.baidu.lbsapi.auth;

/* JADX INFO: loaded from: classes.dex */
class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f3824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f3825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f3826c;
    final /* synthetic */ String d;
    final /* synthetic */ e e;

    f(e eVar, String str, int i, String str2, String str3) {
        this.e = eVar;
        this.f3824a = str;
        this.f3825b = i;
        this.f3826c = str2;
        this.d = str3;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        b.a("postWithHttps start Thread id = " + String.valueOf(Thread.currentThread().getId()));
        this.e.a(new i(this.e.f3821a).a(this.e.f3822b, this.f3824a, this.f3825b, this.f3826c, this.d));
    }
}
