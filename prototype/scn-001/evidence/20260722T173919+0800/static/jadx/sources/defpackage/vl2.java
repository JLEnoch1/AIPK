package defpackage;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes3.dex */
public class vl2 implements ns0 {
    public static final ts0 d = new ts0() { // from class: ul2
        @Override // defpackage.ts0
        public /* synthetic */ ns0[] a(Uri uri, Map map) {
            return ss0.a(this, uri, map);
        }

        @Override // defpackage.ts0
        public final ns0[] b() {
            return vl2.f();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ps0 f27149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private aq3 f27150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27151c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ns0[] f() {
        return new ns0[]{new vl2()};
    }

    private static cq2 g(cq2 cq2Var) {
        cq2Var.S(0);
        return cq2Var;
    }

    @EnsuresNonNullIf(expression = {"streamReader"}, result = true)
    private boolean h(os0 os0Var) throws IOException {
        xl2 xl2Var = new xl2();
        if (xl2Var.a(os0Var, true) && (xl2Var.f27798b & 2) == 2) {
            int iMin = Math.min(xl2Var.i, 8);
            cq2 cq2Var = new cq2(iMin);
            os0Var.o(cq2Var.e(), 0, iMin);
            if (dy0.p(g(cq2Var))) {
                this.f27150b = new dy0();
            } else if (xa4.r(g(cq2Var))) {
                this.f27150b = new xa4();
            } else if (so2.o(g(cq2Var))) {
                this.f27150b = new so2();
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        aq3 aq3Var = this.f27150b;
        if (aq3Var != null) {
            aq3Var.m(j, j2);
        }
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.f27149a = ps0Var;
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        mf.i(this.f27149a);
        if (this.f27150b == null) {
            if (!h(os0Var)) {
                throw ParserException.createForMalformedContainer("Failed to determine bitstream type", null);
            }
            os0Var.e();
        }
        if (!this.f27151c) {
            cz3 cz3VarF = this.f27149a.f(0, 1);
            this.f27149a.s();
            this.f27150b.d(this.f27149a, cz3VarF);
            this.f27151c = true;
        }
        return this.f27150b.g(os0Var, my2Var);
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) throws IOException {
        try {
            return h(os0Var);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // defpackage.ns0
    public void release() {
    }
}
