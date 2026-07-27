package com.vivo.push.d;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f19061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ List f19062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ List f19063c;
    final /* synthetic */ String d;
    final /* synthetic */ h e;

    j(h hVar, int i, List list, List list2, String str) {
        this.e = hVar;
        this.f19061a = i;
        this.f19062b = list;
        this.f19063c = list2;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.e;
        ((z) hVar).f19081b.onDelAlias(((com.vivo.push.l) hVar).f19104a, this.f19061a, this.f19062b, this.f19063c, this.d);
    }
}
