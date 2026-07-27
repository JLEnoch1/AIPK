package defpackage;

import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes4.dex */
public class ua1 extends ul {
    private static final byte[] d = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f26736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f26737c;

    public ua1(m02 m02Var) {
        super(m02Var);
        this.f26736b = d;
        this.f26737c = new int[32];
    }

    private static int g(int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (i5 > i) {
                i3 = i4;
                i = i5;
            }
            if (i5 > i2) {
                i2 = i5;
            }
        }
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = i8 - i3;
            int i10 = iArr[i8] * i9 * i9;
            if (i10 > i7) {
                i6 = i8;
                i7 = i10;
            }
        }
        if (i3 <= i6) {
            int i11 = i3;
            i3 = i6;
            i6 = i11;
        }
        if (i3 - i6 <= length / 16) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i12 = i3 - 1;
        int i13 = i12;
        int i14 = -1;
        while (i12 > i6) {
            int i15 = i12 - i6;
            int i16 = i15 * i15 * (i3 - i12) * (i2 - iArr[i12]);
            if (i16 > i14) {
                i13 = i12;
                i14 = i16;
            }
            i12--;
        }
        return i13 << 3;
    }

    private void h(int i) {
        if (this.f26736b.length < i) {
            this.f26736b = new byte[i];
        }
        for (int i2 = 0; i2 < 32; i2++) {
            this.f26737c[i2] = 0;
        }
    }

    @Override // defpackage.ul
    public qm b() throws NotFoundException {
        m02 m02VarE = e();
        int iE = m02VarE.e();
        int iB = m02VarE.b();
        qm qmVar = new qm(iE, iB);
        h(iE);
        int[] iArr = this.f26737c;
        for (int i = 1; i < 5; i++) {
            byte[] bArrD = m02VarE.d((iB * i) / 5, this.f26736b);
            int i2 = (iE << 2) / 5;
            for (int i3 = iE / 5; i3 < i2; i3++) {
                int i4 = (bArrD[i3] & 255) >> 3;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        int iG = g(iArr);
        byte[] bArrC = m02VarE.c();
        for (int i5 = 0; i5 < iB; i5++) {
            int i6 = i5 * iE;
            for (int i7 = 0; i7 < iE; i7++) {
                if ((bArrC[i6 + i7] & 255) < iG) {
                    qmVar.n(i7, i5);
                }
            }
        }
        return qmVar;
    }

    @Override // defpackage.ul
    public om c(int i, om omVar) throws NotFoundException {
        m02 m02VarE = e();
        int iE = m02VarE.e();
        if (omVar == null || omVar.g() < iE) {
            omVar = new om(iE);
        } else {
            omVar.a();
        }
        h(iE);
        byte[] bArrD = m02VarE.d(i, this.f26736b);
        int[] iArr = this.f26737c;
        for (int i2 = 0; i2 < iE; i2++) {
            int i3 = (bArrD[i2] & 255) >> 3;
            iArr[i3] = iArr[i3] + 1;
        }
        int iG = g(iArr);
        if (iE < 3) {
            for (int i4 = 0; i4 < iE; i4++) {
                if ((bArrD[i4] & 255) < iG) {
                    omVar.l(i4);
                }
            }
        } else {
            int i5 = 1;
            int i6 = bArrD[0] & 255;
            int i7 = bArrD[1] & 255;
            while (i5 < iE - 1) {
                int i8 = i5 + 1;
                int i9 = bArrD[i8] & 255;
                if ((((i7 << 2) - i6) - i9) / 2 < iG) {
                    omVar.l(i5);
                }
                i6 = i7;
                i5 = i8;
                i7 = i9;
            }
        }
        return omVar;
    }
}
