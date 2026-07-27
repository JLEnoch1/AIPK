package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class bo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final LinkedHashSet<String> f8636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set<String> f8637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Set<String> f8638c;
    final av d;

    public bo(av avVar) {
        pn1.f(avVar, "heapObject");
        this.d = avVar;
        this.f8636a = new LinkedHashSet<>();
        this.f8637b = new LinkedHashSet();
        this.f8638c = new LinkedHashSet();
    }
}
