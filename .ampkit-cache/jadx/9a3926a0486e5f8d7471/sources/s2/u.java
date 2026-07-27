package s2;

import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public interface u {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f13530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u f13531b;

        public a(Handler handler, u uVar) {
            this.f13530a = uVar != null ? (Handler) com.google.android.exoplayer2.util.a.e(handler) : null;
            this.f13531b = uVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(String str, long j6, long j7) {
            ((u) s0.j(this.f13531b)).o(str, j6, j7);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(com.google.android.exoplayer2.decoder.h hVar) {
            hVar.c();
            ((u) s0.j(this.f13531b)).J(hVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(int i6, long j6) {
            ((u) s0.j(this.f13531b)).T(i6, j6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(com.google.android.exoplayer2.decoder.h hVar) {
            ((u) s0.j(this.f13531b)).A(hVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(com.google.android.exoplayer2.s0 s0Var) {
            ((u) s0.j(this.f13531b)).y(s0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(Surface surface) {
            ((u) s0.j(this.f13531b)).G(surface);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(long j6, int i6) {
            ((u) s0.j(this.f13531b)).U(j6, i6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u(int i6, int i7, int i8, float f6) {
            ((u) s0.j(this.f13531b)).c(i6, i7, i8, f6);
        }

        public void i(final String str, final long j6, final long j7) {
            Handler handler = this.f13530a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: s2.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f13526a.n(str, j6, j7);
                    }
                });
            }
        }

        public void j(final com.google.android.exoplayer2.decoder.h hVar) {
            hVar.c();
            Handler handler = this.f13530a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: s2.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f13507a.o(hVar);
                    }
                });
            }
        }

        public void k(final int i6, final long j6) {
            Handler handler = this.f13530a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: s2.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f13516a.p(i6, j6);
                    }
                });
            }
        }

        public void l(final com.google.android.exoplayer2.decoder.h hVar) {
            Handler handler = this.f13530a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: s2.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f13509a.q(hVar);
                    }
                });
            }
        }

        public void m(final com.google.android.exoplayer2.s0 s0Var) {
            Handler handler = this.f13530a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: s2.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f13514a.r(s0Var);
                    }
                });
            }
        }

        public void v(final Surface surface) {
            Handler handler = this.f13530a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: s2.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f13524a.s(surface);
                    }
                });
            }
        }

        public void w(final long j6, final int i6) {
            Handler handler = this.f13530a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: s2.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f13511a.t(j6, i6);
                    }
                });
            }
        }

        public void x(final int i6, final int i7, final int i8, final float f6) {
            Handler handler = this.f13530a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: s2.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f13519a.u(i6, i7, i8, f6);
                    }
                });
            }
        }
    }

    void A(com.google.android.exoplayer2.decoder.h hVar);

    void G(Surface surface);

    void J(com.google.android.exoplayer2.decoder.h hVar);

    void T(int i6, long j6);

    void U(long j6, int i6);

    void c(int i6, int i7, int i8, float f6);

    void o(String str, long j6, long j7);

    void y(com.google.android.exoplayer2.s0 s0Var);
}
