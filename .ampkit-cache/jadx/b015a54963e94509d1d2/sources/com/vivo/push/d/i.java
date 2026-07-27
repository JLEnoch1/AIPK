package com.vivo.push.d;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f19058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ List f19059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ List f19060c;
    final /* synthetic */ String d;
    final /* synthetic */ h e;

    i(h hVar, int i, List list, List list2, String str) {
        this.e = hVar;
        this.f19058a = i;
        this.f19059b = list;
        this.f19060c = list2;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.e;
        ((z) hVar).f19081b.onDelTags(((com.vivo.push.l) hVar).f19104a, this.f19058a, this.f19059b, this.f19060c, this.d);
    }
}
