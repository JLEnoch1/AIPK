package com.google.android.exoplayer2.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.z0;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.em3;
import defpackage.mf;
import defpackage.u5;
import defpackage.x70;
import defpackage.xz3;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 extends com.google.android.exoplayer2.source.a {
    private final com.google.android.exoplayer2.upstream.a h;
    private final x70.a i;
    private final v0 j;
    private final long k;
    private final com.google.android.exoplayer2.upstream.c l;
    private final boolean m;
    private final h2 n;
    private final z0 o;

    @Nullable
    private xz3 p;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x70.a f9714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.google.android.exoplayer2.upstream.c f9715b = new com.google.android.exoplayer2.upstream.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f9716c = true;

        @Nullable
        private Object d;

        @Nullable
        private String e;

        public b(x70.a aVar) {
            this.f9714a = (x70.a) mf.e(aVar);
        }

        public d0 a(z0.l lVar, long j) {
            return new d0(this.e, lVar, this.f9714a, j, this.f9715b, this.f9716c, this.d);
        }

        @CanIgnoreReturnValue
        public b b(@Nullable com.google.android.exoplayer2.upstream.c cVar) {
            if (cVar == null) {
                cVar = new com.google.android.exoplayer2.upstream.b();
            }
            this.f9715b = cVar;
            return this;
        }
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void B(@Nullable xz3 xz3Var) {
        this.p = xz3Var;
        C(this.n);
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void D() {
    }

    @Override // com.google.android.exoplayer2.source.o
    public n e(o.b bVar, u5 u5Var, long j) {
        return new c0(this.h, this.i, this.p, this.j, this.k, this.l, v(bVar), this.m);
    }

    @Override // com.google.android.exoplayer2.source.o
    public void f(n nVar) {
        ((c0) nVar).s();
    }

    @Override // com.google.android.exoplayer2.source.o
    public z0 getMediaItem() {
        return this.o;
    }

    @Override // com.google.android.exoplayer2.source.o
    public void n() {
    }

    private d0(@Nullable String str, z0.l lVar, x70.a aVar, long j, com.google.android.exoplayer2.upstream.c cVar, boolean z, @Nullable Object obj) {
        this.i = aVar;
        this.k = j;
        this.l = cVar;
        this.m = z;
        z0 z0VarA = new z0.c().g(Uri.EMPTY).d(lVar.f10304a.toString()).e(ImmutableList.of(lVar)).f(obj).a();
        this.o = z0VarA;
        v0.b bVarW = new v0.b().g0((String) com.google.common.base.d.a(lVar.f10305b, "text/x-unknown")).X(lVar.f10306c).i0(lVar.d).e0(lVar.e).W(lVar.f);
        String str2 = lVar.g;
        this.j = bVarW.U(str2 == null ? str : str2).G();
        this.h = new a.b().i(lVar.f10304a).b(1).a();
        this.n = new em3(j, true, false, false, null, z0VarA);
    }
}
