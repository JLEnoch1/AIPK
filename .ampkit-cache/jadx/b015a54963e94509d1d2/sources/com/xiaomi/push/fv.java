package com.xiaomi.push;

/* JADX INFO: loaded from: classes5.dex */
class fv implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fs f19499a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f558a;

    fv(fs fsVar, String str) {
        this.f19499a = fsVar;
        this.f558a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        cs.a().a(this.f558a, true);
    }
}
