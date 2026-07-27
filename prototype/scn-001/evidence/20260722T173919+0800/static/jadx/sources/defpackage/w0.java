package defpackage;

import android.net.Uri;
import defpackage.c14;
import defpackage.sd3;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 implements ns0 {
    public static final ts0 d = new ts0() { // from class: v0
        @Override // defpackage.ts0
        public /* synthetic */ ns0[] a(Uri uri, Map map) {
            return ss0.a(this, uri, map);
        }

        @Override // defpackage.ts0
        public final ns0[] b() {
            return w0.f();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x0 f27258a = new x0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cq2 f27259b = new cq2(16384);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27260c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ns0[] f() {
        return new ns0[]{new w0()};
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        this.f27260c = false;
        this.f27258a.c();
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.f27258a.d(ps0Var, new c14.d(0, 1));
        ps0Var.s();
        ps0Var.p(new sd3.b(-9223372036854775807L));
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        int i = os0Var.read(this.f27259b.e(), 0, 16384);
        if (i == -1) {
            return -1;
        }
        this.f27259b.S(0);
        this.f27259b.R(i);
        if (!this.f27260c) {
            this.f27258a.f(0L, 4);
            this.f27260c = true;
        }
        this.f27258a.a(this.f27259b);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        r9.e();
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
    
        if ((r4 - r3) < 8192) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
    
        return false;
     */
    @Override // defpackage.ns0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean e(defpackage.os0 r9) throws java.io.IOException {
        /*
            r8 = this;
            cq2 r0 = new cq2
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L9:
            byte[] r4 = r0.e()
            r9.o(r4, r2, r1)
            r0.S(r2)
            int r4 = r0.I()
            r5 = 4801587(0x494433, float:6.728456E-39)
            if (r4 == r5) goto L65
            r9.e()
            r9.k(r3)
            r4 = r3
        L23:
            r1 = 0
        L24:
            byte[] r5 = r0.e()
            r6 = 7
            r9.o(r5, r2, r6)
            r0.S(r2)
            int r5 = r0.L()
            r6 = 44096(0xac40, float:6.1792E-41)
            if (r5 == r6) goto L4d
            r6 = 44097(0xac41, float:6.1793E-41)
            if (r5 == r6) goto L4d
            r9.e()
            int r4 = r4 + 1
            int r1 = r4 - r3
            r5 = 8192(0x2000, float:1.148E-41)
            if (r1 < r5) goto L49
            return r2
        L49:
            r9.k(r4)
            goto L23
        L4d:
            r6 = 1
            int r1 = r1 + r6
            r7 = 4
            if (r1 < r7) goto L53
            return r6
        L53:
            byte[] r6 = r0.e()
            int r5 = defpackage.y0.e(r6, r5)
            r6 = -1
            if (r5 != r6) goto L5f
            return r2
        L5f:
            int r5 = r5 + (-7)
            r9.k(r5)
            goto L24
        L65:
            r4 = 3
            r0.T(r4)
            int r4 = r0.E()
            int r5 = r4 + 10
            int r3 = r3 + r5
            r9.k(r4)
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w0.e(os0):boolean");
    }

    @Override // defpackage.ns0
    public void release() {
    }
}
