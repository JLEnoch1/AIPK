package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fo implements b04<Bitmap> {
    @Override // defpackage.b04
    @NonNull
    public final g73<Bitmap> a(@NonNull Context context, @NonNull g73<Bitmap> g73Var, int i, int i2) {
        if (!o54.t(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        zn znVarG = a.d(context).g();
        Bitmap bitmap = g73Var.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(znVarG, bitmap, i, i2);
        return bitmap.equals(bitmapC) ? g73Var : Cdo.d(bitmapC, znVarG);
    }

    protected abstract Bitmap c(@NonNull zn znVar, @NonNull Bitmap bitmap, int i, int i2);
}
