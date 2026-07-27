package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import defpackage.Task1;
import defpackage.hm2;
import defpackage.ns3;

/* JADX INFO: loaded from: classes3.dex */
final class k implements hm2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ns3 f10397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ l f10398b;

    k(l lVar, ns3 ns3Var) {
        this.f10398b = lVar;
        this.f10397a = ns3Var;
    }

    @Override // defpackage.hm2
    public final void onComplete(@NonNull Task1 task1) {
        this.f10398b.f10402b.remove(this.f10397a);
    }
}
