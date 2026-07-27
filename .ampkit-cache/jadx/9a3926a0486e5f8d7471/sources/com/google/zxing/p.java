package com.google.zxing;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f5976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f5977b;

    public p(float f6, float f7) {
        this.f5976a = f6;
        this.f5977b = f7;
    }

    private static float a(p pVar, p pVar2, p pVar3) {
        float f6 = pVar2.f5976a;
        float f7 = pVar2.f5977b;
        return ((pVar3.f5976a - f6) * (pVar.f5977b - f7)) - ((pVar3.f5977b - f7) * (pVar.f5976a - f6));
    }

    public static float b(p pVar, p pVar2) {
        return t3.a.a(pVar.f5976a, pVar.f5977b, pVar2.f5976a, pVar2.f5977b);
    }

    public static void e(p[] pVarArr) {
        p pVar;
        p pVar2;
        p pVar3;
        float fB = b(pVarArr[0], pVarArr[1]);
        float fB2 = b(pVarArr[1], pVarArr[2]);
        float fB3 = b(pVarArr[0], pVarArr[2]);
        if (fB2 >= fB && fB2 >= fB3) {
            pVar = pVarArr[0];
            pVar2 = pVarArr[1];
            pVar3 = pVarArr[2];
        } else if (fB3 < fB2 || fB3 < fB) {
            pVar = pVarArr[2];
            pVar2 = pVarArr[0];
            pVar3 = pVarArr[1];
        } else {
            pVar = pVarArr[1];
            pVar2 = pVarArr[0];
            pVar3 = pVarArr[2];
        }
        if (a(pVar2, pVar, pVar3) < 0.0f) {
            p pVar4 = pVar3;
            pVar3 = pVar2;
            pVar2 = pVar4;
        }
        pVarArr[0] = pVar2;
        pVarArr[1] = pVar;
        pVarArr[2] = pVar3;
    }

    public final float c() {
        return this.f5976a;
    }

    public final float d() {
        return this.f5977b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f5976a == pVar.f5976a && this.f5977b == pVar.f5977b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f5976a) * 31) + Float.floatToIntBits(this.f5977b);
    }

    public final String toString() {
        return "(" + this.f5976a + ',' + this.f5977b + ')';
    }
}
