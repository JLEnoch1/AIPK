package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Picture;
import defpackage.cl1;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class PictureKt {
    public static final Picture record(Picture picture, int i, int i2, e31<? super Canvas, k34> e31Var) {
        pn1.f(picture, "<this>");
        pn1.f(e31Var, "block");
        Canvas canvasBeginRecording = picture.beginRecording(i, i2);
        pn1.e(canvasBeginRecording, "beginRecording(width, height)");
        try {
            e31Var.invoke(canvasBeginRecording);
            return picture;
        } finally {
            cl1.b(1);
            picture.endRecording();
            cl1.a(1);
        }
    }
}
