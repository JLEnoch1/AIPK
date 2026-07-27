package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class pd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f25217a;

    public class a extends pd5 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f25218b;

        public a(pd5 pd5Var, OutputStream outputStream) {
            super(outputStream);
            this.f25218b = true;
        }

        @Override // defpackage.pd5
        public void b(int i) throws IOException {
            if (this.f25218b) {
                this.f25218b = false;
            } else {
                this.f25217a.write(i);
            }
        }
    }

    public pd5(OutputStream outputStream) {
        this.f25217a = outputStream;
    }

    public pd5 a() {
        return new bj5(this.f25217a);
    }

    public void b(int i) throws IOException {
        this.f25217a.write(i);
    }

    public void c(int i, int i2) throws IOException {
        if (i2 < 31) {
            b(i | i2);
            return;
        }
        b(i | 31);
        if (i2 < 128) {
            b(i2);
            return;
        }
        byte[] bArr = new byte[5];
        int i3 = 4;
        bArr[4] = (byte) (i2 & 127);
        do {
            i2 >>= 7;
            i3--;
            bArr[i3] = (byte) ((i2 & 127) | 128);
        } while (i2 > 127);
        this.f25217a.write(bArr, i3, 5 - i3);
    }

    public void d(int i, int i2, byte[] bArr) throws IOException {
        c(i, i2);
        i(bArr.length);
        this.f25217a.write(bArr);
    }

    public void e(int i, byte[] bArr) throws IOException {
        b(i);
        i(bArr.length);
        this.f25217a.write(bArr);
    }

    public void f(wx4 wx4Var) {
        if (wx4Var == null) {
            throw new IOException("null object detected");
        }
        wx4Var.b().g(this);
    }

    public void g(vd5 vd5Var) {
        vd5Var.g(new a(this, this.f25217a));
    }

    public pd5 h() {
        return new n65(this.f25217a);
    }

    public void i(int i) throws IOException {
        if (i <= 127) {
            b((byte) i);
            return;
        }
        int i2 = i;
        int i3 = 1;
        while (true) {
            i2 >>>= 8;
            if (i2 == 0) {
                break;
            } else {
                i3++;
            }
        }
        b((byte) (i3 | 128));
        for (int i4 = (i3 - 1) * 8; i4 >= 0; i4 -= 8) {
            b((byte) (i >> i4));
        }
    }
}
