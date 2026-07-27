package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.g;
import defpackage.ns3;

/* JADX INFO: loaded from: classes3.dex */
final class a0 extends f {
    final /* synthetic */ g.a e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    a0(g.a aVar, d dVar, Feature[] featureArr, boolean z, int i) {
        super(dVar, featureArr, z, i);
        this.e = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.f
    protected final void d(a.b bVar, ns3<Void> ns3Var) throws RemoteException {
        this.e.f10380a.accept(bVar, ns3Var);
    }
}
