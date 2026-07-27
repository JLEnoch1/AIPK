package kotlin.text;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class x extends w {

    static final class a extends kotlin.jvm.internal.m implements p4.p {
        final /* synthetic */ char[] $delimiters;
        final /* synthetic */ boolean $ignoreCase;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(char[] cArr, boolean z5) {
            super(2);
            this.$delimiters = cArr;
            this.$ignoreCase = z5;
        }

        public final h4.j invoke(CharSequence charSequence, int i6) {
            kotlin.jvm.internal.l.d(charSequence, "$this$$receiver");
            int iP = x.P(charSequence, this.$delimiters, i6, this.$ignoreCase);
            if (iP < 0) {
                return null;
            }
            return h4.n.a(Integer.valueOf(iP), 1);
        }

        @Override // p4.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((CharSequence) obj, ((Number) obj2).intValue());
        }
    }

    static final class b extends kotlin.jvm.internal.m implements p4.p {
        final /* synthetic */ List<String> $delimitersList;
        final /* synthetic */ boolean $ignoreCase;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<String> list, boolean z5) {
            super(2);
            this.$delimitersList = list;
            this.$ignoreCase = z5;
        }

        public final h4.j invoke(CharSequence charSequence, int i6) {
            kotlin.jvm.internal.l.d(charSequence, "$this$$receiver");
            h4.j jVarG = x.G(charSequence, this.$delimitersList, i6, this.$ignoreCase, false);
            if (jVarG != null) {
                return h4.n.a(jVarG.getFirst(), Integer.valueOf(((String) jVarG.getSecond()).length()));
            }
            return null;
        }

        @Override // p4.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((CharSequence) obj, ((Number) obj2).intValue());
        }
    }

    static final class c extends kotlin.jvm.internal.m implements p4.l {
        final /* synthetic */ CharSequence $this_splitToSequence;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CharSequence charSequence) {
            super(1);
            this.$this_splitToSequence = charSequence;
        }

        @Override // p4.l
        public final String invoke(r4.c cVar) {
            kotlin.jvm.internal.l.d(cVar, "it");
            return x.o0(this.$this_splitToSequence, cVar);
        }
    }

    public static final boolean A(CharSequence charSequence, char c6, boolean z5) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        return N(charSequence, c6, 0, z5, 2, null) >= 0;
    }

    public static final boolean B(CharSequence charSequence, CharSequence charSequence2, boolean z5) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        kotlin.jvm.internal.l.d(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (O(charSequence, (String) charSequence2, 0, z5, 2, null) >= 0) {
                return true;
            }
        } else if (M(charSequence, charSequence2, 0, charSequence.length(), z5, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean C(CharSequence charSequence, char c6, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return A(charSequence, c6, z5);
    }

    public static /* synthetic */ boolean D(CharSequence charSequence, CharSequence charSequence2, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return B(charSequence, charSequence2, z5);
    }

    public static final boolean E(CharSequence charSequence, CharSequence charSequence2, boolean z5) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        kotlin.jvm.internal.l.d(charSequence2, "suffix");
        return (!z5 && (charSequence instanceof String) && (charSequence2 instanceof String)) ? w.k((String) charSequence, (String) charSequence2, false, 2, null) : b0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z5);
    }

    public static /* synthetic */ boolean F(CharSequence charSequence, CharSequence charSequence2, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return E(charSequence, charSequence2, z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
    
        return h4.n.a(java.lang.Integer.valueOf(r12), r9);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final h4.j G(CharSequence charSequence, Collection collection, int i6, boolean z5, boolean z6) {
        int iA;
        Object next;
        String str;
        Object next2;
        if (!z5 && collection.size() == 1) {
            String str2 = (String) kotlin.collections.v.J(collection);
            int iO = !z6 ? O(charSequence, str2, i6, false, 4, null) : T(charSequence, str2, i6, false, 4, null);
            if (iO < 0) {
                return null;
            }
            return h4.n.a(Integer.valueOf(iO), str2);
        }
        r4.a cVar = !z6 ? new r4.c(r4.f.b(i6, 0), charSequence.length()) : r4.f.e(r4.f.c(i6, I(charSequence)), 0);
        if (charSequence instanceof String) {
            iA = cVar.a();
            int iB = cVar.b();
            int iC = cVar.c();
            if ((iC > 0 && iA <= iB) || (iC < 0 && iB <= iA)) {
                while (true) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str3 = (String) next2;
                        if (w.o(str3, 0, (String) charSequence, iA, str3.length(), z5)) {
                            break;
                        }
                    }
                    str = (String) next2;
                    if (str == null) {
                        if (iA == iB) {
                            break;
                        }
                        iA += iC;
                    } else {
                        break;
                    }
                }
            }
            return null;
        }
        iA = cVar.a();
        int iB2 = cVar.b();
        int iC2 = cVar.c();
        if ((iC2 > 0 && iA <= iB2) || (iC2 < 0 && iB2 <= iA)) {
            while (true) {
                Iterator it2 = collection.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    String str4 = (String) next;
                    if (b0(str4, 0, charSequence, iA, str4.length(), z5)) {
                        break;
                    }
                }
                str = (String) next;
                if (str == null) {
                    if (iA == iB2) {
                        break;
                    }
                    iA += iC2;
                } else {
                    break;
                }
            }
        }
        return null;
    }

    public static final r4.c H(CharSequence charSequence) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        return new r4.c(0, charSequence.length() - 1);
    }

    public static final int I(CharSequence charSequence) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int J(CharSequence charSequence, char c6, int i6, boolean z5) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        return (z5 || !(charSequence instanceof String)) ? P(charSequence, new char[]{c6}, i6, z5) : ((String) charSequence).indexOf(c6, i6);
    }

    public static final int K(CharSequence charSequence, String str, int i6, boolean z5) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        kotlin.jvm.internal.l.d(str, "string");
        return (z5 || !(charSequence instanceof String)) ? M(charSequence, str, i6, charSequence.length(), z5, false, 16, null) : ((String) charSequence).indexOf(str, i6);
    }

    private static final int L(CharSequence charSequence, CharSequence charSequence2, int i6, int i7, boolean z5, boolean z6) {
        r4.a cVar = !z6 ? new r4.c(r4.f.b(i6, 0), r4.f.c(i7, charSequence.length())) : r4.f.e(r4.f.c(i6, I(charSequence)), r4.f.b(i7, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iA = cVar.a();
            int iB = cVar.b();
            int iC = cVar.c();
            if ((iC <= 0 || iA > iB) && (iC >= 0 || iB > iA)) {
                return -1;
            }
            while (!w.o((String) charSequence2, 0, (String) charSequence, iA, charSequence2.length(), z5)) {
                if (iA == iB) {
                    return -1;
                }
                iA += iC;
            }
            return iA;
        }
        int iA2 = cVar.a();
        int iB2 = cVar.b();
        int iC2 = cVar.c();
        if ((iC2 <= 0 || iA2 > iB2) && (iC2 >= 0 || iB2 > iA2)) {
            return -1;
        }
        while (!b0(charSequence2, 0, charSequence, iA2, charSequence2.length(), z5)) {
            if (iA2 == iB2) {
                return -1;
            }
            iA2 += iC2;
        }
        return iA2;
    }

    static /* synthetic */ int M(CharSequence charSequence, CharSequence charSequence2, int i6, int i7, boolean z5, boolean z6, int i8, Object obj) {
        return L(charSequence, charSequence2, i6, i7, z5, (i8 & 16) != 0 ? false : z6);
    }

    public static /* synthetic */ int N(CharSequence charSequence, char c6, int i6, boolean z5, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        if ((i7 & 4) != 0) {
            z5 = false;
        }
        return J(charSequence, c6, i6, z5);
    }

    public static /* synthetic */ int O(CharSequence charSequence, String str, int i6, boolean z5, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        if ((i7 & 4) != 0) {
            z5 = false;
        }
        return K(charSequence, str, i6, z5);
    }

    public static final int P(CharSequence charSequence, char[] cArr, int i6, boolean z5) {
        boolean z6;
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        kotlin.jvm.internal.l.d(cArr, "chars");
        if (!z5 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(kotlin.collections.j.t(cArr), i6);
        }
        int iB = r4.f.b(i6, 0);
        int I = I(charSequence);
        if (iB > I) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iB);
            int length = cArr.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    z6 = false;
                    break;
                }
                if (kotlin.text.c.d(cArr[i7], cCharAt, z5)) {
                    z6 = true;
                    break;
                }
                i7++;
            }
            if (z6) {
                return iB;
            }
            if (iB == I) {
                return -1;
            }
            iB++;
        }
    }

    public static final int Q(CharSequence charSequence, char c6, int i6, boolean z5) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        return (z5 || !(charSequence instanceof String)) ? U(charSequence, new char[]{c6}, i6, z5) : ((String) charSequence).lastIndexOf(c6, i6);
    }

    public static final int R(CharSequence charSequence, String str, int i6, boolean z5) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        kotlin.jvm.internal.l.d(str, "string");
        return (z5 || !(charSequence instanceof String)) ? L(charSequence, str, i6, 0, z5, true) : ((String) charSequence).lastIndexOf(str, i6);
    }

    public static /* synthetic */ int S(CharSequence charSequence, char c6, int i6, boolean z5, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = I(charSequence);
        }
        if ((i7 & 4) != 0) {
            z5 = false;
        }
        return Q(charSequence, c6, i6, z5);
    }

    public static /* synthetic */ int T(CharSequence charSequence, String str, int i6, boolean z5, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = I(charSequence);
        }
        if ((i7 & 4) != 0) {
            z5 = false;
        }
        return R(charSequence, str, i6, z5);
    }

    public static final int U(CharSequence charSequence, char[] cArr, int i6, boolean z5) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        kotlin.jvm.internal.l.d(cArr, "chars");
        if (!z5 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(kotlin.collections.j.t(cArr), i6);
        }
        for (int iC = r4.f.c(i6, I(charSequence)); -1 < iC; iC--) {
            char cCharAt = charSequence.charAt(iC);
            int length = cArr.length;
            boolean z6 = false;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    break;
                }
                if (kotlin.text.c.d(cArr[i7], cCharAt, z5)) {
                    z6 = true;
                    break;
                }
                i7++;
            }
            if (z6) {
                return iC;
            }
        }
        return -1;
    }

    public static final t4.d V(CharSequence charSequence) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        return l0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    public static final List W(CharSequence charSequence) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        return t4.l.k(V(charSequence));
    }

    private static final t4.d X(CharSequence charSequence, char[] cArr, int i6, boolean z5, int i7) {
        g0(i7);
        return new e(charSequence, i6, i7, new a(cArr, z5));
    }

    private static final t4.d Y(CharSequence charSequence, String[] strArr, int i6, boolean z5, int i7) {
        g0(i7);
        return new e(charSequence, i6, i7, new b(kotlin.collections.i.c(strArr), z5));
    }

    static /* synthetic */ t4.d Z(CharSequence charSequence, char[] cArr, int i6, boolean z5, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            z5 = false;
        }
        if ((i8 & 8) != 0) {
            i7 = 0;
        }
        return X(charSequence, cArr, i6, z5, i7);
    }

    static /* synthetic */ t4.d a0(CharSequence charSequence, String[] strArr, int i6, boolean z5, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            z5 = false;
        }
        if ((i8 & 8) != 0) {
            i7 = 0;
        }
        return Y(charSequence, strArr, i6, z5, i7);
    }

    public static final boolean b0(CharSequence charSequence, int i6, CharSequence charSequence2, int i7, int i8, boolean z5) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        kotlin.jvm.internal.l.d(charSequence2, "other");
        if (i7 < 0 || i6 < 0 || i6 > charSequence.length() - i8 || i7 > charSequence2.length() - i8) {
            return false;
        }
        for (int i9 = 0; i9 < i8; i9++) {
            if (!kotlin.text.c.d(charSequence.charAt(i6 + i9), charSequence2.charAt(i7 + i9), z5)) {
                return false;
            }
        }
        return true;
    }

    public static String c0(String str, CharSequence charSequence) {
        kotlin.jvm.internal.l.d(str, "<this>");
        kotlin.jvm.internal.l.d(charSequence, "prefix");
        if (!n0(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length());
        kotlin.jvm.internal.l.c(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public static String d0(String str, CharSequence charSequence) {
        kotlin.jvm.internal.l.d(str, "<this>");
        kotlin.jvm.internal.l.d(charSequence, "suffix");
        if (!F(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - charSequence.length());
        kotlin.jvm.internal.l.c(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static String e0(String str, CharSequence charSequence) {
        kotlin.jvm.internal.l.d(str, "<this>");
        kotlin.jvm.internal.l.d(charSequence, "delimiter");
        return f0(str, charSequence, charSequence);
    }

    public static final String f0(String str, CharSequence charSequence, CharSequence charSequence2) {
        kotlin.jvm.internal.l.d(str, "<this>");
        kotlin.jvm.internal.l.d(charSequence, "prefix");
        kotlin.jvm.internal.l.d(charSequence2, "suffix");
        if (str.length() < charSequence.length() + charSequence2.length() || !n0(str, charSequence, false, 2, null) || !F(str, charSequence2, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length(), str.length() - charSequence2.length());
        kotlin.jvm.internal.l.c(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final void g0(int i6) {
        if (i6 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i6).toString());
    }

    public static final List h0(CharSequence charSequence, char[] cArr, boolean z5, int i6) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        kotlin.jvm.internal.l.d(cArr, "delimiters");
        if (cArr.length == 1) {
            return i0(charSequence, String.valueOf(cArr[0]), z5, i6);
        }
        Iterable iterableD = t4.l.d(Z(charSequence, cArr, 0, z5, i6, 2, null));
        ArrayList arrayList = new ArrayList(kotlin.collections.o.p(iterableD, 10));
        Iterator it = iterableD.iterator();
        while (it.hasNext()) {
            arrayList.add(o0(charSequence, (r4.c) it.next()));
        }
        return arrayList;
    }

    private static final List i0(CharSequence charSequence, String str, boolean z5, int i6) {
        g0(i6);
        int length = 0;
        int iK = K(charSequence, str, 0, z5);
        if (iK == -1 || i6 == 1) {
            return kotlin.collections.m.b(charSequence.toString());
        }
        boolean z6 = i6 > 0;
        ArrayList arrayList = new ArrayList(z6 ? r4.f.c(i6, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iK).toString());
            length = str.length() + iK;
            if (z6 && arrayList.size() == i6 - 1) {
                break;
            }
            iK = K(charSequence, str, length, z5);
        } while (iK != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List j0(CharSequence charSequence, char[] cArr, boolean z5, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z5 = false;
        }
        if ((i7 & 4) != 0) {
            i6 = 0;
        }
        return h0(charSequence, cArr, z5, i6);
    }

    public static final t4.d k0(CharSequence charSequence, String[] strArr, boolean z5, int i6) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        kotlin.jvm.internal.l.d(strArr, "delimiters");
        return t4.l.i(a0(charSequence, strArr, 0, z5, i6, 2, null), new c(charSequence));
    }

    public static /* synthetic */ t4.d l0(CharSequence charSequence, String[] strArr, boolean z5, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z5 = false;
        }
        if ((i7 & 4) != 0) {
            i6 = 0;
        }
        return k0(charSequence, strArr, z5, i6);
    }

    public static final boolean m0(CharSequence charSequence, CharSequence charSequence2, boolean z5) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        kotlin.jvm.internal.l.d(charSequence2, "prefix");
        return (!z5 && (charSequence instanceof String) && (charSequence2 instanceof String)) ? w.y((String) charSequence, (String) charSequence2, false, 2, null) : b0(charSequence, 0, charSequence2, 0, charSequence2.length(), z5);
    }

    public static /* synthetic */ boolean n0(CharSequence charSequence, CharSequence charSequence2, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return m0(charSequence, charSequence2, z5);
    }

    public static final String o0(CharSequence charSequence, r4.c cVar) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        kotlin.jvm.internal.l.d(cVar, "range");
        return charSequence.subSequence(cVar.h().intValue(), cVar.g().intValue() + 1).toString();
    }

    public static final String p0(String str, char c6, String str2) {
        kotlin.jvm.internal.l.d(str, "<this>");
        kotlin.jvm.internal.l.d(str2, "missingDelimiterValue");
        int iN = N(str, c6, 0, false, 6, null);
        if (iN == -1) {
            return str2;
        }
        String strSubstring = str.substring(iN + 1, str.length());
        kotlin.jvm.internal.l.c(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final String q0(String str, String str2, String str3) {
        kotlin.jvm.internal.l.d(str, "<this>");
        kotlin.jvm.internal.l.d(str2, "delimiter");
        kotlin.jvm.internal.l.d(str3, "missingDelimiterValue");
        int iO = O(str, str2, 0, false, 6, null);
        if (iO == -1) {
            return str3;
        }
        String strSubstring = str.substring(iO + str2.length(), str.length());
        kotlin.jvm.internal.l.c(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String r0(String str, char c6, String str2, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str2 = str;
        }
        return p0(str, c6, str2);
    }

    public static /* synthetic */ String s0(String str, String str2, String str3, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str3 = str;
        }
        return q0(str, str2, str3);
    }

    public static final String t0(String str, char c6, String str2) {
        kotlin.jvm.internal.l.d(str, "<this>");
        kotlin.jvm.internal.l.d(str2, "missingDelimiterValue");
        int iS = S(str, c6, 0, false, 6, null);
        if (iS == -1) {
            return str2;
        }
        String strSubstring = str.substring(iS + 1, str.length());
        kotlin.jvm.internal.l.c(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String u0(String str, char c6, String str2, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str2 = str;
        }
        return t0(str, c6, str2);
    }

    public static CharSequence v0(CharSequence charSequence) {
        kotlin.jvm.internal.l.d(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i6 = 0;
        boolean z5 = false;
        while (i6 <= length) {
            boolean zC = kotlin.text.b.c(charSequence.charAt(!z5 ? i6 : length));
            if (z5) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i6++;
            } else {
                z5 = true;
            }
        }
        return charSequence.subSequence(i6, length + 1);
    }
}
