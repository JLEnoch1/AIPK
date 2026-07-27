package defpackage;

import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.v0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class tq implements rd1 {
    private static final my2 d = new my2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    final ns0 f26556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v0 f26557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final wx3 f26558c;

    public tq(ns0 ns0Var, v0 v0Var, wx3 wx3Var) {
        this.f26556a = ns0Var;
        this.f26557b = v0Var;
        this.f26558c = wx3Var;
    }

    @Override // defpackage.rd1
    public boolean a(os0 os0Var) throws IOException {
        return this.f26556a.d(os0Var, d) == 0;
    }

    @Override // defpackage.rd1
    public void b() {
        this.f26556a.a(0L, 0L);
    }

    @Override // defpackage.rd1
    public void c(ps0 ps0Var) {
        this.f26556a.c(ps0Var);
    }

    @Override // defpackage.rd1
    public boolean d() {
        ns0 ns0Var = this.f26556a;
        return (ns0Var instanceof b14) || (ns0Var instanceof k21);
    }

    @Override // defpackage.rd1
    public boolean e() {
        ns0 ns0Var = this.f26556a;
        return (ns0Var instanceof m5) || (ns0Var instanceof s0) || (ns0Var instanceof w0) || (ns0Var instanceof gc2);
    }

    @Override // defpackage.rd1
    public rd1 f() {
        ns0 gc2Var;
        mf.g(!d());
        ns0 ns0Var = this.f26556a;
        if (ns0Var instanceof ld4) {
            gc2Var = new ld4(this.f26557b.f10201c, this.f26558c);
        } else if (ns0Var instanceof m5) {
            gc2Var = new m5();
        } else if (ns0Var instanceof s0) {
            gc2Var = new s0();
        } else if (ns0Var instanceof w0) {
            gc2Var = new w0();
        } else {
            if (!(ns0Var instanceof gc2)) {
                throw new IllegalStateException("Unexpected extractor type for recreation: " + this.f26556a.getClass().getSimpleName());
            }
            gc2Var = new gc2();
        }
        return new tq(gc2Var, this.f26557b, this.f26558c);
    }
}
