package defpackage;

import com.facebook.common.memory.PooledByteBuffer;
import java.io.InputStream;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@NotThreadSafe
public class ey2 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final PooledByteBuffer f20636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f20637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f20638c;

    public ey2(PooledByteBuffer pooledByteBuffer) {
        kz2.b(!pooledByteBuffer.isClosed());
        this.f20636a = (PooledByteBuffer) kz2.g(pooledByteBuffer);
        this.f20637b = 0;
        this.f20638c = 0;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f20636a.size() - this.f20637b;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f20638c = this.f20637b;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (available() <= 0) {
            return -1;
        }
        PooledByteBuffer pooledByteBuffer = this.f20636a;
        int i = this.f20637b;
        this.f20637b = i + 1;
        return pooledByteBuffer.c(i) & 255;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.f20637b = this.f20638c;
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        kz2.b(j >= 0);
        int iMin = Math.min((int) j, available());
        this.f20637b += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            int iAvailable = available();
            if (iAvailable <= 0) {
                return -1;
            }
            if (i2 <= 0) {
                return 0;
            }
            int iMin = Math.min(iAvailable, i2);
            this.f20636a.a(this.f20637b, bArr, i, iMin);
            this.f20637b += iMin;
            return iMin;
        }
        throw new ArrayIndexOutOfBoundsException("length=" + bArr.length + "; regionStart=" + i + "; regionLength=" + i2);
    }
}
