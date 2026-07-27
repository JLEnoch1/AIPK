package defpackage;

import android.net.Uri;
import defpackage.c14;
import defpackage.sd3;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 implements ns0 {
    public static final ts0 d = new ts0() { // from class: r0
        @Override // defpackage.ts0
        public /* synthetic */ ns0[] a(Uri uri, Map map) {
            return ss0.a(this, uri, map);
        }

        @Override // defpackage.ts0
        public final ns0[] b() {
            return s0.f();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t0 f26048a = new t0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cq2 f26049b = new cq2(2786);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26050c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ns0[] f() {
        return new ns0[]{new s0()};
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        this.f26050c = false;
        this.f26048a.c();
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.f26048a.d(ps0Var, new c14.d(0, 1));
        ps0Var.s();
        ps0Var.p(new sd3.b(-9223372036854775807L));
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        int i = os0Var.read(this.f26049b.e(), 0, 2786);
        if (i == -1) {
            return -1;
        }
        this.f26049b.S(0);
        this.f26049b.R(i);
        if (!this.f26050c) {
            this.f26048a.f(0L, 4);
            this.f26050c = true;
        }
        this.f26048a.a(this.f26049b);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0040, code lost:
    
        if ((r4 - r3) < 8192) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0042, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
    
        r8.e();
        r4 = r4 + 1;
     */
    @Override // defpackage.ns0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean e(defpackage.os0 r8) throws java.io.IOException {
        /*
            r7 = this;
            cq2 r0 = new cq2
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L9:
            byte[] r4 = r0.e()
            r8.o(r4, r2, r1)
            r0.S(r2)
            int r4 = r0.I()
            r5 = 4801587(0x494433, float:6.728456E-39)
            if (r4 == r5) goto L5f
            r8.e()
            r8.k(r3)
            r4 = r3
        L23:
            r1 = 0
        L24:
            byte[] r5 = r0.e()
            r6 = 6
            r8.o(r5, r2, r6)
            r0.S(r2)
            int r5 = r0.L()
            r6 = 2935(0xb77, float:4.113E-42)
            if (r5 == r6) goto L47
            r8.e()
            int r4 = r4 + 1
            int r1 = r4 - r3
            r5 = 8192(0x2000, float:1.148E-41)
            if (r1 < r5) goto L43
            return r2
        L43:
            r8.k(r4)
            goto L23
        L47:
            r5 = 1
            int r1 = r1 + r5
            r6 = 4
            if (r1 < r6) goto L4d
            return r5
        L4d:
            byte[] r5 = r0.e()
            int r5 = defpackage.u0.g(r5)
            r6 = -1
            if (r5 != r6) goto L59
            return r2
        L59:
            int r5 = r5 + (-6)
            r8.k(r5)
            goto L24
        L5f:
            r4 = 3
            r0.T(r4)
            int r4 = r0.E()
            int r5 = r4 + 10
            int r3 = r3 + r5
            r8.k(r4)
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s0.e(os0):boolean");
    }

    @Override // defpackage.ns0
    public void release() {
    }
}
