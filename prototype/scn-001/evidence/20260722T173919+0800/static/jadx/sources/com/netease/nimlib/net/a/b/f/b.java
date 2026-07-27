package com.netease.nimlib.net.a.b.f;

import com.netease.nimlib.net.a.b.a.e;

/* JADX INFO: loaded from: classes4.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15745a = com.netease.nimlib.net.a.b.e.b.a(b.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f15746b;

    public b(e eVar, com.netease.nimlib.net.a.b.c.b bVar) {
        if (eVar == null) {
            return;
        }
        this.f15746b = eVar;
        eVar.a(bVar);
    }

    public void b() {
        com.netease.nimlib.log.c.b.a.c(f15745a, "uploading is canceling");
        e eVar = this.f15746b;
        if (eVar != null) {
            eVar.a();
        }
    }

    public boolean c() {
        e eVar = this.f15746b;
        if (eVar == null) {
            return false;
        }
        return eVar.b();
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        this.f15746b.c();
    }
}
