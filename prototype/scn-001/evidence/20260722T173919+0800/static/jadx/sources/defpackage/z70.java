package defpackage;

import com.google.android.exoplayer2.upstream.a;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class z70 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x70 f28637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f28638b;
    private long f;
    private boolean d = false;
    private boolean e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f28639c = new byte[1];

    public z70(x70 x70Var, a aVar) {
        this.f28637a = x70Var;
        this.f28638b = aVar;
    }

    private void h() throws IOException {
        if (this.d) {
            return;
        }
        this.f28637a.a(this.f28638b);
        this.d = true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.e) {
            return;
        }
        this.f28637a.close();
        this.e = true;
    }

    public void q() throws IOException {
        h();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f28639c) == -1) {
            return -1;
        }
        return this.f28639c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        mf.g(!this.e);
        h();
        int i3 = this.f28637a.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        this.f += (long) i3;
        return i3;
    }
}
