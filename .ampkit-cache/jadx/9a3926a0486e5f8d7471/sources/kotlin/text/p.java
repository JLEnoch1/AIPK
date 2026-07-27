package kotlin.text;

import java.util.ArrayList;
import java.util.List;
import okhttp3.HttpUrl;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class p extends o {

    static final class a extends kotlin.jvm.internal.m implements p4.l {
        public static final a INSTANCE = new a();

        a() {
            super(1);
        }

        @Override // p4.l
        public final String invoke(String str) {
            kotlin.jvm.internal.l.d(str, "line");
            return str;
        }
    }

    static final class b extends kotlin.jvm.internal.m implements p4.l {
        final /* synthetic */ String $indent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.$indent = str;
        }

        @Override // p4.l
        public final String invoke(String str) {
            kotlin.jvm.internal.l.d(str, "line");
            return this.$indent + str;
        }
    }

    private static final p4.l b(String str) {
        return str.length() == 0 ? a.INSTANCE : new b(str);
    }

    public static final String c(String str, String str2, String str3) {
        int i6;
        String str4;
        kotlin.jvm.internal.l.d(str, "<this>");
        kotlin.jvm.internal.l.d(str2, "newIndent");
        kotlin.jvm.internal.l.d(str3, "marginPrefix");
        if (!(!w.n(str3))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List listW = x.W(str);
        int length = str.length() + (str2.length() * listW.size());
        p4.l lVarB = b(str2);
        int iH = kotlin.collections.n.h(listW);
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        for (Object obj : listW) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.n.o();
            }
            String str5 = (String) obj;
            String strSubstring = null;
            if ((i7 == 0 || i7 == iH) && w.n(str5)) {
                str5 = null;
            } else {
                int length2 = str5.length();
                int i9 = 0;
                while (true) {
                    if (i9 >= length2) {
                        i6 = -1;
                        break;
                    }
                    if (!kotlin.text.b.c(str5.charAt(i9))) {
                        i6 = i9;
                        break;
                    }
                    i9++;
                }
                if (i6 != -1) {
                    int i10 = i6;
                    if (w.x(str5, str3, i6, false, 4, null)) {
                        strSubstring = str5.substring(i10 + str3.length());
                        kotlin.jvm.internal.l.c(strSubstring, "this as java.lang.String).substring(startIndex)");
                    }
                }
                if (strSubstring != null && (str4 = (String) lVarB.invoke(strSubstring)) != null) {
                    str5 = str4;
                }
            }
            if (str5 != null) {
                arrayList.add(str5);
            }
            i7 = i8;
        }
        String string = ((StringBuilder) kotlin.collections.v.D(arrayList, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null)).toString();
        kotlin.jvm.internal.l.c(string, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return string;
    }

    public static final String d(String str, String str2) {
        kotlin.jvm.internal.l.d(str, "<this>");
        kotlin.jvm.internal.l.d(str2, "marginPrefix");
        return c(str, HttpUrl.FRAGMENT_ENCODE_SET, str2);
    }

    public static /* synthetic */ String e(String str, String str2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str2 = "|";
        }
        return d(str, str2);
    }
}
