package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class sg5 extends ck5 {
    public static final byte[] e = new byte[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26194c;
    public int d;

    public sg5(InputStream inputStream, int i) {
        super(inputStream, i);
        if (i < 0) {
            throw new IllegalArgumentException("negative lengths not allowed");
        }
        this.f26194c = i;
        this.d = i;
        if (i == 0) {
            m(true);
        }
    }

    @Override // defpackage.ck5
    public int h() {
        return this.d;
    }

    public byte[] q() throws EOFException {
        int i = this.d;
        if (i == 0) {
            return e;
        }
        byte[] bArr = new byte[i];
        int iA = i - wp4.a(this.f2515a, bArr);
        this.d = iA;
        if (iA == 0) {
            m(true);
            return bArr;
        }
        StringBuilder sbA = ko4.a("DEF length ");
        sbA.append(this.f26194c);
        sbA.append(" object truncated by ");
        sbA.append(this.d);
        throw new EOFException(sbA.toString());
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.d == 0) {
            return -1;
        }
        int i = this.f2515a.read();
        if (i >= 0) {
            int i2 = this.d - 1;
            this.d = i2;
            if (i2 == 0) {
                m(true);
            }
            return i;
        }
        StringBuilder sbA = ko4.a("DEF length ");
        sbA.append(this.f26194c);
        sbA.append(" object truncated by ");
        sbA.append(this.d);
        throw new EOFException(sbA.toString());
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.d;
        if (i3 == 0) {
            return -1;
        }
        int i4 = this.f2515a.read(bArr, i, Math.min(i2, i3));
        if (i4 >= 0) {
            int i5 = this.d - i4;
            this.d = i5;
            if (i5 == 0) {
                m(true);
            }
            return i4;
        }
        StringBuilder sbA = ko4.a("DEF length ");
        sbA.append(this.f26194c);
        sbA.append(" object truncated by ");
        sbA.append(this.d);
        throw new EOFException(sbA.toString());
    }
}
