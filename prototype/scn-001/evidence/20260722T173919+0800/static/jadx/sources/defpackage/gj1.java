package defpackage;

import android.graphics.drawable.Animatable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class gj1 extends qk<xi1> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bc2 f21585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mj1 f21586c;
    private final kj1 d;

    public gj1(bc2 bc2Var, mj1 mj1Var, kj1 kj1Var) {
        this.f21585b = bc2Var;
        this.f21586c = mj1Var;
        this.d = kj1Var;
    }

    private void j(long j) {
        this.f21586c.v(false);
        this.f21586c.p(j);
        this.d.o(this.f21586c, 2);
    }

    @Override // defpackage.qk, defpackage.s40
    public void b(String str, Throwable th) {
        long jNow = this.f21585b.now();
        this.f21586c.e(jNow);
        this.f21586c.g(str);
        this.d.p(this.f21586c, 5);
        j(jNow);
    }

    @Override // defpackage.qk, defpackage.s40
    public void c(String str) {
        super.c(str);
        long jNow = this.f21585b.now();
        int iA = this.f21586c.a();
        if (iA != 3 && iA != 5) {
            this.f21586c.d(jNow);
            this.f21586c.g(str);
            this.d.p(this.f21586c, 4);
        }
        j(jNow);
    }

    @Override // defpackage.qk, defpackage.s40
    public void e(String str, Object obj) {
        long jNow = this.f21585b.now();
        this.f21586c.i(jNow);
        this.f21586c.g(str);
        this.f21586c.c(obj);
        this.d.p(this.f21586c, 0);
        k(jNow);
    }

    @Override // defpackage.qk, defpackage.s40
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(String str, @Nullable xi1 xi1Var, @Nullable Animatable animatable) {
        long jNow = this.f21585b.now();
        this.f21586c.f(jNow);
        this.f21586c.n(jNow);
        this.f21586c.g(str);
        this.f21586c.j(xi1Var);
        this.d.p(this.f21586c, 3);
    }

    @Override // defpackage.qk, defpackage.s40
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void a(String str, @Nullable xi1 xi1Var) {
        this.f21586c.h(this.f21585b.now());
        this.f21586c.g(str);
        this.f21586c.j(xi1Var);
        this.d.p(this.f21586c, 2);
    }

    public void k(long j) {
        this.f21586c.v(true);
        this.f21586c.u(j);
        this.d.o(this.f21586c, 1);
    }
}
