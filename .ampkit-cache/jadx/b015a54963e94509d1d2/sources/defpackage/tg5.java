package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class tg5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f26490a;

    public class a extends tg5 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f26491b;

        public a(tg5 tg5Var, OutputStream outputStream) {
            super(outputStream);
            this.f26491b = true;
        }

        @Override // defpackage.tg5
        public void b(int i) throws IOException {
            if (this.f26491b) {
                this.f26491b = false;
            } else {
                this.f26490a.write(i);
            }
        }
    }

    public tg5(OutputStream outputStream) {
        this.f26490a = outputStream;
    }

    public tg5 a() {
        return new rt4(this.f26490a);
    }

    public void b(int i) throws IOException {
        this.f26490a.write(i);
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
        this.f26490a.write(bArr, i3, 5 - i3);
    }

    public void d(int i, int i2, byte[] bArr) throws IOException {
        c(i, i2);
        i(bArr.length);
        this.f26490a.write(bArr);
    }

    public void e(int i, byte[] bArr) throws IOException {
        b(i);
        i(bArr.length);
        this.f26490a.write(bArr);
    }

    public void f(l65 l65Var) throws IOException {
        if (l65Var == null) {
            throw new IOException("null object detected");
        }
        l65Var.b().i(this);
    }

    public void g(bh5 bh5Var) {
        bh5Var.i(new a(this, this.f26490a));
    }

    public tg5 h() {
        return new ud5(this.f26490a);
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
