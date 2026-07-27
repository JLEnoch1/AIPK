package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.i53;
import defpackage.mz2;
import defpackage.ns3;
import defpackage.sn5;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h<A extends a.b, ResultT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Feature[] f10384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10386c;

    public static class a<A extends a.b, ResultT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private i53 f10387a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Feature[] f10389c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f10388b = true;
        private int d = 0;

        /* synthetic */ a(sn5 sn5Var) {
        }

        @NonNull
        public h<A, ResultT> a() {
            mz2.b(this.f10387a != null, "execute parameter required");
            return new c0(this, this.f10389c, this.f10388b, this.d);
        }

        @NonNull
        @CanIgnoreReturnValue
        public a<A, ResultT> b(@NonNull i53<A, ns3<ResultT>> i53Var) {
            this.f10387a = i53Var;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public a<A, ResultT> c(boolean z) {
            this.f10388b = z;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public a<A, ResultT> d(@NonNull Feature... featureArr) {
            this.f10389c = featureArr;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public a<A, ResultT> e(int i) {
            this.d = i;
            return this;
        }
    }

    @Deprecated
    public h() {
        this.f10384a = null;
        this.f10385b = false;
        this.f10386c = 0;
    }

    protected h(@Nullable Feature[] featureArr, boolean z, int i) {
        this.f10384a = featureArr;
        boolean z2 = false;
        if (featureArr != null && z) {
            z2 = true;
        }
        this.f10385b = z2;
        this.f10386c = i;
    }

    @NonNull
    public static <A extends a.b, ResultT> a<A, ResultT> a() {
        return new a<>(null);
    }

    protected abstract void b(@NonNull A a2, @NonNull ns3<ResultT> ns3Var) throws RemoteException;

    public boolean c() {
        return this.f10385b;
    }

    public final int d() {
        return this.f10386c;
    }

    @Nullable
    public final Feature[] e() {
        return this.f10384a;
    }
}
