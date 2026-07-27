package defpackage;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class i12 extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22064a;

    public i12(@NonNull InputStream inputStream) {
        super(inputStream);
        this.f22064a = Integer.MIN_VALUE;
    }

    private long d(long j) {
        int i = this.f22064a;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    private void g(long j) {
        int i = this.f22064a;
        if (i == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.f22064a = (int) (((long) i) - j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int i = this.f22064a;
        return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        super.mark(i);
        this.f22064a = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (d(1L) == -1) {
            return -1;
        }
        int i = super.read();
        g(1L);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        super.reset();
        this.f22064a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long jD = d(j);
        if (jD == -1) {
            return 0L;
        }
        long jSkip = super.skip(jD);
        g(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
        int iD = (int) d(i2);
        if (iD == -1) {
            return -1;
        }
        int i3 = super.read(bArr, i, iD);
        g(i3);
        return i3;
    }
}
