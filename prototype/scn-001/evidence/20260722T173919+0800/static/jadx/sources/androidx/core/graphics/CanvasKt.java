package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import defpackage.cl1;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class CanvasKt {
    public static final void withClip(Canvas canvas, Rect rect, e31<? super Canvas, k34> e31Var) {
        pn1.f(canvas, "<this>");
        pn1.f(rect, "clipRect");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        canvas.clipRect(rect);
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }

    public static final void withMatrix(Canvas canvas, Matrix matrix, e31<? super Canvas, k34> e31Var) {
        pn1.f(canvas, "<this>");
        pn1.f(matrix, "matrix");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }

    public static /* synthetic */ void withMatrix$default(Canvas canvas, Matrix matrix, e31 e31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            matrix = new Matrix();
        }
        pn1.f(canvas, "<this>");
        pn1.f(matrix, "matrix");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }

    public static final void withRotation(Canvas canvas, float f, float f2, float f3, e31<? super Canvas, k34> e31Var) {
        pn1.f(canvas, "<this>");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        canvas.rotate(f, f2, f3);
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }

    public static /* synthetic */ void withRotation$default(Canvas canvas, float f, float f2, float f3, e31 e31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        pn1.f(canvas, "<this>");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        canvas.rotate(f, f2, f3);
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }

    public static final void withSave(Canvas canvas, e31<? super Canvas, k34> e31Var) {
        pn1.f(canvas, "<this>");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }

    public static final void withScale(Canvas canvas, float f, float f2, float f3, float f4, e31<? super Canvas, k34> e31Var) {
        pn1.f(canvas, "<this>");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        canvas.scale(f, f2, f3, f4);
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }

    public static /* synthetic */ void withScale$default(Canvas canvas, float f, float f2, float f3, float f4, e31 e31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        pn1.f(canvas, "<this>");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        canvas.scale(f, f2, f3, f4);
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }

    public static final void withSkew(Canvas canvas, float f, float f2, e31<? super Canvas, k34> e31Var) {
        pn1.f(canvas, "<this>");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        canvas.skew(f, f2);
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }

    public static /* synthetic */ void withSkew$default(Canvas canvas, float f, float f2, e31 e31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        pn1.f(canvas, "<this>");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        canvas.skew(f, f2);
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }

    public static final void withTranslation(Canvas canvas, float f, float f2, e31<? super Canvas, k34> e31Var) {
        pn1.f(canvas, "<this>");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        canvas.translate(f, f2);
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }

    public static /* synthetic */ void withTranslation$default(Canvas canvas, float f, float f2, e31 e31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        pn1.f(canvas, "<this>");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        canvas.translate(f, f2);
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }

    public static final void withClip(Canvas canvas, RectF rectF, e31<? super Canvas, k34> e31Var) {
        pn1.f(canvas, "<this>");
        pn1.f(rectF, "clipRect");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        canvas.clipRect(rectF);
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }

    public static final void withClip(Canvas canvas, int i, int i2, int i3, int i4, e31<? super Canvas, k34> e31Var) {
        pn1.f(canvas, "<this>");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        canvas.clipRect(i, i2, i3, i4);
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }

    public static final void withClip(Canvas canvas, float f, float f2, float f3, float f4, e31<? super Canvas, k34> e31Var) {
        pn1.f(canvas, "<this>");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }

    public static final void withClip(Canvas canvas, Path path, e31<? super Canvas, k34> e31Var) {
        pn1.f(canvas, "<this>");
        pn1.f(path, "clipPath");
        pn1.f(e31Var, "block");
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            e31Var.invoke(canvas);
        } finally {
            cl1.b(1);
            canvas.restoreToCount(iSave);
            cl1.a(1);
        }
    }
}
