package h1;

import c1.x;
import c1.y;
import com.google.android.exoplayer2.util.o;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f10802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f10803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f10804d;

    public b(long j6, long j7, long j8) {
        this.f10804d = j6;
        this.f10801a = j8;
        o oVar = new o();
        this.f10802b = oVar;
        o oVar2 = new o();
        this.f10803c = oVar2;
        oVar.a(0L);
        oVar2.a(j7);
    }

    public boolean a(long j6) {
        o oVar = this.f10802b;
        return j6 - oVar.b(oVar.c() - 1) < 100000;
    }

    @Override // h1.g
    public long b(long j6) {
        return this.f10802b.b(s0.f(this.f10803c, j6, true, true));
    }

    public void c(long j6, long j7) {
        if (a(j6)) {
            return;
        }
        this.f10802b.a(j6);
        this.f10803c.a(j7);
    }

    void d(long j6) {
        this.f10804d = j6;
    }

    @Override // h1.g
    public long e() {
        return this.f10801a;
    }

    @Override // c1.x
    public boolean f() {
        return true;
    }

    @Override // c1.x
    public x.a i(long j6) {
        int iF = s0.f(this.f10802b, j6, true, true);
        y yVar = new y(this.f10802b.b(iF), this.f10803c.b(iF));
        if (yVar.f3381a == j6 || iF == this.f10802b.c() - 1) {
            return new x.a(yVar);
        }
        int i6 = iF + 1;
        return new x.a(yVar, new y(this.f10802b.b(i6), this.f10803c.b(i6)));
    }

    @Override // c1.x
    public long j() {
        return this.f10804d;
    }
}
