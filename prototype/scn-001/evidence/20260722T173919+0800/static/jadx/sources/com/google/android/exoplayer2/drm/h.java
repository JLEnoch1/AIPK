package com.google.android.exoplayer2.drm;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.o;
import defpackage.mf;
import defpackage.p54;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public interface h {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final o.b f9397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList<C0425a> f9398c;

        /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.h$a$a, reason: collision with other inner class name */
        private static final class C0425a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f9399a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public h f9400b;

            public C0425a(Handler handler, h hVar) {
                this.f9399a = handler;
                this.f9400b = hVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(h hVar) {
            hVar.G(this.f9396a, this.f9397b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(h hVar) {
            hVar.w(this.f9396a, this.f9397b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(h hVar) {
            hVar.J(this.f9396a, this.f9397b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(h hVar, int i) {
            hVar.x(this.f9396a, this.f9397b);
            hVar.H(this.f9396a, this.f9397b, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(h hVar, Exception exc) {
            hVar.A(this.f9396a, this.f9397b, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(h hVar) {
            hVar.I(this.f9396a, this.f9397b);
        }

        public void g(Handler handler, h hVar) {
            mf.e(handler);
            mf.e(hVar);
            this.f9398c.add(new C0425a(handler, hVar));
        }

        public void h() {
            for (C0425a c0425a : this.f9398c) {
                final h hVar = c0425a.f9400b;
                p54.N0(c0425a.f9399a, new Runnable() { // from class: fm0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f20857a.n(hVar);
                    }
                });
            }
        }

        public void i() {
            for (C0425a c0425a : this.f9398c) {
                final h hVar = c0425a.f9400b;
                p54.N0(c0425a.f9399a, new Runnable() { // from class: em0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f20517a.o(hVar);
                    }
                });
            }
        }

        public void j() {
            for (C0425a c0425a : this.f9398c) {
                final h hVar = c0425a.f9400b;
                p54.N0(c0425a.f9399a, new Runnable() { // from class: gm0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21603a.p(hVar);
                    }
                });
            }
        }

        public void k(final int i) {
            for (C0425a c0425a : this.f9398c) {
                final h hVar = c0425a.f9400b;
                p54.N0(c0425a.f9399a, new Runnable() { // from class: dm0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f20207a.q(hVar, i);
                    }
                });
            }
        }

        public void l(final Exception exc) {
            for (C0425a c0425a : this.f9398c) {
                final h hVar = c0425a.f9400b;
                p54.N0(c0425a.f9399a, new Runnable() { // from class: cm0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f2525a.r(hVar, exc);
                    }
                });
            }
        }

        public void m() {
            for (C0425a c0425a : this.f9398c) {
                final h hVar = c0425a.f9400b;
                p54.N0(c0425a.f9399a, new Runnable() { // from class: bm0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f2179a.s(hVar);
                    }
                });
            }
        }

        public void t(h hVar) {
            for (C0425a c0425a : this.f9398c) {
                if (c0425a.f9400b == hVar) {
                    this.f9398c.remove(c0425a);
                }
            }
        }

        @CheckResult
        public a u(int i, @Nullable o.b bVar) {
            return new a(this.f9398c, i, bVar);
        }

        private a(CopyOnWriteArrayList<C0425a> copyOnWriteArrayList, int i, @Nullable o.b bVar) {
            this.f9398c = copyOnWriteArrayList;
            this.f9396a = i;
            this.f9397b = bVar;
        }
    }

    void A(int i, @Nullable o.b bVar, Exception exc);

    void G(int i, @Nullable o.b bVar);

    void H(int i, @Nullable o.b bVar, int i2);

    void I(int i, @Nullable o.b bVar);

    void J(int i, @Nullable o.b bVar);

    void w(int i, @Nullable o.b bVar);

    @Deprecated
    void x(int i, @Nullable o.b bVar);
}
