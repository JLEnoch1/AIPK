package w1;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class o implements q2.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q2.l f14344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f14346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f14347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14348e;

    public interface a {
        void b(com.google.android.exoplayer2.util.y yVar);
    }

    public o(q2.l lVar, int i6, a aVar) {
        com.google.android.exoplayer2.util.a.a(i6 > 0);
        this.f14344a = lVar;
        this.f14345b = i6;
        this.f14346c = aVar;
        this.f14347d = new byte[1];
        this.f14348e = i6;
    }

    private boolean q() {
        if (this.f14344a.read(this.f14347d, 0, 1) == -1) {
            return false;
        }
        int i6 = (this.f14347d[0] & 255) << 4;
        if (i6 == 0) {
            return true;
        }
        byte[] bArr = new byte[i6];
        int i7 = i6;
        int i8 = 0;
        while (i7 > 0) {
            int i9 = this.f14344a.read(bArr, i8, i7);
            if (i9 == -1) {
                return false;
            }
            i8 += i9;
            i7 -= i9;
        }
        while (i6 > 0 && bArr[i6 - 1] == 0) {
            i6--;
        }
        if (i6 > 0) {
            this.f14346c.b(new com.google.android.exoplayer2.util.y(bArr, i6));
        }
        return true;
    }

    @Override // q2.l
    public long b(q2.o oVar) {
        throw new UnsupportedOperationException();
    }

    @Override // q2.l
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // q2.l
    public Map f() {
        return this.f14344a.f();
    }

    @Override // q2.l
    public void i(q2.i0 i0Var) {
        com.google.android.exoplayer2.util.a.e(i0Var);
        this.f14344a.i(i0Var);
    }

    @Override // q2.l
    public Uri k() {
        return this.f14344a.k();
    }

    @Override // q2.h
    public int read(byte[] bArr, int i6, int i7) {
        if (this.f14348e == 0) {
            if (!q()) {
                return -1;
            }
            this.f14348e = this.f14345b;
        }
        int i8 = this.f14344a.read(bArr, i6, Math.min(this.f14348e, i7));
        if (i8 != -1) {
            this.f14348e -= i8;
        }
        return i8;
    }
}
