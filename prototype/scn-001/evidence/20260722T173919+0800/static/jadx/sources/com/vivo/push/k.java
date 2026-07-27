package com.vivo.push;

import com.vivo.push.e;

/* JADX INFO: loaded from: classes5.dex */
final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f19102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ e f19103b;

    k(e eVar, String str) {
        this.f19103b = eVar;
        this.f19102a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e.a aVarD = this.f19103b.d(this.f19102a);
        if (aVarD != null) {
            aVarD.a(1003, new Object[0]);
        }
    }
}
