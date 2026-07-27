package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.a0;
import defpackage.cq2;
import defpackage.cz3;
import defpackage.mf;
import defpackage.p54;
import defpackage.t5;
import defpackage.t50;
import defpackage.t70;
import defpackage.u5;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u5 f10028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cq2 f10030c;
    private a d;
    private a e;
    private a f;
    private long g;

    private static final class a implements u5.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f10031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f10032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public t5 f10033c;

        @Nullable
        public a d;

        public a(long j, int i) {
            d(j, i);
        }

        @Override // u5.a
        public t5 a() {
            return (t5) mf.e(this.f10033c);
        }

        public a b() {
            this.f10033c = null;
            a aVar = this.d;
            this.d = null;
            return aVar;
        }

        public void c(t5 t5Var, a aVar) {
            this.f10033c = t5Var;
            this.d = aVar;
        }

        public void d(long j, int i) {
            mf.g(this.f10033c == null);
            this.f10031a = j;
            this.f10032b = j + ((long) i);
        }

        public int e(long j) {
            return ((int) (j - this.f10031a)) + this.f10033c.f26389b;
        }

        @Override // u5.a
        @Nullable
        public u5.a next() {
            a aVar = this.d;
            if (aVar == null || aVar.f10033c == null) {
                return null;
            }
            return aVar;
        }
    }

    public y(u5 u5Var) {
        this.f10028a = u5Var;
        int iE = u5Var.e();
        this.f10029b = iE;
        this.f10030c = new cq2(32);
        a aVar = new a(0L, iE);
        this.d = aVar;
        this.e = aVar;
        this.f = aVar;
    }

    private void a(a aVar) {
        if (aVar.f10033c == null) {
            return;
        }
        this.f10028a.a(aVar);
        aVar.b();
    }

    private static a d(a aVar, long j) {
        while (j >= aVar.f10032b) {
            aVar = aVar.d;
        }
        return aVar;
    }

    private void g(int i) {
        long j = this.g + ((long) i);
        this.g = j;
        a aVar = this.f;
        if (j == aVar.f10032b) {
            this.f = aVar.d;
        }
    }

    private int h(int i) {
        a aVar = this.f;
        if (aVar.f10033c == null) {
            aVar.c(this.f10028a.b(), new a(this.f.f10032b, this.f10029b));
        }
        return Math.min(i, (int) (this.f.f10032b - this.g));
    }

    private static a i(a aVar, long j, ByteBuffer byteBuffer, int i) {
        a aVarD = d(aVar, j);
        while (i > 0) {
            int iMin = Math.min(i, (int) (aVarD.f10032b - j));
            byteBuffer.put(aVarD.f10033c.f26388a, aVarD.e(j), iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == aVarD.f10032b) {
                aVarD = aVarD.d;
            }
        }
        return aVarD;
    }

    private static a j(a aVar, long j, byte[] bArr, int i) {
        a aVarD = d(aVar, j);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (aVarD.f10032b - j));
            System.arraycopy(aVarD.f10033c.f26388a, aVarD.e(j), bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == aVarD.f10032b) {
                aVarD = aVarD.d;
            }
        }
        return aVarD;
    }

    private static a k(a aVar, DecoderInputBuffer decoderInputBuffer, a0.b bVar, cq2 cq2Var) {
        int iL;
        long j = bVar.f9687b;
        cq2Var.O(1);
        a aVarJ = j(aVar, j, cq2Var.e(), 1);
        long j2 = j + 1;
        byte b2 = cq2Var.e()[0];
        boolean z = (b2 & 128) != 0;
        int i = b2 & 127;
        t50 t50Var = decoderInputBuffer.f9359b;
        byte[] bArr = t50Var.f26390a;
        if (bArr == null) {
            t50Var.f26390a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarJ2 = j(aVarJ, j2, t50Var.f26390a, i);
        long j3 = j2 + ((long) i);
        if (z) {
            cq2Var.O(2);
            aVarJ2 = j(aVarJ2, j3, cq2Var.e(), 2);
            j3 += 2;
            iL = cq2Var.L();
        } else {
            iL = 1;
        }
        int[] iArr = t50Var.d;
        if (iArr == null || iArr.length < iL) {
            iArr = new int[iL];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = t50Var.e;
        if (iArr3 == null || iArr3.length < iL) {
            iArr3 = new int[iL];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i2 = iL * 6;
            cq2Var.O(i2);
            aVarJ2 = j(aVarJ2, j3, cq2Var.e(), i2);
            j3 += (long) i2;
            cq2Var.S(0);
            for (int i3 = 0; i3 < iL; i3++) {
                iArr2[i3] = cq2Var.L();
                iArr4[i3] = cq2Var.J();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f9686a - ((int) (j3 - bVar.f9687b));
        }
        cz3.a aVar2 = (cz3.a) p54.j(bVar.f9688c);
        t50Var.c(iL, iArr2, iArr4, aVar2.f19978b, t50Var.f26390a, aVar2.f19977a, aVar2.f19979c, aVar2.d);
        long j4 = bVar.f9687b;
        int i4 = (int) (j3 - j4);
        bVar.f9687b = j4 + ((long) i4);
        bVar.f9686a -= i4;
        return aVarJ2;
    }

    private static a l(a aVar, DecoderInputBuffer decoderInputBuffer, a0.b bVar, cq2 cq2Var) {
        if (decoderInputBuffer.s()) {
            aVar = k(aVar, decoderInputBuffer, bVar, cq2Var);
        }
        if (!decoderInputBuffer.j()) {
            decoderInputBuffer.q(bVar.f9686a);
            return i(aVar, bVar.f9687b, decoderInputBuffer.f9360c, bVar.f9686a);
        }
        cq2Var.O(4);
        a aVarJ = j(aVar, bVar.f9687b, cq2Var.e(), 4);
        int iJ = cq2Var.J();
        bVar.f9687b += 4;
        bVar.f9686a -= 4;
        decoderInputBuffer.q(iJ);
        a aVarI = i(aVarJ, bVar.f9687b, decoderInputBuffer.f9360c, iJ);
        bVar.f9687b += (long) iJ;
        int i = bVar.f9686a - iJ;
        bVar.f9686a = i;
        decoderInputBuffer.u(i);
        return i(aVarI, bVar.f9687b, decoderInputBuffer.f, bVar.f9686a);
    }

    public void b(long j) {
        a aVar;
        if (j == -1) {
            return;
        }
        while (true) {
            aVar = this.d;
            if (j < aVar.f10032b) {
                break;
            }
            this.f10028a.c(aVar.f10033c);
            this.d = this.d.b();
        }
        if (this.e.f10031a < aVar.f10031a) {
            this.e = aVar;
        }
    }

    public void c(long j) {
        mf.a(j <= this.g);
        this.g = j;
        if (j != 0) {
            a aVar = this.d;
            if (j != aVar.f10031a) {
                while (this.g > aVar.f10032b) {
                    aVar = aVar.d;
                }
                a aVar2 = (a) mf.e(aVar.d);
                a(aVar2);
                a aVar3 = new a(aVar.f10032b, this.f10029b);
                aVar.d = aVar3;
                if (this.g == aVar.f10032b) {
                    aVar = aVar3;
                }
                this.f = aVar;
                if (this.e == aVar2) {
                    this.e = aVar3;
                    return;
                }
                return;
            }
        }
        a(this.d);
        a aVar4 = new a(this.g, this.f10029b);
        this.d = aVar4;
        this.e = aVar4;
        this.f = aVar4;
    }

    public long e() {
        return this.g;
    }

    public void f(DecoderInputBuffer decoderInputBuffer, a0.b bVar) {
        l(this.e, decoderInputBuffer, bVar, this.f10030c);
    }

    public void m(DecoderInputBuffer decoderInputBuffer, a0.b bVar) {
        this.e = l(this.e, decoderInputBuffer, bVar, this.f10030c);
    }

    public void n() {
        a(this.d);
        this.d.d(0L, this.f10029b);
        a aVar = this.d;
        this.e = aVar;
        this.f = aVar;
        this.g = 0L;
        this.f10028a.d();
    }

    public void o() {
        this.e = this.d;
    }

    public int p(t70 t70Var, int i, boolean z) throws IOException {
        int iH = h(i);
        a aVar = this.f;
        int i2 = t70Var.read(aVar.f10033c.f26388a, aVar.e(this.g), iH);
        if (i2 != -1) {
            g(i2);
            return i2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    public void q(cq2 cq2Var, int i) {
        while (i > 0) {
            int iH = h(i);
            a aVar = this.f;
            cq2Var.j(aVar.f10033c.f26388a, aVar.e(this.g), iH);
            i -= iH;
            g(iH);
        }
    }
}
