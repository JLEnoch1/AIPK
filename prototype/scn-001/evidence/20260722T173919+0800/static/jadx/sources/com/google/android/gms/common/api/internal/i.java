package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.api.internal.d;
import defpackage.ns3;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i<A extends a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.a f10392a;

    protected i(@NonNull d.a<L> aVar) {
        this.f10392a = aVar;
    }

    @NonNull
    public d.a<L> a() {
        return this.f10392a;
    }

    protected abstract void b(@NonNull A a2, @NonNull ns3<Boolean> ns3Var) throws RemoteException;
}
