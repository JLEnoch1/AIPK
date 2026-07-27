package com.vivo.push.d;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class ab implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f19047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ List f19048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ List f19049c;
    final /* synthetic */ String d;
    final /* synthetic */ aa e;

    ab(aa aaVar, int i, List list, List list2, String str) {
        this.e = aaVar;
        this.f19047a = i;
        this.f19048b = list;
        this.f19049c = list2;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        aa aaVar = this.e;
        ((z) aaVar).f19081b.onSetTags(((com.vivo.push.l) aaVar).f19104a, this.f19047a, this.f19048b, this.f19049c, this.d);
    }
}
