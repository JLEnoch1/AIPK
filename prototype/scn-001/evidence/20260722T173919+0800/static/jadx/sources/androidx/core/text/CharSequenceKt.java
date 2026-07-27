package androidx.core.text;

import android.text.TextUtils;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class CharSequenceKt {
    public static final boolean isDigitsOnly(CharSequence charSequence) {
        pn1.f(charSequence, "<this>");
        return TextUtils.isDigitsOnly(charSequence);
    }

    public static final int trimmedLength(CharSequence charSequence) {
        pn1.f(charSequence, "<this>");
        return TextUtils.getTrimmedLength(charSequence);
    }
}
