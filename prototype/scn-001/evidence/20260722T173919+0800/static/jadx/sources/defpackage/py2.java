package defpackage;

import android.graphics.Bitmap;
import com.facebook.common.internal.ImmutableMap;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public class py2 implements b13<yx<vx>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b13<yx<vx>> f25377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final rw2 f25378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f25379c;

    private class b extends oh0<yx<vx>, yx<vx>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f13 f25380c;
        private final String d;
        private final oy2 e;

        @GuardedBy
        private boolean f;

        @GuardedBy
        @Nullable
        private yx<vx> g;

        @GuardedBy
        private int h;

        @GuardedBy
        private boolean i;

        @GuardedBy
        private boolean j;

        class a extends dl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ py2 f25381a;

            a(py2 py2Var) {
                this.f25381a = py2Var;
            }

            @Override // defpackage.d13
            public void b() {
                b.this.B();
            }
        }

        /* JADX INFO: renamed from: py2$b$b, reason: collision with other inner class name */
        class RunnableC0716b implements Runnable {
            RunnableC0716b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                yx yxVar;
                int i;
                synchronized (b.this) {
                    yxVar = b.this.g;
                    i = b.this.h;
                    b.this.g = null;
                    b.this.i = false;
                }
                if (yx.F(yxVar)) {
                    try {
                        b.this.y(yxVar, i);
                    } finally {
                        yx.w(yxVar);
                    }
                }
                b.this.w();
            }
        }

        public b(w20<yx<vx>> w20Var, f13 f13Var, String str, oy2 oy2Var, c13 c13Var) {
            super(w20Var);
            this.g = null;
            this.h = 0;
            this.i = false;
            this.j = false;
            this.f25380c = f13Var;
            this.d = str;
            this.e = oy2Var;
            c13Var.g(new a(py2.this));
        }

        private synchronized boolean A() {
            return this.f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void B() {
            if (x()) {
                o().a();
            }
        }

        private void C(Throwable th) {
            if (x()) {
                o().onFailure(th);
            }
        }

        private void D(yx<vx> yxVar, int i) {
            boolean zD = pk.d(i);
            if ((zD || A()) && !(zD && x())) {
                return;
            }
            o().b(yxVar, i);
        }

        private yx<vx> F(vx vxVar) {
            zx zxVar = (zx) vxVar;
            yx<Bitmap> yxVarB = this.e.b(zxVar.I(), py2.this.f25378b);
            try {
                return yx.H(new zx(yxVarB, vxVar.h(), zxVar.H(), zxVar.F()));
            } finally {
                yx.w(yxVarB);
            }
        }

        private synchronized boolean G() {
            if (this.f || !this.i || this.j || !yx.F(this.g)) {
                return false;
            }
            this.j = true;
            return true;
        }

        private boolean H(vx vxVar) {
            return vxVar instanceof zx;
        }

        private void I() {
            py2.this.f25379c.execute(new RunnableC0716b());
        }

        private void J(@Nullable yx<vx> yxVar, int i) {
            synchronized (this) {
                if (this.f) {
                    return;
                }
                yx<vx> yxVar2 = this.g;
                this.g = yx.r(yxVar);
                this.h = i;
                this.i = true;
                boolean zG = G();
                yx.w(yxVar2);
                if (zG) {
                    I();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w() {
            boolean zG;
            synchronized (this) {
                this.j = false;
                zG = G();
            }
            if (zG) {
                I();
            }
        }

        private boolean x() {
            synchronized (this) {
                if (this.f) {
                    return false;
                }
                yx<vx> yxVar = this.g;
                this.g = null;
                this.f = true;
                yx.w(yxVar);
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y(yx<vx> yxVar, int i) {
            kz2.b(yx.F(yxVar));
            if (!H(yxVar.A())) {
                D(yxVar, i);
                return;
            }
            this.f25380c.b(this.d, "PostprocessorProducer");
            try {
                try {
                    yx<vx> yxVarF = F(yxVar.A());
                    f13 f13Var = this.f25380c;
                    String str = this.d;
                    f13Var.e(str, "PostprocessorProducer", z(f13Var, str, this.e));
                    D(yxVarF, i);
                    yx.w(yxVarF);
                } catch (Exception e) {
                    f13 f13Var2 = this.f25380c;
                    String str2 = this.d;
                    f13Var2.f(str2, "PostprocessorProducer", e, z(f13Var2, str2, this.e));
                    C(e);
                    yx.w(null);
                }
            } catch (Throwable th) {
                yx.w(null);
                throw th;
            }
        }

        private Map<String, String> z(f13 f13Var, String str, oy2 oy2Var) {
            if (f13Var.d(str)) {
                return ImmutableMap.of("Postprocessor", oy2Var.getName());
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.pk
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public void h(yx<vx> yxVar, int i) {
            if (yx.F(yxVar)) {
                J(yxVar, i);
            } else if (pk.d(i)) {
                D(null, i);
            }
        }

        @Override // defpackage.oh0, defpackage.pk
        protected void f() {
            B();
        }

        @Override // defpackage.oh0, defpackage.pk
        protected void g(Throwable th) {
            C(th);
        }
    }

    class c extends oh0<yx<vx>, yx<vx>> implements c63 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @GuardedBy
        private boolean f25384c;

        @GuardedBy
        @Nullable
        private yx<vx> d;

        class a extends dl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ py2 f25385a;

            a(py2 py2Var) {
                this.f25385a = py2Var;
            }

            @Override // defpackage.d13
            public void b() {
                if (c.this.q()) {
                    c.this.o().a();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean q() {
            synchronized (this) {
                if (this.f25384c) {
                    return false;
                }
                yx<vx> yxVar = this.d;
                this.d = null;
                this.f25384c = true;
                yx.w(yxVar);
                return true;
            }
        }

        private void s(yx<vx> yxVar) {
            synchronized (this) {
                if (this.f25384c) {
                    return;
                }
                yx<vx> yxVar2 = this.d;
                this.d = yx.r(yxVar);
                yx.w(yxVar2);
            }
        }

        private void t() {
            synchronized (this) {
                if (this.f25384c) {
                    return;
                }
                yx<vx> yxVarR = yx.r(this.d);
                try {
                    o().b(yxVarR, 0);
                } finally {
                    yx.w(yxVarR);
                }
            }
        }

        @Override // defpackage.oh0, defpackage.pk
        protected void f() {
            if (q()) {
                o().a();
            }
        }

        @Override // defpackage.oh0, defpackage.pk
        protected void g(Throwable th) {
            if (q()) {
                o().onFailure(th);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.pk
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public void h(yx<vx> yxVar, int i) {
            if (pk.e(i)) {
                return;
            }
            s(yxVar);
            t();
        }

        @Override // defpackage.c63
        public synchronized void update() {
            t();
        }

        private c(b bVar, b63 b63Var, c13 c13Var) {
            super(bVar);
            this.f25384c = false;
            this.d = null;
            b63Var.a(this);
            c13Var.g(new a(py2.this));
        }
    }

    class d extends oh0<yx<vx>, yx<vx>> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.pk
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(yx<vx> yxVar, int i) {
            if (pk.e(i)) {
                return;
            }
            o().b(yxVar, i);
        }

        private d(b bVar) {
            super(bVar);
        }
    }

    public py2(b13<yx<vx>> b13Var, rw2 rw2Var, Executor executor) {
        this.f25377a = (b13) kz2.g(b13Var);
        this.f25378b = rw2Var;
        this.f25379c = (Executor) kz2.g(executor);
    }

    @Override // defpackage.b13
    public void a(w20<yx<vx>> w20Var, c13 c13Var) {
        f13 f13VarE = c13Var.e();
        oy2 oy2VarF = c13Var.c().f();
        b bVar = new b(w20Var, f13VarE, c13Var.getId(), oy2VarF, c13Var);
        this.f25377a.a(oy2VarF instanceof b63 ? new c(bVar, (b63) oy2VarF, c13Var) : new d(bVar), c13Var);
    }
}
