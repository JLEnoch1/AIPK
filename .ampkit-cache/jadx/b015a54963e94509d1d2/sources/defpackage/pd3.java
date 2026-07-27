package defpackage;

import defpackage.c14;

/* JADX INFO: loaded from: classes3.dex */
public final class pd3 implements c14 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final od3 f25214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cq2 f25215b = new cq2(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25216c;
    private int d;
    private boolean e;
    private boolean f;

    public pd3(od3 od3Var) {
        this.f25214a = od3Var;
    }

    @Override // defpackage.c14
    public void a(cq2 cq2Var, int i) {
        boolean z = (i & 1) != 0;
        int iF = z ? cq2Var.f() + cq2Var.F() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            cq2Var.S(iF);
            this.d = 0;
        }
        while (cq2Var.a() > 0) {
            int i2 = this.d;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iF2 = cq2Var.F();
                    cq2Var.S(cq2Var.f() - 1);
                    if (iF2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(cq2Var.a(), 3 - this.d);
                cq2Var.j(this.f25215b.e(), this.d, iMin);
                int i3 = this.d + iMin;
                this.d = i3;
                if (i3 == 3) {
                    this.f25215b.S(0);
                    this.f25215b.R(3);
                    this.f25215b.T(1);
                    int iF3 = this.f25215b.F();
                    int iF4 = this.f25215b.F();
                    this.e = (iF3 & 128) != 0;
                    this.f25216c = (((iF3 & 15) << 8) | iF4) + 3;
                    int iB = this.f25215b.b();
                    int i4 = this.f25216c;
                    if (iB < i4) {
                        this.f25215b.c(Math.min(4098, Math.max(i4, this.f25215b.b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(cq2Var.a(), this.f25216c - this.d);
                cq2Var.j(this.f25215b.e(), this.d, iMin2);
                int i5 = this.d + iMin2;
                this.d = i5;
                int i6 = this.f25216c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        this.f25215b.R(i6);
                    } else {
                        if (p54.t(this.f25215b.e(), 0, this.f25216c, -1) != 0) {
                            this.f = true;
                            return;
                        }
                        this.f25215b.R(this.f25216c - 4);
                    }
                    this.f25215b.S(0);
                    this.f25214a.a(this.f25215b);
                    this.d = 0;
                }
            }
        }
    }

    @Override // defpackage.c14
    public void b(wx3 wx3Var, ps0 ps0Var, c14.d dVar) {
        this.f25214a.b(wx3Var, ps0Var, dVar);
        this.f = true;
    }

    @Override // defpackage.c14
    public void c() {
        this.f = true;
    }
}
