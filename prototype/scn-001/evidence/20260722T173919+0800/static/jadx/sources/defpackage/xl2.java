package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class xl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f27799c;
    public long d;
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public final int[] j = new int[255];
    private final cq2 k = new cq2(255);

    xl2() {
    }

    public boolean a(os0 os0Var, boolean z) throws IOException {
        b();
        this.k.O(27);
        if (!qs0.b(os0Var, this.k.e(), 0, 27, z) || this.k.H() != 1332176723) {
            return false;
        }
        int iF = this.k.F();
        this.f27797a = iF;
        if (iF != 0) {
            if (z) {
                return false;
            }
            throw ParserException.createForUnsupportedContainerFeature("unsupported bit stream revision");
        }
        this.f27798b = this.k.F();
        this.f27799c = this.k.t();
        this.d = this.k.v();
        this.e = this.k.v();
        this.f = this.k.v();
        int iF2 = this.k.F();
        this.g = iF2;
        this.h = iF2 + 27;
        this.k.O(iF2);
        if (!qs0.b(os0Var, this.k.e(), 0, this.g, z)) {
            return false;
        }
        for (int i = 0; i < this.g; i++) {
            this.j[i] = this.k.F();
            this.i += this.j[i];
        }
        return true;
    }

    public void b() {
        this.f27797a = 0;
        this.f27798b = 0;
        this.f27799c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0;
        this.h = 0;
        this.i = 0;
    }

    public boolean c(os0 os0Var) throws IOException {
        return d(os0Var, -1L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if (r10 == (-1)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r9.getPosition() >= r10) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r9.skip(1) == (-1)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean d(defpackage.os0 r9, long r10) throws java.io.IOException {
        /*
            r8 = this;
            long r0 = r9.getPosition()
            long r2 = r9.i()
            r4 = 0
            r5 = 1
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 != 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            defpackage.mf.a(r0)
            cq2 r0 = r8.k
            r1 = 4
            r0.O(r1)
        L1a:
            r2 = -1
            int r0 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r0 == 0) goto L2b
            long r2 = r9.getPosition()
            r6 = 4
            long r2 = r2 + r6
            int r6 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r6 >= 0) goto L51
        L2b:
            cq2 r2 = r8.k
            byte[] r2 = r2.e()
            boolean r2 = defpackage.qs0.b(r9, r2, r4, r1, r5)
            if (r2 == 0) goto L51
            cq2 r0 = r8.k
            r0.S(r4)
            cq2 r0 = r8.k
            long r2 = r0.H()
            r6 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 != 0) goto L4d
            r9.e()
            return r5
        L4d:
            r9.m(r5)
            goto L1a
        L51:
            if (r0 == 0) goto L5b
            long r1 = r9.getPosition()
            int r3 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r3 >= 0) goto L63
        L5b:
            int r1 = r9.skip(r5)
            r2 = -1
            if (r1 == r2) goto L63
            goto L51
        L63:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl2.d(os0, long):boolean");
    }
}
