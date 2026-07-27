package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class re5 extends g25 {
    public re5(byte[] bArr, int i) {
        super(bArr, i);
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        byte[] bArrO = g25.o(this.f21429a, this.f21430b);
        int length = bArrO.length + 1;
        byte[] bArr = new byte[length];
        bArr[0] = (byte) this.f21430b;
        System.arraycopy(bArrO, 0, bArr, 1, length - 1);
        tg5Var.e(3, bArr);
    }

    @Override // defpackage.bh5
    public int k() {
        return wl5.a(this.f21429a.length + 1) + 1 + this.f21429a.length + 1;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return false;
    }

    public re5(byte[] bArr) {
        this(bArr, 0);
    }

    public re5(l65 l65Var) {
        super(l65Var.b().a("DER"), 0);
    }
}
