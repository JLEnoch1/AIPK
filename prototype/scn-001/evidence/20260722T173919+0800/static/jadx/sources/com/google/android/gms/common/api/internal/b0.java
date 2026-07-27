package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.internal.g;
import defpackage.ns3;

/* JADX INFO: loaded from: classes3.dex */
final class b0 extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ g.a f10363b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    b0(g.a aVar, d.a aVar2) {
        super(aVar2);
        this.f10363b = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.i
    protected final void b(a.b bVar, ns3<Boolean> ns3Var) throws RemoteException {
        this.f10363b.f10381b.accept(bVar, ns3Var);
    }
}
