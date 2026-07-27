package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import defpackage.as;
import defpackage.bt3;
import defpackage.ds;
import defpackage.kw2;
import defpackage.mf;
import defpackage.p03;
import defpackage.p54;
import defpackage.q30;
import defpackage.s30;
import defpackage.v70;
import defpackage.x70;
import defpackage.xz3;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements x70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cache f10149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x70 f10150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final x70 f10151c;
    private final x70 d;
    private final as e;
    private final boolean f;
    private final boolean g;
    private final boolean h;

    @Nullable
    private Uri i;

    @Nullable
    private com.google.android.exoplayer2.upstream.a j;

    @Nullable
    private com.google.android.exoplayer2.upstream.a k;

    @Nullable
    private x70 l;
    private long m;
    private long n;
    private long o;

    @Nullable
    private ds p;
    private boolean q;
    private boolean r;
    private long s;
    private long t;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.upstream.cache.a$a, reason: collision with other inner class name */
    public interface InterfaceC0439a {
    }

    public a(Cache cache, @Nullable x70 x70Var, x70 x70Var2, @Nullable v70 v70Var, int i, @Nullable InterfaceC0439a interfaceC0439a) {
        this(cache, x70Var, x70Var2, v70Var, i, interfaceC0439a, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void h() throws IOException {
        x70 x70Var = this.l;
        if (x70Var == null) {
            return;
        }
        try {
            x70Var.close();
        } finally {
            this.k = null;
            this.l = null;
            ds dsVar = this.p;
            if (dsVar != null) {
                this.f10149a.c(dsVar);
                this.p = null;
            }
        }
    }

    private static Uri p(Cache cache, String str, Uri uri) {
        Uri uriB = q30.b(cache.b(str));
        return uriB != null ? uriB : uri;
    }

    private void q(Throwable th) {
        if (s() || (th instanceof Cache.CacheException)) {
            this.q = true;
        }
    }

    private boolean r() {
        return this.l == this.d;
    }

    private boolean s() {
        return this.l == this.f10150b;
    }

    private boolean t() {
        return !s();
    }

    private boolean u() {
        return this.l == this.f10151c;
    }

    private void v() {
    }

    private void w(int i) {
    }

    private void x(com.google.android.exoplayer2.upstream.a aVar, boolean z) throws IOException {
        ds dsVarF;
        long jMin;
        com.google.android.exoplayer2.upstream.a aVarA;
        x70 x70Var;
        String str = (String) p54.j(aVar.i);
        if (this.r) {
            dsVarF = null;
        } else if (this.f) {
            try {
                dsVarF = this.f10149a.f(str, this.n, this.o);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            dsVarF = this.f10149a.d(str, this.n, this.o);
        }
        if (dsVarF == null) {
            x70Var = this.d;
            aVarA = aVar.a().h(this.n).g(this.o).a();
        } else if (dsVarF.d) {
            Uri uriFromFile = Uri.fromFile((File) p54.j(dsVarF.e));
            long j = dsVarF.f20261b;
            long j2 = this.n - j;
            long jMin2 = dsVarF.f20262c - j2;
            long j3 = this.o;
            if (j3 != -1) {
                jMin2 = Math.min(jMin2, j3);
            }
            aVarA = aVar.a().i(uriFromFile).k(j).h(j2).g(jMin2).a();
            x70Var = this.f10150b;
        } else {
            if (dsVarF.d()) {
                jMin = this.o;
            } else {
                jMin = dsVarF.f20262c;
                long j4 = this.o;
                if (j4 != -1) {
                    jMin = Math.min(jMin, j4);
                }
            }
            aVarA = aVar.a().h(this.n).g(jMin).a();
            x70Var = this.f10151c;
            if (x70Var == null) {
                x70Var = this.d;
                this.f10149a.c(dsVarF);
                dsVarF = null;
            }
        }
        this.t = (this.r || x70Var != this.d) ? LocationRequestCompat.PASSIVE_INTERVAL : this.n + 102400;
        if (z) {
            mf.g(r());
            if (x70Var == this.d) {
                return;
            }
            try {
                h();
            } finally {
            }
        }
        if (dsVarF != null && dsVarF.c()) {
            this.p = dsVarF;
        }
        this.l = x70Var;
        this.k = aVarA;
        this.m = 0L;
        long jA = x70Var.a(aVarA);
        s30 s30Var = new s30();
        if (aVarA.h == -1 && jA != -1) {
            this.o = jA;
            s30.g(s30Var, this.n + jA);
        }
        if (t()) {
            Uri uri = x70Var.getUri();
            this.i = uri;
            s30.h(s30Var, aVar.f10131a.equals(uri) ^ true ? this.i : null);
        }
        if (u()) {
            this.f10149a.h(str, s30Var);
        }
    }

    private void y(String str) throws IOException {
        this.o = 0L;
        if (u()) {
            s30 s30Var = new s30();
            s30.g(s30Var, this.n);
            this.f10149a.h(str, s30Var);
        }
    }

    private int z(com.google.android.exoplayer2.upstream.a aVar) {
        if (this.g && this.q) {
            return 0;
        }
        return (this.h && aVar.h == -1) ? 1 : -1;
    }

    @Override // defpackage.x70
    public long a(com.google.android.exoplayer2.upstream.a aVar) throws IOException {
        try {
            String strA = this.e.a(aVar);
            com.google.android.exoplayer2.upstream.a aVarA = aVar.a().f(strA).a();
            this.j = aVarA;
            this.i = p(this.f10149a, strA, aVarA.f10131a);
            this.n = aVar.g;
            int iZ = z(aVar);
            boolean z = iZ != -1;
            this.r = z;
            if (z) {
                w(iZ);
            }
            if (this.r) {
                this.o = -1L;
            } else {
                long jA = q30.a(this.f10149a.b(strA));
                this.o = jA;
                if (jA != -1) {
                    long j = jA - aVar.g;
                    this.o = j;
                    if (j < 0) {
                        throw new DataSourceException(2008);
                    }
                }
            }
            long jMin = aVar.h;
            if (jMin != -1) {
                long j2 = this.o;
                if (j2 != -1) {
                    jMin = Math.min(j2, jMin);
                }
                this.o = jMin;
            }
            long j3 = this.o;
            if (j3 > 0 || j3 == -1) {
                x(aVarA, false);
            }
            long j4 = aVar.h;
            return j4 != -1 ? j4 : this.o;
        } catch (Throwable th) {
            q(th);
            throw th;
        }
    }

    @Override // defpackage.x70
    public void close() throws IOException {
        this.j = null;
        this.i = null;
        this.n = 0L;
        v();
        try {
            h();
        } catch (Throwable th) {
            q(th);
            throw th;
        }
    }

    @Override // defpackage.x70
    public Map<String, List<String>> d() {
        return t() ? this.d.d() : Collections.emptyMap();
    }

    @Override // defpackage.x70
    public void g(xz3 xz3Var) {
        mf.e(xz3Var);
        this.f10150b.g(xz3Var);
        this.d.g(xz3Var);
    }

    @Override // defpackage.x70
    @Nullable
    public Uri getUri() {
        return this.i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0079 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:9:0x001e, B:11:0x0026, B:12:0x002a, B:14:0x003a, B:16:0x0040, B:17:0x0046, B:19:0x0057, B:20:0x005b, B:22:0x0061, B:24:0x0067, B:26:0x006d, B:27:0x0079, B:33:0x0085), top: B:38:0x001e }] */
    @Override // defpackage.t70
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int read(byte[] r13, int r14, int r15) throws java.io.IOException {
        /*
            r12 = this;
            r0 = 0
            if (r15 != 0) goto L4
            return r0
        L4:
            long r1 = r12.o
            r3 = -1
            r4 = 0
            int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r6 != 0) goto Le
            return r3
        Le:
            com.google.android.exoplayer2.upstream.a r1 = r12.j
            java.lang.Object r1 = defpackage.mf.e(r1)
            com.google.android.exoplayer2.upstream.a r1 = (com.google.android.exoplayer2.upstream.a) r1
            com.google.android.exoplayer2.upstream.a r2 = r12.k
            java.lang.Object r2 = defpackage.mf.e(r2)
            com.google.android.exoplayer2.upstream.a r2 = (com.google.android.exoplayer2.upstream.a) r2
            long r6 = r12.n     // Catch: java.lang.Throwable -> L90
            long r8 = r12.t     // Catch: java.lang.Throwable -> L90
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 < 0) goto L2a
            r6 = 1
            r12.x(r1, r6)     // Catch: java.lang.Throwable -> L90
        L2a:
            x70 r6 = r12.l     // Catch: java.lang.Throwable -> L90
            java.lang.Object r6 = defpackage.mf.e(r6)     // Catch: java.lang.Throwable -> L90
            x70 r6 = (defpackage.x70) r6     // Catch: java.lang.Throwable -> L90
            int r6 = r6.read(r13, r14, r15)     // Catch: java.lang.Throwable -> L90
            r7 = -1
            if (r6 == r3) goto L5b
            boolean r13 = r12.s()     // Catch: java.lang.Throwable -> L90
            if (r13 == 0) goto L46
            long r13 = r12.s     // Catch: java.lang.Throwable -> L90
            long r0 = (long) r6     // Catch: java.lang.Throwable -> L90
            long r13 = r13 + r0
            r12.s = r13     // Catch: java.lang.Throwable -> L90
        L46:
            long r13 = r12.n     // Catch: java.lang.Throwable -> L90
            long r0 = (long) r6     // Catch: java.lang.Throwable -> L90
            long r13 = r13 + r0
            r12.n = r13     // Catch: java.lang.Throwable -> L90
            long r13 = r12.m     // Catch: java.lang.Throwable -> L90
            long r13 = r13 + r0
            r12.m = r13     // Catch: java.lang.Throwable -> L90
            long r13 = r12.o     // Catch: java.lang.Throwable -> L90
            int r15 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r15 == 0) goto L84
            long r13 = r13 - r0
            r12.o = r13     // Catch: java.lang.Throwable -> L90
            goto L84
        L5b:
            boolean r3 = r12.t()     // Catch: java.lang.Throwable -> L90
            if (r3 == 0) goto L79
            long r2 = r2.h     // Catch: java.lang.Throwable -> L90
            int r9 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r9 == 0) goto L6d
            long r9 = r12.m     // Catch: java.lang.Throwable -> L90
            int r11 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r11 >= 0) goto L79
        L6d:
            java.lang.String r13 = r1.i     // Catch: java.lang.Throwable -> L90
            java.lang.Object r13 = defpackage.p54.j(r13)     // Catch: java.lang.Throwable -> L90
            java.lang.String r13 = (java.lang.String) r13     // Catch: java.lang.Throwable -> L90
            r12.y(r13)     // Catch: java.lang.Throwable -> L90
            goto L84
        L79:
            long r2 = r12.o     // Catch: java.lang.Throwable -> L90
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 > 0) goto L85
            int r4 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r4 != 0) goto L84
            goto L85
        L84:
            return r6
        L85:
            r12.h()     // Catch: java.lang.Throwable -> L90
            r12.x(r1, r0)     // Catch: java.lang.Throwable -> L90
            int r13 = r12.read(r13, r14, r15)     // Catch: java.lang.Throwable -> L90
            return r13
        L90:
            r13 = move-exception
            r12.q(r13)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.a.read(byte[], int, int):int");
    }

    public a(Cache cache, @Nullable x70 x70Var, x70 x70Var2, @Nullable v70 v70Var, int i, @Nullable InterfaceC0439a interfaceC0439a, @Nullable as asVar) {
        this(cache, x70Var, x70Var2, v70Var, asVar, i, null, 0, interfaceC0439a);
    }

    private a(Cache cache, @Nullable x70 x70Var, x70 x70Var2, @Nullable v70 v70Var, @Nullable as asVar, int i, @Nullable PriorityTaskManager priorityTaskManager, int i2, @Nullable InterfaceC0439a interfaceC0439a) {
        this.f10149a = cache;
        this.f10150b = x70Var2;
        this.e = asVar == null ? as.f1901a : asVar;
        this.f = (i & 1) != 0;
        this.g = (i & 2) != 0;
        this.h = (i & 4) != 0;
        if (x70Var != null) {
            x70Var = priorityTaskManager != null ? new p03(x70Var, priorityTaskManager, i2) : x70Var;
            this.d = x70Var;
            this.f10151c = v70Var != null ? new bt3(x70Var, v70Var) : null;
        } else {
            this.d = kw2.f23741a;
            this.f10151c = null;
        }
    }
}
