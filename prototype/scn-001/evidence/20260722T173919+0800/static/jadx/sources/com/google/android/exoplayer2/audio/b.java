package com.google.android.exoplayer2.audio;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.v0;
import defpackage.ea0;
import defpackage.mf;
import defpackage.p54;
import defpackage.y90;

/* JADX INFO: loaded from: classes3.dex */
public interface b {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final Handler f9308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final b f9309b;

        public a(@Nullable Handler handler, @Nullable b bVar) {
            this.f9308a = bVar != null ? (Handler) mf.e(handler) : null;
            this.f9309b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void A(int i, long j, long j2) {
            ((b) p54.j(this.f9309b)).p(i, j, j2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(Exception exc) {
            ((b) p54.j(this.f9309b)).o(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(Exception exc) {
            ((b) p54.j(this.f9309b)).a(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(String str, long j, long j2) {
            ((b) p54.j(this.f9309b)).e(str, j, j2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u(String str) {
            ((b) p54.j(this.f9309b)).d(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(y90 y90Var) {
            y90Var.c();
            ((b) p54.j(this.f9309b)).k(y90Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w(y90 y90Var) {
            ((b) p54.j(this.f9309b)).q(y90Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x(v0 v0Var, ea0 ea0Var) {
            ((b) p54.j(this.f9309b)).C(v0Var);
            ((b) p54.j(this.f9309b)).f(v0Var, ea0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y(long j) {
            ((b) p54.j(this.f9309b)).g(j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(boolean z) {
            ((b) p54.j(this.f9309b)).onSkipSilenceEnabledChanged(z);
        }

        public void B(final long j) {
            Handler handler = this.f9308a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: uh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f26791a.y(j);
                    }
                });
            }
        }

        public void C(final boolean z) {
            Handler handler = this.f9308a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: ai
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f1282a.z(z);
                    }
                });
            }
        }

        public void D(final int i, final long j, final long j2) {
            Handler handler = this.f9308a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: bi
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f2120a.A(i, j, j2);
                    }
                });
            }
        }

        public void k(final Exception exc) {
            Handler handler = this.f9308a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: yh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f28412a.r(exc);
                    }
                });
            }
        }

        public void l(final Exception exc) {
            Handler handler = this.f9308a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: xh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f27756a.s(exc);
                    }
                });
            }
        }

        public void m(final String str, final long j, final long j2) {
            Handler handler = this.f9308a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: zh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f28711a.t(str, j, j2);
                    }
                });
            }
        }

        public void n(final String str) {
            Handler handler = this.f9308a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: sh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f26196a.u(str);
                    }
                });
            }
        }

        public void o(final y90 y90Var) {
            y90Var.c();
            Handler handler = this.f9308a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: vh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f27103a.v(y90Var);
                    }
                });
            }
        }

        public void p(final y90 y90Var) {
            Handler handler = this.f9308a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: wh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f27416a.w(y90Var);
                    }
                });
            }
        }

        public void q(final v0 v0Var, @Nullable final ea0 ea0Var) {
            Handler handler = this.f9308a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: th
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f26492a.x(v0Var, ea0Var);
                    }
                });
            }
        }
    }

    @Deprecated
    void C(v0 v0Var);

    void a(Exception exc);

    void d(String str);

    void e(String str, long j, long j2);

    void f(v0 v0Var, @Nullable ea0 ea0Var);

    void g(long j);

    void k(y90 y90Var);

    void o(Exception exc);

    void onSkipSilenceEnabledChanged(boolean z);

    void p(int i, long j, long j2);

    void q(y90 y90Var);
}
