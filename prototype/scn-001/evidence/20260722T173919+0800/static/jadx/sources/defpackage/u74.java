package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.v0;

/* JADX INFO: loaded from: classes3.dex */
public interface u74 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final Handler f26721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final u74 f26722b;

        public a(@Nullable Handler handler, @Nullable u74 u74Var) {
            this.f26721a = u74Var != null ? (Handler) mf.e(handler) : null;
            this.f26722b = u74Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(String str, long j, long j2) {
            ((u74) p54.j(this.f26722b)).c(str, j, j2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(String str) {
            ((u74) p54.j(this.f26722b)).b(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(y90 y90Var) {
            y90Var.c();
            ((u74) p54.j(this.f26722b)).i(y90Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(int i, long j) {
            ((u74) p54.j(this.f26722b)).l(i, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u(y90 y90Var) {
            ((u74) p54.j(this.f26722b)).j(y90Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(v0 v0Var, ea0 ea0Var) {
            ((u74) p54.j(this.f26722b)).x(v0Var);
            ((u74) p54.j(this.f26722b)).n(v0Var, ea0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w(Object obj, long j) {
            ((u74) p54.j(this.f26722b)).m(obj, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x(long j, int i) {
            ((u74) p54.j(this.f26722b)).r(j, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y(Exception exc) {
            ((u74) p54.j(this.f26722b)).h(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(w74 w74Var) {
            ((u74) p54.j(this.f26722b)).onVideoSizeChanged(w74Var);
        }

        public void A(final Object obj) {
            if (this.f26721a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f26721a.post(new Runnable() { // from class: r74
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25828a.w(obj, jElapsedRealtime);
                    }
                });
            }
        }

        public void B(final long j, final int i) {
            Handler handler = this.f26721a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o74
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24756a.x(j, i);
                    }
                });
            }
        }

        public void C(final Exception exc) {
            Handler handler = this.f26721a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: q74
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25471a.y(exc);
                    }
                });
            }
        }

        public void D(final w74 w74Var) {
            Handler handler = this.f26721a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: n74
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24514a.z(w74Var);
                    }
                });
            }
        }

        public void k(final String str, final long j, final long j2) {
            Handler handler = this.f26721a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: t74
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f26412a.q(str, j, j2);
                    }
                });
            }
        }

        public void l(final String str) {
            Handler handler = this.f26721a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: m74
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24117a.r(str);
                    }
                });
            }
        }

        public void m(final y90 y90Var) {
            y90Var.c();
            Handler handler = this.f26721a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: k74
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23265a.s(y90Var);
                    }
                });
            }
        }

        public void n(final int i, final long j) {
            Handler handler = this.f26721a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: s74
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f26103a.t(i, j);
                    }
                });
            }
        }

        public void o(final y90 y90Var) {
            Handler handler = this.f26721a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: l74
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23839a.u(y90Var);
                    }
                });
            }
        }

        public void p(final v0 v0Var, @Nullable final ea0 ea0Var) {
            Handler handler = this.f26721a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: p74
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25143a.v(v0Var, ea0Var);
                    }
                });
            }
        }
    }

    void b(String str);

    void c(String str, long j, long j2);

    void h(Exception exc);

    void i(y90 y90Var);

    void j(y90 y90Var);

    void l(int i, long j);

    void m(Object obj, long j);

    void n(v0 v0Var, @Nullable ea0 ea0Var);

    void onVideoSizeChanged(w74 w74Var);

    void r(long j, int i);

    @Deprecated
    void x(v0 v0Var);
}
