package i5;

import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f11247a = new byte[2];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f11248b = new byte[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f11249c = new byte[8];

    private void i(byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
    }

    public int a(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully(this.f11248b);
        return b(this.f11248b);
    }

    public int b(byte[] bArr) {
        return c(bArr, 0);
    }

    public int c(byte[] bArr, int i6) {
        return ((((bArr[i6 + 3] & 255) << 8) | (bArr[i6 + 2] & 255)) << 16) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8);
    }

    public long d(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully(this.f11249c);
        return f(this.f11249c, 0);
    }

    public long e(RandomAccessFile randomAccessFile, int i6) throws IOException {
        i(this.f11249c);
        randomAccessFile.readFully(this.f11249c, 0, i6);
        return f(this.f11249c, 0);
    }

    public long f(byte[] bArr, int i6) {
        if (bArr.length - i6 < 8) {
            i(this.f11249c);
        }
        System.arraycopy(bArr, i6, this.f11249c, 0, bArr.length < 8 ? bArr.length - i6 : 8);
        byte[] bArr2 = this.f11249c;
        return ((long) (bArr2[0] & 255)) | ((((((((((((((((long) (bArr2[7] & 255)) | 0) << 8) | ((long) (bArr2[6] & 255))) << 8) | ((long) (bArr2[5] & 255))) << 8) | ((long) (bArr2[4] & 255))) << 8) | ((long) (bArr2[3] & 255))) << 8) | ((long) (bArr2[2] & 255))) << 8) | ((long) (bArr2[1] & 255))) << 8);
    }

    public int g(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully(this.f11247a);
        return h(this.f11247a, 0);
    }

    public int h(byte[] bArr, int i6) {
        return ((bArr[i6 + 1] & 255) << 8) | (bArr[i6] & 255);
    }

    public void j(OutputStream outputStream, int i6) throws IOException {
        k(this.f11248b, 0, i6);
        outputStream.write(this.f11248b);
    }

    public void k(byte[] bArr, int i6, int i7) {
        bArr[i6 + 3] = (byte) (i7 >>> 24);
        bArr[i6 + 2] = (byte) (i7 >>> 16);
        bArr[i6 + 1] = (byte) (i7 >>> 8);
        bArr[i6] = (byte) (i7 & 255);
    }

    public void l(OutputStream outputStream, long j6) throws IOException {
        m(this.f11249c, 0, j6);
        outputStream.write(this.f11249c);
    }

    public void m(byte[] bArr, int i6, long j6) {
        bArr[i6 + 7] = (byte) (j6 >>> 56);
        bArr[i6 + 6] = (byte) (j6 >>> 48);
        bArr[i6 + 5] = (byte) (j6 >>> 40);
        bArr[i6 + 4] = (byte) (j6 >>> 32);
        bArr[i6 + 3] = (byte) (j6 >>> 24);
        bArr[i6 + 2] = (byte) (j6 >>> 16);
        bArr[i6 + 1] = (byte) (j6 >>> 8);
        bArr[i6] = (byte) (j6 & 255);
    }

    public void n(OutputStream outputStream, int i6) throws IOException {
        o(this.f11247a, 0, i6);
        outputStream.write(this.f11247a);
    }

    public void o(byte[] bArr, int i6, int i7) {
        bArr[i6 + 1] = (byte) (i7 >>> 8);
        bArr[i6] = (byte) (i7 & 255);
    }
}
