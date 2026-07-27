package defpackage;

import com.google.android.exoplayer2.x1;

/* JADX INFO: loaded from: classes3.dex */
public final class xo3 implements i22 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final px f27820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f27821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f27822c;
    private long d;
    private x1 e = x1.d;

    public xo3(px pxVar) {
        this.f27820a = pxVar;
    }

    public void a(long j) {
        this.f27822c = j;
        if (this.f27821b) {
            this.d = this.f27820a.c();
        }
    }

    @Override // defpackage.i22
    public x1 b() {
        return this.e;
    }

    public void c() {
        if (this.f27821b) {
            return;
        }
        this.d = this.f27820a.c();
        this.f27821b = true;
    }

    @Override // defpackage.i22
    public void d(x1 x1Var) {
        if (this.f27821b) {
            a(o());
        }
        this.e = x1Var;
    }

    public void e() {
        if (this.f27821b) {
            a(o());
            this.f27821b = false;
        }
    }

    @Override // defpackage.i22
    public long o() {
        long j = this.f27822c;
        if (!this.f27821b) {
            return j;
        }
        long jC = this.f27820a.c() - this.d;
        x1 x1Var = this.e;
        return j + (x1Var.f10256a == 1.0f ? p54.E0(jC) : x1Var.b(jC));
    }
}
