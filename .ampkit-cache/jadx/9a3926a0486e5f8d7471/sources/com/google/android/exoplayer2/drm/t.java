package com.google.android.exoplayer2.drm;

import android.os.Handler;
import com.google.android.exoplayer2.util.s0;
import java.util.concurrent.CopyOnWriteArrayList;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
public interface t {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v.a f3852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList f3853c;

        /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.t$a$a, reason: collision with other inner class name */
        private static final class C0039a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f3854a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public t f3855b;

            public C0039a(Handler handler, t tVar) {
                this.f3854a = handler;
                this.f3855b = tVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(t tVar) {
            tVar.N(this.f3851a, this.f3852b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(t tVar) {
            tVar.R(this.f3851a, this.f3852b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(t tVar) {
            tVar.q(this.f3851a, this.f3852b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(t tVar) {
            tVar.L(this.f3851a, this.f3852b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(t tVar, Exception exc) {
            tVar.x(this.f3851a, this.f3852b, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(t tVar) {
            tVar.z(this.f3851a, this.f3852b);
        }

        public void g(Handler handler, t tVar) {
            com.google.android.exoplayer2.util.a.e(handler);
            com.google.android.exoplayer2.util.a.e(tVar);
            this.f3853c.add(new C0039a(handler, tVar));
        }

        public void h() {
            for (C0039a c0039a : this.f3853c) {
                final t tVar = c0039a.f3855b;
                s0.C0(c0039a.f3854a, new Runnable() { // from class: com.google.android.exoplayer2.drm.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f3847a.n(tVar);
                    }
                });
            }
        }

        public void i() {
            for (C0039a c0039a : this.f3853c) {
                final t tVar = c0039a.f3855b;
                s0.C0(c0039a.f3854a, new Runnable() { // from class: com.google.android.exoplayer2.drm.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f3845a.o(tVar);
                    }
                });
            }
        }

        public void j() {
            for (C0039a c0039a : this.f3853c) {
                final t tVar = c0039a.f3855b;
                s0.C0(c0039a.f3854a, new Runnable() { // from class: com.google.android.exoplayer2.drm.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f3849a.p(tVar);
                    }
                });
            }
        }

        public void k() {
            for (C0039a c0039a : this.f3853c) {
                final t tVar = c0039a.f3855b;
                s0.C0(c0039a.f3854a, new Runnable() { // from class: com.google.android.exoplayer2.drm.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f3841a.q(tVar);
                    }
                });
            }
        }

        public void l(final Exception exc) {
            for (C0039a c0039a : this.f3853c) {
                final t tVar = c0039a.f3855b;
                s0.C0(c0039a.f3854a, new Runnable() { // from class: com.google.android.exoplayer2.drm.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f3838a.r(tVar, exc);
                    }
                });
            }
        }

        public void m() {
            for (C0039a c0039a : this.f3853c) {
                final t tVar = c0039a.f3855b;
                s0.C0(c0039a.f3854a, new Runnable() { // from class: com.google.android.exoplayer2.drm.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f3843a.s(tVar);
                    }
                });
            }
        }

        public a t(int i6, v.a aVar) {
            return new a(this.f3853c, i6, aVar);
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i6, v.a aVar) {
            this.f3853c = copyOnWriteArrayList;
            this.f3851a = i6;
            this.f3852b = aVar;
        }
    }

    void L(int i6, v.a aVar);

    void N(int i6, v.a aVar);

    void R(int i6, v.a aVar);

    void q(int i6, v.a aVar);

    void x(int i6, v.a aVar, Exception exc);

    void z(int i6, v.a aVar);
}
