package com.netease.nimlib.v2.q.c;

import com.netease.nimlib.v2.q.a.d;

/* JADX INFO: loaded from: classes4.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f17558a;

    public b(d dVar, com.netease.nimlib.net.a.b.c.b bVar) {
        if (dVar == null) {
            return;
        }
        this.f17558a = dVar;
        dVar.a(bVar);
    }

    public void b() {
        com.netease.nimlib.log.c.b.a.c("V2UploadTask", "uploading is canceling");
        d dVar = this.f17558a;
        if (dVar != null) {
            dVar.a();
        }
    }

    public boolean c() {
        d dVar = this.f17558a;
        if (dVar == null) {
            return false;
        }
        return dVar.b();
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        this.f17558a.c();
    }
}
