package defpackage;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes4.dex */
public class sx0 extends g03 {
    private static float e(float f) {
        return f < 1.0f ? 1.0f / f : f;
    }

    @Override // defpackage.g03
    protected float c(jm3 jm3Var, jm3 jm3Var2) {
        int i = jm3Var.f23116a;
        if (i <= 0 || jm3Var.f23117b <= 0) {
            return 0.0f;
        }
        float fE = (1.0f / e((i * 1.0f) / jm3Var2.f23116a)) / e((jm3Var.f23117b * 1.0f) / jm3Var2.f23117b);
        float fE2 = e(((jm3Var.f23116a * 1.0f) / jm3Var.f23117b) / ((jm3Var2.f23116a * 1.0f) / jm3Var2.f23117b));
        return fE * (((1.0f / fE2) / fE2) / fE2);
    }

    @Override // defpackage.g03
    public Rect d(jm3 jm3Var, jm3 jm3Var2) {
        return new Rect(0, 0, jm3Var2.f23116a, jm3Var2.f23117b);
    }
}
