package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.api.internal.d;
import defpackage.ns3;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f<A extends a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f10373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Feature[] f10374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10375c;
    private final int d;

    protected f(@NonNull d<L> dVar) {
        this(dVar, null, false, 0);
    }

    protected f(@NonNull d<L> dVar, @Nullable Feature[] featureArr, boolean z, int i) {
        this.f10373a = dVar;
        this.f10374b = featureArr;
        this.f10375c = z;
        this.d = i;
    }

    public void a() {
        this.f10373a.a();
    }

    @Nullable
    public d.a<L> b() {
        return this.f10373a.b();
    }

    @Nullable
    public Feature[] c() {
        return this.f10374b;
    }

    protected abstract void d(@NonNull A a2, @NonNull ns3<Void> ns3Var) throws RemoteException;

    public final int e() {
        return this.d;
    }

    public final boolean f() {
        return this.f10375c;
    }
}
