package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.h;
import defpackage.ns3;

/* JADX INFO: loaded from: classes3.dex */
final class c0 extends h {
    final /* synthetic */ h.a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c0(h.a aVar, Feature[] featureArr, boolean z, int i) {
        super(featureArr, z, i);
        this.d = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.h
    protected final void b(a.b bVar, ns3 ns3Var) throws RemoteException {
        this.d.f10387a.accept(bVar, ns3Var);
    }
}
