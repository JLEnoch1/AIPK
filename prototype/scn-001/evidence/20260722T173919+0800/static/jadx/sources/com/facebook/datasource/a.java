package com.facebook.datasource;

import com.litepal_n.parser.LitePalParser;
import defpackage.c80;
import defpackage.er3;
import defpackage.kz2;
import defpackage.ps;
import defpackage.ql2;
import defpackage.y70;
import java.util.List;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class a<T> implements er3<y70<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<er3<y70<T>>> f9033a;

    @ThreadSafe
    private class b extends AbstractDataSource<T> {
        private int g = 0;
        private y70<T> h = null;
        private y70<T> i = null;

        /* JADX INFO: renamed from: com.facebook.datasource.a$b$a, reason: collision with other inner class name */
        private class C0409a implements c80<T> {
            private C0409a() {
            }

            @Override // defpackage.c80
            public void a(y70<T> y70Var) {
                b.this.m(Math.max(b.this.getProgress(), y70Var.getProgress()));
            }

            @Override // defpackage.c80
            public void b(y70<T> y70Var) {
                if (y70Var.a()) {
                    b.this.y(y70Var);
                } else if (y70Var.isFinished()) {
                    b.this.x(y70Var);
                }
            }

            @Override // defpackage.c80
            public void c(y70<T> y70Var) {
                b.this.x(y70Var);
            }

            @Override // defpackage.c80
            public void d(y70<T> y70Var) {
            }
        }

        public b() {
            if (A()) {
                return;
            }
            k(new RuntimeException("No data source supplier or supplier returned null."));
        }

        private boolean A() {
            er3<y70<T>> er3VarV = v();
            y70<T> y70Var = er3VarV != null ? er3VarV.get() : null;
            if (!z(y70Var) || y70Var == null) {
                t(y70Var);
                return false;
            }
            y70Var.c(new C0409a(), ps.a());
            return true;
        }

        private synchronized boolean s(y70<T> y70Var) {
            if (!g() && y70Var == this.h) {
                this.h = null;
                return true;
            }
            return false;
        }

        private void t(y70<T> y70Var) {
            if (y70Var != null) {
                y70Var.close();
            }
        }

        @Nullable
        private synchronized y70<T> u() {
            return this.i;
        }

        @Nullable
        private synchronized er3<y70<T>> v() {
            if (g() || this.g >= a.this.f9033a.size()) {
                return null;
            }
            List list = a.this.f9033a;
            int i = this.g;
            this.g = i + 1;
            return (er3) list.get(i);
        }

        private void w(y70<T> y70Var, boolean z) {
            y70<T> y70Var2;
            synchronized (this) {
                if (y70Var == this.h && y70Var != (y70Var2 = this.i)) {
                    if (y70Var2 == null || z) {
                        this.i = y70Var;
                    } else {
                        y70Var2 = null;
                    }
                    t(y70Var2);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void x(y70<T> y70Var) {
            if (s(y70Var)) {
                if (y70Var != u()) {
                    t(y70Var);
                }
                if (A()) {
                    return;
                }
                k(y70Var.b());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y(y70<T> y70Var) {
            w(y70Var, y70Var.isFinished());
            if (y70Var == u()) {
                setResult(null, y70Var.isFinished());
            }
        }

        private synchronized boolean z(y70<T> y70Var) {
            if (g()) {
                return false;
            }
            this.h = y70Var;
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
        @Override // com.facebook.datasource.AbstractDataSource, defpackage.y70
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public synchronized boolean a() {
            /*
                r1 = this;
                monitor-enter(r1)
                y70 r0 = r1.u()     // Catch: java.lang.Throwable -> L12
                if (r0 == 0) goto Lf
                boolean r0 = r0.a()     // Catch: java.lang.Throwable -> L12
                if (r0 == 0) goto Lf
                r0 = 1
                goto L10
            Lf:
                r0 = 0
            L10:
                monitor-exit(r1)
                return r0
            L12:
                r0 = move-exception
                monitor-exit(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.datasource.a.b.a():boolean");
        }

        @Override // com.facebook.datasource.AbstractDataSource, defpackage.y70
        public boolean close() {
            synchronized (this) {
                if (!super.close()) {
                    return false;
                }
                y70<T> y70Var = this.h;
                this.h = null;
                y70<T> y70Var2 = this.i;
                this.i = null;
                t(y70Var2);
                t(y70Var);
                return true;
            }
        }

        @Override // com.facebook.datasource.AbstractDataSource, defpackage.y70
        @Nullable
        public synchronized T getResult() {
            y70<T> y70VarU;
            y70VarU = u();
            return y70VarU != null ? y70VarU.getResult() : null;
        }
    }

    private a(List<er3<y70<T>>> list) {
        kz2.c(!list.isEmpty(), "List of suppliers is empty!");
        this.f9033a = list;
    }

    public static <T> a<T> b(List<er3<y70<T>>> list) {
        return new a<>(list);
    }

    @Override // defpackage.er3
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public y70<T> get() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return ql2.a(this.f9033a, ((a) obj).f9033a);
        }
        return false;
    }

    public int hashCode() {
        return this.f9033a.hashCode();
    }

    public String toString() {
        return ql2.d(this).b(LitePalParser.NODE_LIST, this.f9033a).toString();
    }
}
