package androidx.core.graphics;

import android.graphics.Matrix;
import android.graphics.Shader;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class ShaderKt {
    public static final void transform(Shader shader, e31<? super Matrix, k34> e31Var) {
        pn1.f(shader, "<this>");
        pn1.f(e31Var, "block");
        Matrix matrix = new Matrix();
        shader.getLocalMatrix(matrix);
        e31Var.invoke(matrix);
        shader.setLocalMatrix(matrix);
    }
}
