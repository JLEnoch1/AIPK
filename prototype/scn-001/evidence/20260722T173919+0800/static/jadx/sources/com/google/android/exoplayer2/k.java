package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.google.android.exoplayer2.h;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import defpackage.dg0;
import defpackage.dr3;
import defpackage.kz3;
import defpackage.mf;
import defpackage.o31;
import defpackage.p54;
import defpackage.px;
import defpackage.qv1;
import defpackage.td3;
import defpackage.vg0;
import defpackage.we0;
import defpackage.xj;
import defpackage.z5;
import defpackage.z53;

/* JADX INFO: loaded from: classes3.dex */
public interface k extends y1 {

    public interface a {
        void y(boolean z);

        void z(boolean z);
    }

    public static final class b {
        boolean A;

        @Nullable
        Looper B;
        boolean C;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f9492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        px f9493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f9494c;
        dr3<z53> d;
        dr3<o.a> e;
        dr3<kz3> f;
        dr3<qv1> g;
        dr3<xj> h;
        o31<px, z5> i;
        Looper j;

        @Nullable
        PriorityTaskManager k;
        com.google.android.exoplayer2.audio.a l;
        boolean m;
        int n;
        boolean o;
        boolean p;
        int q;
        int r;
        boolean s;
        td3 t;
        long u;
        long v;
        y0 w;
        long x;
        long y;
        boolean z;

        public b(final Context context) {
            this(context, new dr3() { // from class: qr0
                @Override // defpackage.dr3
                public final Object get() {
                    return k.b.f(context);
                }
            }, new dr3() { // from class: rr0
                @Override // defpackage.dr3
                public final Object get() {
                    return k.b.g(context);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ z53 f(Context context) {
            return new dg0(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ o.a g(Context context) {
            return new com.google.android.exoplayer2.source.i(context, new we0());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ kz3 h(Context context) {
            return new vg0(context);
        }

        public k e() {
            mf.g(!this.C);
            this.C = true;
            return new j0(this, null);
        }

        private b(final Context context, dr3<z53> dr3Var, dr3<o.a> dr3Var2) {
            this(context, dr3Var, dr3Var2, new dr3() { // from class: sr0
                @Override // defpackage.dr3
                public final Object get() {
                    return k.b.h(context);
                }
            }, new dr3() { // from class: tr0
                @Override // defpackage.dr3
                public final Object get() {
                    return new mf0();
                }
            }, new dr3() { // from class: ur0
                @Override // defpackage.dr3
                public final Object get() {
                    return td0.n(context);
                }
            }, new o31() { // from class: vr0
                @Override // defpackage.o31
                public final Object apply(Object obj) {
                    return new tc0((px) obj);
                }
            });
        }

        private b(Context context, dr3<z53> dr3Var, dr3<o.a> dr3Var2, dr3<kz3> dr3Var3, dr3<qv1> dr3Var4, dr3<xj> dr3Var5, o31<px, z5> o31Var) {
            this.f9492a = (Context) mf.e(context);
            this.d = dr3Var;
            this.e = dr3Var2;
            this.f = dr3Var3;
            this.g = dr3Var4;
            this.h = dr3Var5;
            this.i = o31Var;
            this.j = p54.Q();
            this.l = com.google.android.exoplayer2.audio.a.g;
            this.n = 0;
            this.q = 1;
            this.r = 0;
            this.s = true;
            this.t = td3.g;
            this.u = PushUIConfig.dismissTime;
            this.v = 15000L;
            this.w = new h.b().a();
            this.f9493b = px.f25364a;
            this.x = 500L;
            this.y = 2000L;
            this.A = true;
        }
    }

    void f(com.google.android.exoplayer2.source.o oVar);

    @Nullable
    v0 l();

    void w(com.google.android.exoplayer2.audio.a aVar, boolean z);
}
