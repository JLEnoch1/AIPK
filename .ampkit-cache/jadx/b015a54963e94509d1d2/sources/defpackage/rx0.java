package defpackage;

import android.graphics.Rect;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class rx0 extends g03 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f26021b = "rx0";

    @Override // defpackage.g03
    protected float c(jm3 jm3Var, jm3 jm3Var2) {
        if (jm3Var.f23116a <= 0 || jm3Var.f23117b <= 0) {
            return 0.0f;
        }
        jm3 jm3VarE = jm3Var.e(jm3Var2);
        float fPow = (jm3VarE.f23116a * 1.0f) / jm3Var.f23116a;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f = ((jm3Var2.f23116a * 1.0f) / jm3VarE.f23116a) * ((jm3Var2.f23117b * 1.0f) / jm3VarE.f23117b);
        return fPow * (((1.0f / f) / f) / f);
    }

    @Override // defpackage.g03
    public Rect d(jm3 jm3Var, jm3 jm3Var2) {
        jm3 jm3VarE = jm3Var.e(jm3Var2);
        Log.i(f26021b, "Preview: " + jm3Var + "; Scaled: " + jm3VarE + "; Want: " + jm3Var2);
        int i = (jm3VarE.f23116a - jm3Var2.f23116a) / 2;
        int i2 = (jm3VarE.f23117b - jm3Var2.f23117b) / 2;
        return new Rect(-i, -i2, jm3VarE.f23116a - i, jm3VarE.f23117b - i2);
    }
}
