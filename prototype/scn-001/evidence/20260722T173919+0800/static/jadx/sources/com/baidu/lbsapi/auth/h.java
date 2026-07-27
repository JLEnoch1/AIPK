package com.baidu.lbsapi.auth;

/* JADX INFO: loaded from: classes.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f3830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f3831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f3832c;
    final /* synthetic */ String d;
    final /* synthetic */ g e;

    h(g gVar, String str, int i, String str2, String str3) {
        this.e = gVar;
        this.f3830a = str;
        this.f3831b = i;
        this.f3832c = str2;
        this.d = str3;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        g gVar = this.e;
        gVar.a(gVar.f3828b, this.f3830a, this.f3831b, this.f3832c, this.d);
    }
}
