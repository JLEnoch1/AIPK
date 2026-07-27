package w1;

import c1.a0;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import w1.q0;

/* JADX INFO: loaded from: classes.dex */
class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q2.b f14377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f14379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f14380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f14381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f14382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f14383g;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f14384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f14385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14386c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public q2.a f14387d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public a f14388e;

        public a(long j6, int i6) {
            this.f14384a = j6;
            this.f14385b = j6 + ((long) i6);
        }

        public a a() {
            this.f14387d = null;
            a aVar = this.f14388e;
            this.f14388e = null;
            return aVar;
        }

        public void b(q2.a aVar, a aVar2) {
            this.f14387d = aVar;
            this.f14388e = aVar2;
            this.f14386c = true;
        }

        public int c(long j6) {
            return ((int) (j6 - this.f14384a)) + this.f14387d.f12937b;
        }
    }

    public p0(q2.b bVar) {
        this.f14377a = bVar;
        int iE = bVar.e();
        this.f14378b = iE;
        this.f14379c = new com.google.android.exoplayer2.util.y(32);
        a aVar = new a(0L, iE);
        this.f14380d = aVar;
        this.f14381e = aVar;
        this.f14382f = aVar;
    }

    private void a(long j6) {
        while (true) {
            a aVar = this.f14381e;
            if (j6 < aVar.f14385b) {
                return;
            } else {
                this.f14381e = aVar.f14388e;
            }
        }
    }

    private void b(a aVar) {
        if (aVar.f14386c) {
            a aVar2 = this.f14382f;
            boolean z5 = aVar2.f14386c;
            int i6 = (z5 ? 1 : 0) + (((int) (aVar2.f14384a - aVar.f14384a)) / this.f14378b);
            q2.a[] aVarArr = new q2.a[i6];
            for (int i7 = 0; i7 < i6; i7++) {
                aVarArr[i7] = aVar.f14387d;
                aVar = aVar.a();
            }
            this.f14377a.b(aVarArr);
        }
    }

    private void f(int i6) {
        long j6 = this.f14383g + ((long) i6);
        this.f14383g = j6;
        a aVar = this.f14382f;
        if (j6 == aVar.f14385b) {
            this.f14382f = aVar.f14388e;
        }
    }

    private int g(int i6) {
        a aVar = this.f14382f;
        if (!aVar.f14386c) {
            aVar.b(this.f14377a.d(), new a(this.f14382f.f14385b, this.f14378b));
        }
        return Math.min(i6, (int) (this.f14382f.f14385b - this.f14383g));
    }

    private void h(long j6, ByteBuffer byteBuffer, int i6) {
        a(j6);
        while (i6 > 0) {
            int iMin = Math.min(i6, (int) (this.f14381e.f14385b - j6));
            a aVar = this.f14381e;
            byteBuffer.put(aVar.f14387d.f12936a, aVar.c(j6), iMin);
            i6 -= iMin;
            j6 += (long) iMin;
            a aVar2 = this.f14381e;
            if (j6 == aVar2.f14385b) {
                this.f14381e = aVar2.f14388e;
            }
        }
    }

    private void i(long j6, byte[] bArr, int i6) {
        a(j6);
        int i7 = i6;
        while (i7 > 0) {
            int iMin = Math.min(i7, (int) (this.f14381e.f14385b - j6));
            a aVar = this.f14381e;
            System.arraycopy(aVar.f14387d.f12936a, aVar.c(j6), bArr, i6 - i7, iMin);
            i7 -= iMin;
            j6 += (long) iMin;
            a aVar2 = this.f14381e;
            if (j6 == aVar2.f14385b) {
                this.f14381e = aVar2.f14388e;
            }
        }
    }

    private void j(com.google.android.exoplayer2.decoder.j jVar, q0.a aVar) {
        int iG;
        long j6 = aVar.f14425b;
        this.f14379c.I(1);
        i(j6, this.f14379c.c(), 1);
        long j7 = j6 + 1;
        byte b6 = this.f14379c.c()[0];
        boolean z5 = (b6 & 128) != 0;
        int i6 = b6 & 127;
        com.google.android.exoplayer2.decoder.b bVar = jVar.f3727a;
        byte[] bArr = bVar.f3704a;
        if (bArr == null) {
            bVar.f3704a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        i(j7, bVar.f3704a, i6);
        long j8 = j7 + ((long) i6);
        if (z5) {
            this.f14379c.I(2);
            i(j8, this.f14379c.c(), 2);
            j8 += 2;
            iG = this.f14379c.G();
        } else {
            iG = 1;
        }
        int[] iArr = bVar.f3707d;
        if (iArr == null || iArr.length < iG) {
            iArr = new int[iG];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = bVar.f3708e;
        if (iArr3 == null || iArr3.length < iG) {
            iArr3 = new int[iG];
        }
        int[] iArr4 = iArr3;
        if (z5) {
            int i7 = iG * 6;
            this.f14379c.I(i7);
            i(j8, this.f14379c.c(), i7);
            j8 += (long) i7;
            this.f14379c.M(0);
            for (int i8 = 0; i8 < iG; i8++) {
                iArr2[i8] = this.f14379c.G();
                iArr4[i8] = this.f14379c.E();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = aVar.f14424a - ((int) (j8 - aVar.f14425b));
        }
        a0.a aVar2 = (a0.a) com.google.android.exoplayer2.util.s0.j(aVar.f14426c);
        bVar.c(iG, iArr2, iArr4, aVar2.f3285b, bVar.f3704a, aVar2.f3284a, aVar2.f3286c, aVar2.f3287d);
        long j9 = aVar.f14425b;
        int i9 = (int) (j8 - j9);
        aVar.f14425b = j9 + ((long) i9);
        aVar.f14424a -= i9;
    }

    public void c(long j6) {
        a aVar;
        if (j6 == -1) {
            return;
        }
        while (true) {
            aVar = this.f14380d;
            if (j6 < aVar.f14385b) {
                break;
            }
            this.f14377a.a(aVar.f14387d);
            this.f14380d = this.f14380d.a();
        }
        if (this.f14381e.f14384a < aVar.f14384a) {
            this.f14381e = aVar;
        }
    }

    public void d(long j6) {
        this.f14383g = j6;
        if (j6 != 0) {
            a aVar = this.f14380d;
            if (j6 != aVar.f14384a) {
                while (this.f14383g > aVar.f14385b) {
                    aVar = aVar.f14388e;
                }
                a aVar2 = aVar.f14388e;
                b(aVar2);
                a aVar3 = new a(aVar.f14385b, this.f14378b);
                aVar.f14388e = aVar3;
                if (this.f14383g == aVar.f14385b) {
                    aVar = aVar3;
                }
                this.f14382f = aVar;
                if (this.f14381e == aVar2) {
                    this.f14381e = aVar3;
                    return;
                }
                return;
            }
        }
        b(this.f14380d);
        a aVar4 = new a(this.f14383g, this.f14378b);
        this.f14380d = aVar4;
        this.f14381e = aVar4;
        this.f14382f = aVar4;
    }

    public long e() {
        return this.f14383g;
    }

    public void k(com.google.android.exoplayer2.decoder.j jVar, q0.a aVar) {
        long j6;
        ByteBuffer byteBuffer;
        if (jVar.h()) {
            j(jVar, aVar);
        }
        if (jVar.hasSupplementalData()) {
            this.f14379c.I(4);
            i(aVar.f14425b, this.f14379c.c(), 4);
            int iE = this.f14379c.E();
            aVar.f14425b += 4;
            aVar.f14424a -= 4;
            jVar.f(iE);
            h(aVar.f14425b, jVar.f3728b, iE);
            aVar.f14425b += (long) iE;
            int i6 = aVar.f14424a - iE;
            aVar.f14424a = i6;
            jVar.k(i6);
            j6 = aVar.f14425b;
            byteBuffer = jVar.f3731e;
        } else {
            jVar.f(aVar.f14424a);
            j6 = aVar.f14425b;
            byteBuffer = jVar.f3728b;
        }
        h(j6, byteBuffer, aVar.f14424a);
    }

    public void l() {
        b(this.f14380d);
        a aVar = new a(0L, this.f14378b);
        this.f14380d = aVar;
        this.f14381e = aVar;
        this.f14382f = aVar;
        this.f14383g = 0L;
        this.f14377a.c();
    }

    public void m() {
        this.f14381e = this.f14380d;
    }

    public int n(q2.h hVar, int i6, boolean z5) throws EOFException {
        int iG = g(i6);
        a aVar = this.f14382f;
        int i7 = hVar.read(aVar.f14387d.f12936a, aVar.c(this.f14383g), iG);
        if (i7 != -1) {
            f(i7);
            return i7;
        }
        if (z5) {
            return -1;
        }
        throw new EOFException();
    }

    public void o(com.google.android.exoplayer2.util.y yVar, int i6) {
        while (i6 > 0) {
            int iG = g(i6);
            a aVar = this.f14382f;
            yVar.i(aVar.f14387d.f12936a, aVar.c(this.f14383g), iG);
            i6 -= iG;
            f(iG);
        }
    }
}
