package defpackage;

import android.os.Build;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class u65 {
    public static boolean a(@NonNull na5 na5Var) {
        return oi5.r() && Build.VERSION.SDK_INT < 29 && ij5.G() != null && ij5.G().j() && ui5.k(na5Var).xt("invoke_app_form_background_switch") == 1 && na5Var.i();
    }
}
