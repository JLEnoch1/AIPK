package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.api.internal.d;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.i53;
import defpackage.mn5;
import defpackage.mz2;
import defpackage.nn5;
import defpackage.ns3;

/* JADX INFO: loaded from: classes3.dex */
public class g<A extends a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final f<A, L> f10377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final i f10378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Runnable f10379c;

    public static class a<A extends a.b, L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private i53 f10380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private i53 f10381b;
        private d d;
        private Feature[] e;
        private int g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Runnable f10382c = new Runnable() { // from class: ln5
            @Override // java.lang.Runnable
            public final void run() {
            }
        };
        private boolean f = true;

        /* synthetic */ a(mn5 mn5Var) {
        }

        @NonNull
        public g<A, L> a() {
            mz2.b(this.f10380a != null, "Must set register function");
            mz2.b(this.f10381b != null, "Must set unregister function");
            mz2.b(this.d != null, "Must set holder");
            return new g<>(new a0(this, this.d, this.e, this.f, this.g), new b0(this, (d.a) mz2.l(this.d.b(), "Key must not be null")), this.f10382c, null);
        }

        @NonNull
        @CanIgnoreReturnValue
        public a<A, L> b(@NonNull i53<A, ns3<Void>> i53Var) {
            this.f10380a = i53Var;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public a<A, L> c(boolean z) {
            this.f = z;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public a<A, L> d(@NonNull Feature... featureArr) {
            this.e = featureArr;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public a<A, L> e(int i) {
            this.g = i;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public a<A, L> f(@NonNull i53<A, ns3<Boolean>> i53Var) {
            this.f10381b = i53Var;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public a<A, L> g(@NonNull d<L> dVar) {
            this.d = dVar;
            return this;
        }
    }

    /* synthetic */ g(f fVar, i iVar, Runnable runnable, nn5 nn5Var) {
        this.f10377a = fVar;
        this.f10378b = iVar;
        this.f10379c = runnable;
    }

    @NonNull
    public static <A extends a.b, L> a<A, L> a() {
        return new a<>(null);
    }
}
