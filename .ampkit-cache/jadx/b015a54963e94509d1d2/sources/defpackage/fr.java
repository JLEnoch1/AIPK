package defpackage;

import android.media.MediaDataSource;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes6.dex */
@RequiresApi(23)
public final class fr extends MediaDataSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f20889a;

    public fr(byte[] bArr) {
        pn1.f(bArr, "data");
        this.f20889a = bArr;
    }

    private final int b(int i, long j) {
        long length = i;
        long j2 = j + length;
        byte[] bArr = this.f20889a;
        if (j2 > bArr.length) {
            length -= j2 - ((long) bArr.length);
        }
        return (int) length;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
    }

    @Override // android.media.MediaDataSource
    public synchronized long getSize() {
        return this.f20889a.length;
    }

    @Override // android.media.MediaDataSource
    public synchronized int readAt(long j, byte[] bArr, int i, int i2) {
        pn1.f(bArr, "buffer");
        if (j >= this.f20889a.length) {
            return -1;
        }
        int iB = b(i2, j);
        System.arraycopy(this.f20889a, (int) j, bArr, i, iB);
        return iB;
    }
}
