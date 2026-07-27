package es.dmoral.toasty;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
final class b {
    static Drawable a(@NonNull Context context, @DrawableRes int i) {
        return context.getDrawable(i);
    }

    static void b(@NonNull View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    static Drawable c(@NonNull Context context, @ColorInt int i) {
        return d((NinePatchDrawable) a(context, R.drawable.toast_frame), i);
    }

    static Drawable d(@NonNull Drawable drawable, @ColorInt int i) {
        drawable.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        return drawable;
    }
}
