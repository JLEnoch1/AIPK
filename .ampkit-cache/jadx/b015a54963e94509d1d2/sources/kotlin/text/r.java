package kotlin.text;

import defpackage.pn1;
import defpackage.z33;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class r extends q {
    public static final String D0(String str, int i) {
        pn1.f(str, "<this>");
        if (i >= 0) {
            String strSubstring = str.substring(z33.d(i, str.length()));
            pn1.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    public static String E0(String str, int i) {
        pn1.f(str, "<this>");
        if (i >= 0) {
            return G0(str, z33.b(str.length() - i, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    public static char F0(CharSequence charSequence) {
        pn1.f(charSequence, "<this>");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        return charSequence.charAt(StringsKt__StringsKt.F(charSequence));
    }

    public static final String G0(String str, int i) {
        pn1.f(str, "<this>");
        if (i >= 0) {
            String strSubstring = str.substring(0, z33.d(i, str.length()));
            pn1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }
}
