package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class nd5 extends g25 {
    public nd5(byte[] bArr, int i) {
        super(bArr, i);
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        byte[] bArr = this.f21429a;
        int length = bArr.length + 1;
        byte[] bArr2 = new byte[length];
        bArr2[0] = (byte) this.f21430b;
        System.arraycopy(bArr, 0, bArr2, 1, length - 1);
        tg5Var.e(3, bArr2);
    }

    @Override // defpackage.bh5
    public int k() {
        return wl5.a(this.f21429a.length + 1) + 1 + this.f21429a.length + 1;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return false;
    }
}
