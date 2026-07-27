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
    */
    public boolean e(os0 os0Var) throws IOException {
        cq2 cq2Var = new cq2(10);
        int i = 0;
        while (true) {
            os0Var.o(cq2Var.e(), 0, 10);
            cq2Var.S(0);
            if (cq2Var.I() != 4801587) {
                break;
            }
            cq2Var.T(3);
            int iE = cq2Var.E();
            i += iE + 10;
            os0Var.k(iE);
        }
        os0Var.e();
        os0Var.k(i);
        int i2 = i;
        while (true) {
            int i3 = 0;
            while (true) {
                os0Var.o(cq2Var.e(), 0, 6);
                cq2Var.S(0);
                if (cq2Var.L() != 2935) {
                    break;
                }
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                int iG = u0.g(cq2Var.e());
                if (iG == -1) {
                    return false;
                }
                os0Var.k(iG - 6);
            }
            os0Var.k(i2);
        }
    }

    @Override // defpackage.ns0
    public void release() {
    }
}
