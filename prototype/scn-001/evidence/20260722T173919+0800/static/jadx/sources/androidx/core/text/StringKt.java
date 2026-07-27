package androidx.core.text;

import android.text.TextUtils;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class StringKt {
    public static final String htmlEncode(String str) {
        pn1.f(str, "<this>");
        String strHtmlEncode = TextUtils.htmlEncode(str);
        pn1.e(strHtmlEncode, "htmlEncode(this)");
        return strHtmlEncode;
    }
}
