package defpackage;

import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes4.dex */
public final class ze0 extends qb1 {
    @Override // defpackage.qb1
    public qm c(qm qmVar, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) throws NotFoundException {
        return d(qmVar, i, i2, st2.b(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16));
    }

    @Override // defpackage.qb1
    public qm d(qm qmVar, int i, int i2, st2 st2Var) throws NotFoundException {
        if (i <= 0 || i2 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        qm qmVar2 = new qm(i, i2);
        int i3 = i * 2;
        float[] fArr = new float[i3];
        for (int i4 = 0; i4 < i2; i4++) {
            float f = i4 + 0.5f;
            for (int i5 = 0; i5 < i3; i5 += 2) {
                fArr[i5] = (i5 / 2) + 0.5f;
                fArr[i5 + 1] = f;
            }
            st2Var.f(fArr);
            qb1.a(qmVar, fArr);
            for (int i6 = 0; i6 < i3; i6 += 2) {
                try {
                    if (qmVar.d((int) fArr[i6], (int) fArr[i6 + 1])) {
                        qmVar2.n(i6 / 2, i4);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
        }
        return qmVar2;
    }
}
