package kotlin.text;

import defpackage.e31;
import defpackage.pn1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class StringsKt__IndentKt extends i {
    private static final e31<String, String> b(final String str) {
        return str.length() == 0 ? new e31<String, String>() { // from class: kotlin.text.StringsKt__IndentKt$getIndentFunction$1
            @Override // defpackage.e31
            public final String invoke(String str2) {
                pn1.f(str2, "line");
                return str2;
            }
        } : new e31<String, String>() { // from class: kotlin.text.StringsKt__IndentKt$getIndentFunction$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // defpackage.e31
            public final String invoke(String str2) {
                pn1.f(str2, "line");
                return str + str2;
            }
        };
    }

    private static final int c(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (!b.c(str.charAt(i))) {
                break;
            }
            i++;
        }
        return i == -1 ? str.length() : i;
    }

    public static final String d(String str, String str2) {
        String strInvoke;
        pn1.f(str, "<this>");
        pn1.f(str2, "newIndent");
        List listU = StringsKt__StringsKt.U(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listU) {
            if (!p.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.p.s(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(c((String) it.next())));
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.Z(arrayList2);
        int i = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * listU.size());
        e31<String, String> e31VarB = b(str2);
        int iL = kotlin.collections.o.l(listU);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listU) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.o.r();
            }
            String str3 = (String) obj2;
            if ((i == 0 || i == iL) && p.p(str3)) {
                str3 = null;
            } else {
                String strD0 = r.D0(str3, iIntValue);
                if (strD0 != null && (strInvoke = e31VarB.invoke(strD0)) != null) {
                    str3 = strInvoke;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i = i2;
        }
        String string = ((StringBuilder) CollectionsKt___CollectionsKt.R(arrayList3, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
        pn1.e(string, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return string;
    }

    public static final String e(String str, String str2, String str3) {
        int i;
        String strInvoke;
        pn1.f(str, "<this>");
        pn1.f(str2, "newIndent");
        pn1.f(str3, "marginPrefix");
        if (!(!p.p(str3))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List listU = StringsKt__StringsKt.U(str);
        int length = str.length() + (str2.length() * listU.size());
        e31<String, String> e31VarB = b(str2);
        int iL = kotlin.collections.o.l(listU);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : listU) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.o.r();
            }
            String str4 = (String) obj;
            String strSubstring = null;
            if ((i2 == 0 || i2 == iL) && p.p(str4)) {
                str4 = null;
            } else {
                int length2 = str4.length();
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i = -1;
                        break;
                    }
                    if (!b.c(str4.charAt(i4))) {
                        i = i4;
                        break;
                    }
                    i4++;
                }
                if (i != -1) {
                    int i5 = i;
                    if (p.y(str4, str3, i, false, 4, null)) {
                        int length3 = i5 + str3.length();
                        pn1.d(str4, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str4.substring(length3);
                        pn1.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                    }
                }
                if (strSubstring != null && (strInvoke = e31VarB.invoke(strSubstring)) != null) {
                    str4 = strInvoke;
                }
            }
            if (str4 != null) {
                arrayList.add(str4);
            }
            i2 = i3;
        }
        String string = ((StringBuilder) CollectionsKt___CollectionsKt.R(arrayList, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
        pn1.e(string, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return string;
    }

    public static String f(String str) {
        pn1.f(str, "<this>");
        return d(str, "");
    }

    public static String g(String str, String str2) {
        pn1.f(str, "<this>");
        pn1.f(str2, "marginPrefix");
        return e(str, "", str2);
    }
}
