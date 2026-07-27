package com.taobao.accs.net;

/* JADX INFO: loaded from: classes5.dex */
class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f18028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w f18029b;

    z(w wVar, String str) {
        this.f18029b = wVar;
        this.f18028a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f18028a;
        if (str != null && str.equals(this.f18029b.N) && this.f18029b.s == 2) {
            this.f18029b.J = false;
            this.f18029b.L = true;
            this.f18029b.q();
            this.f18029b.H.setCloseReason("conn timeout");
        }
    }
}
