package q2;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f12998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f12999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f13001d;

    public h0(l lVar, j jVar) {
        this.f12998a = (l) com.google.android.exoplayer2.util.a.e(lVar);
        this.f12999b = (j) com.google.android.exoplayer2.util.a.e(jVar);
    }

    @Override // q2.l
    public long b(o oVar) {
        long jB = this.f12998a.b(oVar);
        this.f13001d = jB;
        if (jB == 0) {
            return 0L;
        }
        if (oVar.f13029h == -1 && jB != -1) {
            oVar = oVar.f(0L, jB);
        }
        this.f13000c = true;
        this.f12999b.b(oVar);
        return this.f13001d;
    }

    @Override // q2.l
    public void close() {
        try {
            this.f12998a.close();
        } finally {
            if (this.f13000c) {
                this.f13000c = false;
                this.f12999b.close();
            }
        }
    }

    @Override // q2.l
    public Map f() {
        return this.f12998a.f();
    }

    @Override // q2.l
    public void i(i0 i0Var) {
        com.google.android.exoplayer2.util.a.e(i0Var);
        this.f12998a.i(i0Var);
    }

    @Override // q2.l
    public Uri k() {
        return this.f12998a.k();
    }

    @Override // q2.h
    public int read(byte[] bArr, int i6, int i7) {
        if (this.f13001d == 0) {
            return -1;
        }
        int i8 = this.f12998a.read(bArr, i6, i7);
        if (i8 > 0) {
            this.f12999b.write(bArr, i6, i8);
            long j6 = this.f13001d;
            if (j6 != -1) {
                this.f13001d = j6 - ((long) i8);
            }
        }
        return i8;
    }
}
