package androidx.core.text;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import defpackage.pn1;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class LocaleKt {
    @RequiresApi(17)
    public static final int getLayoutDirection(Locale locale) {
        pn1.f(locale, "<this>");
        return TextUtils.getLayoutDirectionFromLocale(locale);
    }
}
