package com.google.android.datatransport.cct;

import com.google.android.datatransport.cct.d;
import defpackage.a41;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class b implements a41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f9193a;

    private b(d dVar) {
        this.f9193a = dVar;
    }

    public static a41 a(d dVar) {
        return new b(dVar);
    }

    @Override // defpackage.a41
    public Object apply(Object obj) {
        return this.f9193a.d((d.a) obj);
    }
}
