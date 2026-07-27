package q2;

import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class n extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f13016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f13017b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f13021f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f13019d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f13020e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f13018c = new byte[1];

    public n(l lVar, o oVar) {
        this.f13016a = lVar;
        this.f13017b = oVar;
    }

    private void a() {
        if (this.f13019d) {
            return;
        }
        this.f13016a.b(this.f13017b);
        this.f13019d = true;
    }

    public void b() {
        a();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f13020e) {
            return;
        }
        this.f13016a.close();
        this.f13020e = true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f13018c) == -1) {
            return -1;
        }
        return this.f13018c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i6, int i7) {
        com.google.android.exoplayer2.util.a.g(!this.f13020e);
        a();
        int i8 = this.f13016a.read(bArr, i6, i7);
        if (i8 == -1) {
            return -1;
        }
        this.f13021f += (long) i8;
        return i8;
    }
}
