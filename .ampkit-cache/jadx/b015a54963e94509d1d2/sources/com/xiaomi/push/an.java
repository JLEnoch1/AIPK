package com.xiaomi.push;

import com.xiaomi.push.al;

/* JADX INFO: loaded from: classes5.dex */
class an implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ al.b f19275a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ al f260a;

    an(al alVar, al.b bVar) {
        this.f260a = alVar;
        this.f19275a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f260a.a(this.f19275a);
    }
}
