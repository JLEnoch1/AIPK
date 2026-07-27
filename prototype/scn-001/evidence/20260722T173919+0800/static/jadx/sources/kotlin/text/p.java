package kotlin.text;

import defpackage.am1;
import defpackage.em1;
import defpackage.pn1;
import defpackage.z33;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class p extends o {
    public static final boolean m(String str, String str2, boolean z) {
        pn1.f(str, "<this>");
        pn1.f(str2, "suffix");
        return !z ? str.endsWith(str2) : q(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean n(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m(str, str2, z);
    }

    public static boolean o(String str, String str2, boolean z) {
        return str == null ? str2 == null : !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static boolean p(CharSequence charSequence) {
        boolean z;
        pn1.f(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return true;
        }
        Iterable iterableE = StringsKt__StringsKt.E(charSequence);
        if ((iterableE instanceof Collection) && ((Collection) iterableE).isEmpty()) {
            z = true;
        } else {
            Iterator it = iterableE.iterator();
            while (it.hasNext()) {
                if (!b.c(charSequence.charAt(((am1) it).nextInt()))) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        return z;
    }

    public static final boolean q(String str, int i, String str2, int i2, int i3, boolean z) {
        pn1.f(str, "<this>");
        pn1.f(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static String r(CharSequence charSequence, int i) {
        pn1.f(charSequence, "<this>");
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        }
        if (i == 0) {
            return "";
        }
        if (i == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i];
            for (int i2 = 0; i2 < i; i2++) {
                cArr[i2] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i);
        am1 am1VarF = new em1(1, i).iterator();
        while (am1VarF.hasNext()) {
            am1VarF.nextInt();
            sb.append(charSequence);
        }
        String string = sb.toString();
        pn1.e(string, "{\n                    va…tring()\n                }");
        return string;
    }

    public static final String s(String str, char c2, char c3, boolean z) {
        pn1.f(str, "<this>");
        if (!z) {
            String strReplace = str.replace(c2, c3);
            pn1.e(strReplace, "this as java.lang.String…replace(oldChar, newChar)");
            return strReplace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (c.d(cCharAt, c2, z)) {
                cCharAt = c3;
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        pn1.e(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public static final String t(String str, String str2, String str3, boolean z) {
        pn1.f(str, "<this>");
        pn1.f(str2, "oldValue");
        pn1.f(str3, "newValue");
        int i = 0;
        int iH = StringsKt__StringsKt.H(str, str2, 0, z);
        if (iH < 0) {
            return str;
        }
        int length = str2.length();
        int iB = z33.b(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, iH);
            sb.append(str3);
            i = iH + length;
            if (iH >= str.length()) {
                break;
            }
            iH = StringsKt__StringsKt.H(str, str2, iH + iB, z);
        } while (iH > 0);
        sb.append((CharSequence) str, i, str.length());
        String string = sb.toString();
        pn1.e(string, "stringBuilder.append(this, i, length).toString()");
        return string;
    }

    public static /* synthetic */ String u(String str, char c2, char c3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return s(str, c2, c3, z);
    }

    public static /* synthetic */ String v(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return t(str, str2, str3, z);
    }

    public static final boolean w(String str, String str2, int i, boolean z) {
        pn1.f(str, "<this>");
        pn1.f(str2, "prefix");
        return !z ? str.startsWith(str2, i) : q(str, i, str2, 0, str2.length(), z);
    }

    public static final boolean x(String str, String str2, boolean z) {
        pn1.f(str, "<this>");
        pn1.f(str2, "prefix");
        return !z ? str.startsWith(str2) : q(str, 0, str2, 0, str2.length(), z);
    }

    public static /* synthetic */ boolean y(String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return w(str, str2, i, z);
    }

    public static /* synthetic */ boolean z(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return x(str, str2, z);
    }
}
