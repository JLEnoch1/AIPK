package defpackage;

import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes4.dex */
public final class qe1 extends ua1 {
    private qm e;

    public qe1(m02 m02Var) {
        super(m02Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008e A[PHI: r4
      0x008e: PHI (r4v3 int) = (r4v2 int), (r4v6 int), (r4v6 int) binds: [B:32:0x006d, B:34:0x0071, B:35:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int[][] i(byte[] r17, int r18, int r19, int r20, int r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = 2
            int[] r3 = new int[r2]
            r4 = 1
            r3[r4] = r0
            r5 = 0
            r3[r5] = r1
            java.lang.Class r6 = java.lang.Integer.TYPE
            java.lang.Object r3 = java.lang.reflect.Array.newInstance(r6, r3)
            int[][] r3 = (int[][]) r3
            r6 = 0
        L16:
            if (r6 >= r1) goto La2
            int r7 = r6 << 3
            r8 = 8
            int r9 = r21 + (-8)
            if (r7 <= r9) goto L21
            r7 = r9
        L21:
            r9 = 0
        L22:
            if (r9 >= r0) goto L99
            int r10 = r9 << 3
            int r11 = r20 + (-8)
            if (r10 <= r11) goto L2b
            r10 = r11
        L2b:
            int r11 = r7 * r20
            int r11 = r11 + r10
            r10 = 255(0xff, float:3.57E-43)
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 255(0xff, float:3.57E-43)
        L35:
            r5 = 24
            if (r12 >= r8) goto L69
            r2 = 0
        L3a:
            if (r2 >= r8) goto L4c
            int r16 = r11 + r2
            r4 = r17[r16]
            r4 = r4 & r10
            int r13 = r13 + r4
            if (r4 >= r15) goto L45
            r15 = r4
        L45:
            if (r4 <= r14) goto L48
            r14 = r4
        L48:
            int r2 = r2 + 1
            r4 = 1
            goto L3a
        L4c:
            int r2 = r14 - r15
            if (r2 <= r5) goto L62
        L50:
            int r12 = r12 + 1
            int r11 = r11 + r20
            if (r12 >= r8) goto L62
            r2 = 0
        L57:
            if (r2 >= r8) goto L50
            int r4 = r11 + r2
            r4 = r17[r4]
            r4 = r4 & r10
            int r13 = r13 + r4
            int r2 = r2 + 1
            goto L57
        L62:
            r2 = 1
            int r12 = r12 + r2
            int r11 = r11 + r20
            r2 = 2
            r4 = 1
            goto L35
        L69:
            r2 = 1
            int r4 = r13 >> 6
            int r14 = r14 - r15
            if (r14 > r5) goto L8e
            int r4 = r15 / 2
            if (r6 <= 0) goto L8e
            if (r9 <= 0) goto L8e
            int r5 = r6 + (-1)
            r5 = r3[r5]
            r10 = r5[r9]
            r11 = r3[r6]
            int r12 = r9 + (-1)
            r11 = r11[r12]
            r13 = 2
            int r11 = r11 * 2
            int r10 = r10 + r11
            r5 = r5[r12]
            int r10 = r10 + r5
            int r5 = r10 / 4
            if (r15 >= r5) goto L8f
            r4 = r5
            goto L8f
        L8e:
            r13 = 2
        L8f:
            r5 = r3[r6]
            r5[r9] = r4
            int r9 = r9 + 1
            r2 = 2
            r4 = 1
            r5 = 0
            goto L22
        L99:
            r2 = 1
            r13 = 2
            int r6 = r6 + 1
            r2 = 2
            r4 = 1
            r5 = 0
            goto L16
        La2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe1.i(byte[], int, int, int, int):int[][]");
    }

    private static void j(byte[] bArr, int i, int i2, int i3, int i4, int[][] iArr, qm qmVar) {
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i5 << 3;
            int i7 = i4 - 8;
            if (i6 > i7) {
                i6 = i7;
            }
            for (int i8 = 0; i8 < i; i8++) {
                int i9 = i8 << 3;
                int i10 = i3 - 8;
                if (i9 <= i10) {
                    i10 = i9;
                }
                int iK = k(i8, 2, i - 3);
                int iK2 = k(i5, 2, i2 - 3);
                int i11 = 0;
                for (int i12 = -2; i12 <= 2; i12++) {
                    int[] iArr2 = iArr[iK2 + i12];
                    i11 += iArr2[iK - 2] + iArr2[iK - 1] + iArr2[iK] + iArr2[iK + 1] + iArr2[iK + 2];
                }
                l(bArr, i10, i6, i11 / 25, i3, qmVar);
            }
        }
    }

    private static int k(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    private static void l(byte[] bArr, int i, int i2, int i3, int i4, qm qmVar) {
        int i5 = (i2 * i4) + i;
        int i6 = 0;
        while (i6 < 8) {
            for (int i7 = 0; i7 < 8; i7++) {
                if ((bArr[i5 + i7] & 255) <= i3) {
                    qmVar.n(i + i7, i2 + i6);
                }
            }
            i6++;
            i5 += i4;
        }
    }

    @Override // defpackage.ul
    public ul a(m02 m02Var) {
        return new qe1(m02Var);
    }

    @Override // defpackage.ua1, defpackage.ul
    public qm b() throws NotFoundException {
        qm qmVar = this.e;
        if (qmVar != null) {
            return qmVar;
        }
        m02 m02VarE = e();
        int iE = m02VarE.e();
        int iB = m02VarE.b();
        if (iE < 40 || iB < 40) {
            this.e = super.b();
        } else {
            byte[] bArrC = m02VarE.c();
            int i = iE >> 3;
            if ((iE & 7) != 0) {
                i++;
            }
            int i2 = i;
            int i3 = iB >> 3;
            if ((iB & 7) != 0) {
                i3++;
            }
            int i4 = i3;
            int[][] iArrI = i(bArrC, i2, i4, iE, iB);
            qm qmVar2 = new qm(iE, iB);
            j(bArrC, i2, i4, iE, iB, iArrI, qmVar2);
            this.e = qmVar2;
        }
        return this.e;
    }
}
