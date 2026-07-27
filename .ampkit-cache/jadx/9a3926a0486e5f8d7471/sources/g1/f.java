package g1;

import c1.j;
import com.google.android.exoplayer2.util.y;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f10612a = new y(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10613b;

    private long a(j jVar) {
        int i6 = 0;
        jVar.n(this.f10612a.c(), 0, 1);
        int i7 = this.f10612a.c()[0] & 255;
        if (i7 == 0) {
            return Long.MIN_VALUE;
        }
        int i8 = 128;
        int i9 = 0;
        while ((i7 & i8) == 0) {
            i8 >>= 1;
            i9++;
        }
        int i10 = i7 & (~i8);
        jVar.n(this.f10612a.c(), 1, i9);
        while (i6 < i9) {
            i6++;
            i10 = (this.f10612a.c()[i6] & 255) + (i10 << 8);
        }
        this.f10613b += i9 + 1;
        return i10;
    }

    public boolean b(j jVar) {
        long jA = jVar.a();
        long j6 = RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        if (jA != -1 && jA <= RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            j6 = jA;
        }
        int i6 = (int) j6;
        jVar.n(this.f10612a.c(), 0, 4);
        long jC = this.f10612a.C();
        this.f10613b = 4;
        while (jC != 440786851) {
            int i7 = this.f10613b + 1;
            this.f10613b = i7;
            if (i7 == i6) {
                return false;
            }
            jVar.n(this.f10612a.c(), 0, 1);
            jC = ((jC << 8) & (-256)) | ((long) (this.f10612a.c()[0] & 255));
        }
        long jA2 = a(jVar);
        long j7 = this.f10613b;
        if (jA2 == Long.MIN_VALUE) {
            return false;
        }
        if (jA != -1 && j7 + jA2 >= jA) {
            return false;
        }
        while (true) {
            int i8 = this.f10613b;
            long j8 = j7 + jA2;
            if (i8 >= j8) {
                return ((long) i8) == j8;
            }
            if (a(jVar) == Long.MIN_VALUE) {
                return false;
            }
            long jA3 = a(jVar);
            if (jA3 < 0 || jA3 > 2147483647L) {
                break;
            }
            if (jA3 != 0) {
                int i9 = (int) jA3;
                jVar.o(i9);
                this.f10613b += i9;
            }
        }
        return false;
    }
}
