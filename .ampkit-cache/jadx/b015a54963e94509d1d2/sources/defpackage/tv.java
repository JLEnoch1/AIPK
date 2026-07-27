package defpackage;

import android.graphics.Rect;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class tv extends g03 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f26593b = "tv";

    @Override // defpackage.g03
    protected float c(jm3 jm3Var, jm3 jm3Var2) {
        if (jm3Var.f23116a <= 0 || jm3Var.f23117b <= 0) {
            return 0.0f;
        }
        jm3 jm3VarD = jm3Var.d(jm3Var2);
        float fPow = (jm3VarD.f23116a * 1.0f) / jm3Var.f23116a;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f = ((jm3VarD.f23116a * 1.0f) / jm3Var2.f23116a) + ((jm3VarD.f23117b * 1.0f) / jm3Var2.f23117b);
        return fPow * ((1.0f / f) / f);
    }

    @Override // defpackage.g03
    public Rect d(jm3 jm3Var, jm3 jm3Var2) {
        jm3 jm3VarD = jm3Var.d(jm3Var2);
        Log.i(f26593b, "Preview: " + jm3Var + "; Scaled: " + jm3VarD + "; Want: " + jm3Var2);
        int i = (jm3VarD.f23116a - jm3Var2.f23116a) / 2;
        int i2 = (jm3VarD.f23117b - jm3Var2.f23117b) / 2;
        return new Rect(-i, -i2, jm3VarD.f23116a - i, jm3VarD.f23117b - i2);
    }
}
