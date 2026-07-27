package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class te0 implements os0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t70 f26475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f26476c;
    private long d;
    private int f;
    private int g;
    private byte[] e = new byte[65536];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f26474a = new byte[4096];

    static {
        zr0.a("goog.exo.extractor");
    }

    public te0(t70 t70Var, long j, long j2) {
        this.f26475b = t70Var;
        this.d = j;
        this.f26476c = j2;
    }

    private void h(int i) {
        if (i != -1) {
            this.d += (long) i;
        }
    }

    private void p(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, p54.q(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    private int q(byte[] bArr, int i, int i2) {
        int i3 = this.g;
        if (i3 == 0) {
            return 0;
        }
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.e, 0, bArr, i, iMin);
        u(iMin);
        return iMin;
    }

    private int r(byte[] bArr, int i, int i2, int i3, boolean z) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = this.f26475b.read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    private int s(int i) {
        int iMin = Math.min(this.g, i);
        u(iMin);
        return iMin;
    }

    private void u(int i) {
        int i2 = this.g - i;
        this.g = i2;
        this.f = 0;
        byte[] bArr = this.e;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.e = bArr2;
    }

    @Override // defpackage.os0
    public boolean c(byte[] bArr, int i, int i2, boolean z) throws IOException {
        if (!n(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override // defpackage.os0
    public void e() {
        this.f = 0;
    }

    @Override // defpackage.os0
    public boolean f(byte[] bArr, int i, int i2, boolean z) throws IOException {
        int iQ = q(bArr, i, i2);
        while (iQ < i2 && iQ != -1) {
            iQ = r(bArr, i, i2, iQ, z);
        }
        h(iQ);
        return iQ != -1;
    }

    @Override // defpackage.os0
    public long getLength() {
        return this.f26476c;
    }

    @Override // defpackage.os0
    public long getPosition() {
        return this.d;
    }

    @Override // defpackage.os0
    public long i() {
        return this.d + ((long) this.f);
    }

    @Override // defpackage.os0
    public void k(int i) throws IOException {
        n(i, false);
    }

    @Override // defpackage.os0
    public int l(byte[] bArr, int i, int i2) throws IOException {
        int iMin;
        p(i2);
        int i3 = this.g;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            iMin = r(this.e, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.g += iMin;
        } else {
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(this.e, this.f, bArr, i, iMin);
        this.f += iMin;
        return iMin;
    }

    @Override // defpackage.os0
    public void m(int i) throws IOException {
        t(i, false);
    }

    @Override // defpackage.os0
    public boolean n(int i, boolean z) throws IOException {
        p(i);
        int iR = this.g - this.f;
        while (iR < i) {
            iR = r(this.e, this.f, i, iR, z);
            if (iR == -1) {
                return false;
            }
            this.g = this.f + iR;
        }
        this.f += i;
        return true;
    }

    @Override // defpackage.os0
    public void o(byte[] bArr, int i, int i2) throws IOException {
        c(bArr, i, i2, false);
    }

    @Override // defpackage.os0, defpackage.t70
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int iQ = q(bArr, i, i2);
        if (iQ == 0) {
            iQ = r(bArr, i, i2, 0, true);
        }
        h(iQ);
        return iQ;
    }

    @Override // defpackage.os0
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        f(bArr, i, i2, false);
    }

    @Override // defpackage.os0
    public int skip(int i) throws IOException {
        int iS = s(i);
        if (iS == 0) {
            byte[] bArr = this.f26474a;
            iS = r(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        h(iS);
        return iS;
    }

    public boolean t(int i, boolean z) throws IOException {
        int iS = s(i);
        while (iS < i && iS != -1) {
            iS = r(this.f26474a, -iS, Math.min(i, this.f26474a.length + iS), iS, z);
        }
        h(iS);
        return iS != -1;
    }
}
