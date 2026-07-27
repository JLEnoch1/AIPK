package androidx.core.util;

import android.annotation.SuppressLint;
import android.util.Half;
import androidx.annotation.RequiresApi;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class HalfKt {
    @RequiresApi(26)
    public static final Half toHalf(short s) {
        Half halfValueOf = Half.valueOf(s);
        pn1.e(halfValueOf, "valueOf(this)");
        return halfValueOf;
    }

    @RequiresApi(26)
    public static final Half toHalf(float f) {
        Half halfValueOf = Half.valueOf(f);
        pn1.e(halfValueOf, "valueOf(this)");
        return halfValueOf;
    }

    @RequiresApi(26)
    public static final Half toHalf(String str) {
        pn1.f(str, "<this>");
        Half halfValueOf = Half.valueOf(str);
        pn1.e(halfValueOf, "valueOf(this)");
        return halfValueOf;
    }

    @RequiresApi(26)
    public static final Half toHalf(double d) {
        Half halfValueOf = Half.valueOf((float) d);
        pn1.e(halfValueOf, "valueOf(this)");
        return halfValueOf;
    }
}
