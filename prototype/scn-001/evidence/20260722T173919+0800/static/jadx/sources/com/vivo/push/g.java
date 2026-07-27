package com.vivo.push;

import com.vivo.push.e;

/* JADX INFO: loaded from: classes5.dex */
final class g implements IPushActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e.a f19093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ e f19094b;

    g(e eVar, e.a aVar) {
        this.f19094b = eVar;
        this.f19093a = aVar;
    }

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i) {
        if (i != 0) {
            this.f19094b.k = null;
            this.f19094b.j.b("APP_TOKEN");
            return;
        }
        Object[] objArrB = this.f19093a.b();
        if (objArrB == null || objArrB.length == 0) {
            com.vivo.push.util.p.a("PushClientManager", "bind app result is null");
        } else {
            this.f19094b.a((String) this.f19093a.b()[0]);
        }
    }
}
