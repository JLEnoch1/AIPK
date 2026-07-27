package com.vivo.push.d;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class ac implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f19050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ List f19051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ List f19052c;
    final /* synthetic */ String d;
    final /* synthetic */ aa e;

    ac(aa aaVar, int i, List list, List list2, String str) {
        this.e = aaVar;
        this.f19050a = i;
        this.f19051b = list;
        this.f19052c = list2;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        aa aaVar = this.e;
        ((z) aaVar).f19081b.onSetAlias(((com.vivo.push.l) aaVar).f19104a, this.f19050a, this.f19051b, this.f19052c, this.d);
    }
}
