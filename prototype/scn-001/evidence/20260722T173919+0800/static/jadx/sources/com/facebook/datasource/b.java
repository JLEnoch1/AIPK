package com.facebook.datasource;

import com.litepal_n.parser.LitePalParser;
import defpackage.c80;
import defpackage.er3;
import defpackage.kz2;
import defpackage.ps;
import defpackage.ql2;
import defpackage.y70;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class b<T> implements er3<y70<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<er3<y70<T>>> f9035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9036b;

    @ThreadSafe
    private class a extends AbstractDataSource<T> {

        @GuardedBy
        @Nullable
        private ArrayList<y70<T>> g;

        @GuardedBy
        private int h;
        private int i;
        private AtomicInteger j;

        @Nullable
        private Throwable k;

        /* JADX INFO: renamed from: com.facebook.datasource.b$a$a, reason: collision with other inner class name */
        private class C0410a implements c80<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f9037a;

            public C0410a(int i) {
                this.f9037a = i;
            }

            @Override // defpackage.c80
            public void a(y70<T> y70Var) {
                if (this.f9037a == 0) {
                    a.this.m(y70Var.getProgress());
                }
            }

            @Override // defpackage.c80
            public void b(y70<T> y70Var) {
                if (y70Var.a()) {
                    a.this.A(this.f9037a, y70Var);
                } else if (y70Var.isFinished()) {
                    a.this.z(this.f9037a, y70Var);
                }
            }

            @Override // defpackage.c80
            public void c(y70<T> y70Var) {
                a.this.z(this.f9037a, y70Var);
            }

            @Override // defpackage.c80
            public void d(y70<T> y70Var) {
            }
        }

        public a() {
            if (b.this.f9036b) {
                return;
            }
            t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void A(int i, y70<T> y70Var) {
            y(i, y70Var, y70Var.isFinished());
            if (y70Var == w()) {
                setResult(null, i == 0 && y70Var.isFinished());
            }
            x();
        }

        @Nullable
        private synchronized y70<T> B(int i, y70<T> y70Var) {
            if (y70Var == w()) {
                return null;
            }
            if (y70Var != v(i)) {
                return y70Var;
            }
            return u(i);
        }

        private void s(y70<T> y70Var) {
            if (y70Var != null) {
                y70Var.close();
            }
        }

        private void t() {
            if (this.j != null) {
                return;
            }
            synchronized (this) {
                if (this.j == null) {
                    this.j = new AtomicInteger(0);
                    int size = b.this.f9035a.size();
                    this.i = size;
                    this.h = size;
                    this.g = new ArrayList<>(size);
                    for (int i = 0; i < size; i++) {
                        y70<T> y70Var = (y70) ((er3) b.this.f9035a.get(i)).get();
                        this.g.add(y70Var);
                        y70Var.c(new C0410a(i), ps.a());
                        if (y70Var.a()) {
                            break;
                        }
                    }
                }
            }
        }

        @Nullable
        private synchronized y70<T> u(int i) {
            y70<T> y70Var;
            ArrayList<y70<T>> arrayList = this.g;
            y70Var = null;
            if (arrayList != null && i < arrayList.size()) {
                y70Var = this.g.set(i, null);
            }
            return y70Var;
        }

        @Nullable
        private synchronized y70<T> v(int i) {
            ArrayList<y70<T>> arrayList;
            arrayList = this.g;
            return (arrayList == null || i >= arrayList.size()) ? null : this.g.get(i);
        }

        @Nullable
        private synchronized y70<T> w() {
            return v(this.h);
        }

        private void x() {
            Throwable th;
            if (this.j.incrementAndGet() != this.i || (th = this.k) == null) {
                return;
            }
            k(th);
        }

        private void y(int i, y70<T> y70Var, boolean z) {
            synchronized (this) {
                int i2 = this.h;
                if (y70Var == v(i) && i != this.h) {
                    if (w() == null || (z && i < this.h)) {
                        this.h = i;
                    } else {
                        i = i2;
                    }
                    while (i2 > i) {
                        s(u(i2));
                        i2--;
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void z(int i, y70<T> y70Var) {
            s(B(i, y70Var));
            if (i == 0) {
                this.k = y70Var.b();
            }
            x();
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
        @Override // com.facebook.datasource.AbstractDataSource, defpackage.y70
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public synchronized boolean a() {
            /*
                r1 = this;
                monitor-enter(r1)
                com.facebook.datasource.b r0 = com.facebook.datasource.b.this     // Catch: java.lang.Throwable -> L1d
                boolean r0 = com.facebook.datasource.b.a(r0)     // Catch: java.lang.Throwable -> L1d
                if (r0 == 0) goto Lc
                r1.t()     // Catch: java.lang.Throwable -> L1d
            Lc:
                y70 r0 = r1.w()     // Catch: java.lang.Throwable -> L1d
                if (r0 == 0) goto L1a
                boolean r0 = r0.a()     // Catch: java.lang.Throwable -> L1d
                if (r0 == 0) goto L1a
                r0 = 1
                goto L1b
            L1a:
                r0 = 0
            L1b:
                monitor-exit(r1)
                return r0
            L1d:
                r0 = move-exception
                monitor-exit(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.datasource.b.a.a():boolean");
        }

        @Override // com.facebook.datasource.AbstractDataSource, defpackage.y70
        public boolean close() {
            if (b.this.f9036b) {
                t();
            }
            synchronized (this) {
                if (!super.close()) {
                    return false;
                }
                ArrayList<y70<T>> arrayList = this.g;
                this.g = null;
                if (arrayList == null) {
                    return true;
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    s(arrayList.get(i));
                }
                return true;
            }
        }

        @Override // com.facebook.datasource.AbstractDataSource, defpackage.y70
        @Nullable
        public synchronized T getResult() {
            y70<T> y70VarW;
            if (b.this.f9036b) {
                t();
            }
            y70VarW = w();
            return y70VarW != null ? y70VarW.getResult() : null;
        }
    }

    private b(List<er3<y70<T>>> list, boolean z) {
        kz2.c(!list.isEmpty(), "List of suppliers is empty!");
        this.f9035a = list;
        this.f9036b = z;
    }

    public static <T> b<T> c(List<er3<y70<T>>> list, boolean z) {
        return new b<>(list, z);
    }

    @Override // defpackage.er3
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public y70<T> get() {
        return new a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            return ql2.a(this.f9035a, ((b) obj).f9035a);
        }
        return false;
    }

    public int hashCode() {
        return this.f9035a.hashCode();
    }

    public String toString() {
        return ql2.d(this).b(LitePalParser.NODE_LIST, this.f9035a).toString();
    }
}
