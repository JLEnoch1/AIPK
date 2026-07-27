package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class sn1 extends m02 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m02 f26275c;

    public sn1(m02 m02Var) {
        super(m02Var.e(), m02Var.b());
        this.f26275c = m02Var;
    }

    @Override // defpackage.m02
    public m02 a(int i, int i2, int i3, int i4) {
        return new sn1(this.f26275c.a(i, i2, i3, i4));
    }

    @Override // defpackage.m02
    public byte[] c() {
        byte[] bArrC = this.f26275c.c();
        int iE = e() * b();
        byte[] bArr = new byte[iE];
        for (int i = 0; i < iE; i++) {
            bArr[i] = (byte) (255 - (bArrC[i] & 255));
        }
        return bArr;
    }

    @Override // defpackage.m02
    public byte[] d(int i, byte[] bArr) {
        byte[] bArrD = this.f26275c.d(i, bArr);
        int iE = e();
        for (int i2 = 0; i2 < iE; i2++) {
            bArrD[i2] = (byte) (255 - (bArrD[i2] & 255));
        }
        return bArrD;
    }

    @Override // defpackage.m02
    public m02 f() {
        return this.f26275c;
    }

    @Override // defpackage.m02
    public boolean g() {
        return this.f26275c.g();
    }

    @Override // defpackage.m02
    public m02 h() {
        return new sn1(this.f26275c.h());
    }
}
