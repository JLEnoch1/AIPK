package defpackage;

import android.graphics.drawable.Drawable;
import androidx.core.view.ViewCompat;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class tl0 {
    public static void a(@Nullable Drawable drawable, @Nullable Drawable drawable2) {
        if (drawable2 == null || drawable == null || drawable == drawable2) {
            return;
        }
        drawable.setBounds(drawable2.getBounds());
        drawable.setChangingConfigurations(drawable2.getChangingConfigurations());
        drawable.setLevel(drawable2.getLevel());
        drawable.setVisible(drawable2.isVisible(), false);
        drawable.setState(drawable2.getState());
    }

    public static int b(int i) {
        int i2 = i >>> 24;
        if (i2 == 255) {
            return -1;
        }
        return i2 == 0 ? -2 : -3;
    }

    public static int c(int i, int i2) {
        if (i2 == 255) {
            return i;
        }
        if (i2 == 0) {
            return i & ViewCompat.MEASURED_SIZE_MASK;
        }
        return (i & ViewCompat.MEASURED_SIZE_MASK) | ((((i >>> 24) * (i2 + (i2 >> 7))) >> 8) << 24);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void d(@Nullable Drawable drawable, @Nullable Drawable.Callback callback, @Nullable zz3 zz3Var) {
        if (drawable != 0) {
            drawable.setCallback(callback);
            if (drawable instanceof yz3) {
                ((yz3) drawable).g(zz3Var);
            }
        }
    }

    public static void e(@Nullable Drawable drawable, @Nullable kl0 kl0Var) {
        if (drawable == null || kl0Var == null) {
            return;
        }
        kl0Var.a(drawable);
    }
}
