package kotlin.text;

import com.baidu.mapapi.http.HttpClient;
import defpackage.am1;
import defpackage.bm1;
import defpackage.cw;
import defpackage.e31;
import defpackage.em1;
import defpackage.k14;
import defpackage.nh3;
import defpackage.pn1;
import defpackage.s31;
import defpackage.z33;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class StringsKt__StringsKt extends p {

    public static final class a extends cw {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f23497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f23498b;

        a(CharSequence charSequence) {
            this.f23498b = charSequence;
        }

        @Override // defpackage.cw
        public char a() {
            CharSequence charSequence = this.f23498b;
            int i = this.f23497a;
            this.f23497a = i + 1;
            return charSequence.charAt(i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f23497a < this.f23498b.length();
        }
    }

    public static final String A0(String str, String str2, String str3) {
        pn1.f(str, "<this>");
        pn1.f(str2, "delimiter");
        pn1.f(str3, "missingDelimiterValue");
        int iR = R(str, str2, 0, false, 6, null);
        if (iR == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iR);
        pn1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static boolean B(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        pn1.f(charSequence, "<this>");
        pn1.f(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (L(charSequence, (String) charSequence2, 0, z, 2, null) >= 0) {
                return true;
            }
        } else if (J(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ String B0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return A0(str, str2, str3);
    }

    public static /* synthetic */ boolean C(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return B(charSequence, charSequence2, z);
    }

    public static CharSequence C0(CharSequence charSequence) {
        pn1.f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zC = b.c(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<Integer, String> D(CharSequence charSequence, Collection<String> collection, int i, boolean z, boolean z2) {
        Object next;
        Object next2;
        if (!z && collection.size() == 1) {
            String str = (String) CollectionsKt___CollectionsKt.c0(collection);
            int iL = !z2 ? L(charSequence, str, i, false, 4, null) : R(charSequence, str, i, false, 4, null);
            if (iL < 0) {
                return null;
            }
            return k14.a(Integer.valueOf(iL), str);
        }
        bm1 em1Var = !z2 ? new em1(z33.b(i, 0), charSequence.length()) : z33.g(z33.d(i, F(charSequence)), 0);
        if (charSequence instanceof String) {
            int iA = em1Var.a();
            int iC = em1Var.c();
            int iE = em1Var.e();
            if ((iE > 0 && iA <= iC) || (iE < 0 && iC <= iA)) {
                while (true) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        if (p.q(str2, 0, (String) charSequence, iA, str2.length(), z)) {
                            break;
                        }
                    }
                    String str3 = (String) next2;
                    if (str3 == null) {
                        if (iA == iC) {
                            break;
                        }
                        iA += iE;
                    } else {
                        return k14.a(Integer.valueOf(iA), str3);
                    }
                }
            }
        } else {
            int iA2 = em1Var.a();
            int iC2 = em1Var.c();
            int iE2 = em1Var.e();
            if ((iE2 > 0 && iA2 <= iC2) || (iE2 < 0 && iC2 <= iA2)) {
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        if (b0(str4, 0, charSequence, iA2, str4.length(), z)) {
                            break;
                        }
                    }
                    String str5 = (String) next;
                    if (str5 == null) {
                        if (iA2 == iC2) {
                            break;
                        }
                        iA2 += iE2;
                    } else {
                        return k14.a(Integer.valueOf(iA2), str5);
                    }
                }
            }
        }
        return null;
    }

    public static final em1 E(CharSequence charSequence) {
        pn1.f(charSequence, "<this>");
        return new em1(0, charSequence.length() - 1);
    }

    public static final int F(CharSequence charSequence) {
        pn1.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int G(CharSequence charSequence, char c2, int i, boolean z) {
        pn1.f(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? M(charSequence, new char[]{c2}, i, z) : ((String) charSequence).indexOf(c2, i);
    }

    public static final int H(CharSequence charSequence, String str, int i, boolean z) {
        pn1.f(charSequence, "<this>");
        pn1.f(str, ResIdentify.RES_TYPE_STRING);
        return (z || !(charSequence instanceof String)) ? J(charSequence, str, i, charSequence.length(), z, false, 16, null) : ((String) charSequence).indexOf(str, i);
    }

    private static final int I(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        bm1 em1Var = !z2 ? new em1(z33.b(i, 0), z33.d(i2, charSequence.length())) : z33.g(z33.d(i, F(charSequence)), z33.b(i2, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iA = em1Var.a();
            int iC = em1Var.c();
            int iE = em1Var.e();
            if ((iE <= 0 || iA > iC) && (iE >= 0 || iC > iA)) {
                return -1;
            }
            while (!p.q((String) charSequence2, 0, (String) charSequence, iA, charSequence2.length(), z)) {
                if (iA == iC) {
                    return -1;
                }
                iA += iE;
            }
            return iA;
        }
        int iA2 = em1Var.a();
        int iC2 = em1Var.c();
        int iE2 = em1Var.e();
        if ((iE2 <= 0 || iA2 > iC2) && (iE2 >= 0 || iC2 > iA2)) {
            return -1;
        }
        while (!b0(charSequence2, 0, charSequence, iA2, charSequence2.length(), z)) {
            if (iA2 == iC2) {
                return -1;
            }
            iA2 += iE2;
        }
        return iA2;
    }

    static /* synthetic */ int J(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        return I(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    public static /* synthetic */ int K(CharSequence charSequence, char c2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return G(charSequence, c2, i, z);
    }

    public static /* synthetic */ int L(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return H(charSequence, str, i, z);
    }

    public static final int M(CharSequence charSequence, char[] cArr, int i, boolean z) {
        boolean z2;
        pn1.f(charSequence, "<this>");
        pn1.f(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(kotlin.collections.k.z(cArr), i);
        }
        am1 am1VarF = new em1(z33.b(i, 0), F(charSequence)).iterator();
        while (am1VarF.hasNext()) {
            int iNextInt = am1VarF.nextInt();
            char cCharAt = charSequence.charAt(iNextInt);
            int length = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z2 = false;
                    break;
                }
                if (c.d(cArr[i2], cCharAt, z)) {
                    z2 = true;
                    break;
                }
                i2++;
            }
            if (z2) {
                return iNextInt;
            }
        }
        return -1;
    }

    public static final cw N(CharSequence charSequence) {
        pn1.f(charSequence, "<this>");
        return new a(charSequence);
    }

    public static final int O(CharSequence charSequence, char c2, int i, boolean z) {
        pn1.f(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? S(charSequence, new char[]{c2}, i, z) : ((String) charSequence).lastIndexOf(c2, i);
    }

    public static final int P(CharSequence charSequence, String str, int i, boolean z) {
        pn1.f(charSequence, "<this>");
        pn1.f(str, ResIdentify.RES_TYPE_STRING);
        return (z || !(charSequence instanceof String)) ? I(charSequence, str, i, 0, z, true) : ((String) charSequence).lastIndexOf(str, i);
    }

    public static /* synthetic */ int Q(CharSequence charSequence, char c2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = F(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return O(charSequence, c2, i, z);
    }

    public static /* synthetic */ int R(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = F(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return P(charSequence, str, i, z);
    }

    public static final int S(CharSequence charSequence, char[] cArr, int i, boolean z) {
        pn1.f(charSequence, "<this>");
        pn1.f(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(kotlin.collections.k.z(cArr), i);
        }
        for (int iD = z33.d(i, F(charSequence)); -1 < iD; iD--) {
            char cCharAt = charSequence.charAt(iD);
            int length = cArr.length;
            boolean z2 = false;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (c.d(cArr[i2], cCharAt, z)) {
                    z2 = true;
                    break;
                }
                i2++;
            }
            if (z2) {
                return iD;
            }
        }
        return -1;
    }

    public static final nh3<String> T(CharSequence charSequence) {
        pn1.f(charSequence, "<this>");
        return k0(charSequence, new String[]{HttpClient.NEWLINE, "\n", "\r"}, false, 0, 6, null);
    }

    public static List<String> U(CharSequence charSequence) {
        pn1.f(charSequence, "<this>");
        return SequencesKt___SequencesKt.x(T(charSequence));
    }

    public static final CharSequence V(CharSequence charSequence, int i, char c2) {
        pn1.f(charSequence, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException("Desired length " + i + " is less than zero.");
        }
        if (i <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i);
        am1 am1VarF = new em1(1, i - charSequence.length()).iterator();
        while (am1VarF.hasNext()) {
            am1VarF.nextInt();
            sb.append(c2);
        }
        sb.append(charSequence);
        return sb;
    }

    public static String W(String str, int i, char c2) {
        pn1.f(str, "<this>");
        return V(str, i, c2).toString();
    }

    private static final nh3<em1> X(CharSequence charSequence, final char[] cArr, int i, final boolean z, int i2) {
        d0(i2);
        return new d(charSequence, i, i2, new s31<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>>() { // from class: kotlin.text.StringsKt__StringsKt$rangesDelimitedBy$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // defpackage.s31
            public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Integer> invoke(CharSequence charSequence2, Integer num) {
                return invoke(charSequence2, num.intValue());
            }

            public final Pair<Integer, Integer> invoke(CharSequence charSequence2, int i3) {
                pn1.f(charSequence2, "$this$$receiver");
                int iM = StringsKt__StringsKt.M(charSequence2, cArr, i3, z);
                if (iM < 0) {
                    return null;
                }
                return k14.a(Integer.valueOf(iM), 1);
            }
        });
    }

    private static final nh3<em1> Y(CharSequence charSequence, String[] strArr, int i, final boolean z, int i2) {
        d0(i2);
        final List listC = kotlin.collections.j.c(strArr);
        return new d(charSequence, i, i2, new s31<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>>() { // from class: kotlin.text.StringsKt__StringsKt$rangesDelimitedBy$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // defpackage.s31
            public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Integer> invoke(CharSequence charSequence2, Integer num) {
                return invoke(charSequence2, num.intValue());
            }

            public final Pair<Integer, Integer> invoke(CharSequence charSequence2, int i3) {
                pn1.f(charSequence2, "$this$$receiver");
                Pair pairD = StringsKt__StringsKt.D(charSequence2, listC, i3, z, false);
                if (pairD != null) {
                    return k14.a(pairD.getFirst(), Integer.valueOf(((String) pairD.getSecond()).length()));
                }
                return null;
            }
        });
    }

    static /* synthetic */ nh3 Z(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return X(charSequence, cArr, i, z, i2);
    }

    static /* synthetic */ nh3 a0(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return Y(charSequence, strArr, i, z, i2);
    }

    public static final boolean b0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        pn1.f(charSequence, "<this>");
        pn1.f(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!c.d(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String c0(String str, CharSequence charSequence) {
        pn1.f(str, "<this>");
        pn1.f(charSequence, "prefix");
        if (!o0(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length());
        pn1.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public static final void d0(int i) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i).toString());
    }

    public static final List<String> e0(CharSequence charSequence, char[] cArr, boolean z, int i) {
        pn1.f(charSequence, "<this>");
        pn1.f(cArr, "delimiters");
        if (cArr.length == 1) {
            return g0(charSequence, String.valueOf(cArr[0]), z, i);
        }
        Iterable iterableJ = SequencesKt___SequencesKt.j(Z(charSequence, cArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(iterableJ, 10));
        Iterator it = iterableJ.iterator();
        while (it.hasNext()) {
            arrayList.add(p0(charSequence, (em1) it.next()));
        }
        return arrayList;
    }

    public static final List<String> f0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        pn1.f(charSequence, "<this>");
        pn1.f(strArr, "delimiters");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (!(str.length() == 0)) {
                return g0(charSequence, str, z, i);
            }
        }
        Iterable iterableJ = SequencesKt___SequencesKt.j(a0(charSequence, strArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(iterableJ, 10));
        Iterator it = iterableJ.iterator();
        while (it.hasNext()) {
            arrayList.add(p0(charSequence, (em1) it.next()));
        }
        return arrayList;
    }

    private static final List<String> g0(CharSequence charSequence, String str, boolean z, int i) {
        d0(i);
        int length = 0;
        int iH = H(charSequence, str, 0, z);
        if (iH == -1 || i == 1) {
            return kotlin.collections.n.e(charSequence.toString());
        }
        boolean z2 = i > 0;
        ArrayList arrayList = new ArrayList(z2 ? z33.d(i, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iH).toString());
            length = str.length() + iH;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iH = H(charSequence, str, length, z);
        } while (iH != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List h0(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return e0(charSequence, cArr, z, i);
    }

    public static /* synthetic */ List i0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return f0(charSequence, strArr, z, i);
    }

    public static final nh3<String> j0(final CharSequence charSequence, String[] strArr, boolean z, int i) {
        pn1.f(charSequence, "<this>");
        pn1.f(strArr, "delimiters");
        return SequencesKt___SequencesKt.u(a0(charSequence, strArr, 0, z, i, 2, null), new e31<em1, String>() { // from class: kotlin.text.StringsKt__StringsKt$splitToSequence$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // defpackage.e31
            public final String invoke(em1 em1Var) {
                pn1.f(em1Var, "it");
                return StringsKt__StringsKt.p0(charSequence, em1Var);
            }
        });
    }

    public static /* synthetic */ nh3 k0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return j0(charSequence, strArr, z, i);
    }

    public static final boolean l0(CharSequence charSequence, char c2, boolean z) {
        pn1.f(charSequence, "<this>");
        return charSequence.length() > 0 && c.d(charSequence.charAt(0), c2, z);
    }

    public static final boolean m0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        pn1.f(charSequence, "<this>");
        pn1.f(charSequence2, "prefix");
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? p.z((String) charSequence, (String) charSequence2, false, 2, null) : b0(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
    }

    public static /* synthetic */ boolean n0(CharSequence charSequence, char c2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return l0(charSequence, c2, z);
    }

    public static /* synthetic */ boolean o0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m0(charSequence, charSequence2, z);
    }

    public static final String p0(CharSequence charSequence, em1 em1Var) {
        pn1.f(charSequence, "<this>");
        pn1.f(em1Var, "range");
        return charSequence.subSequence(em1Var.getStart().intValue(), em1Var.getEndInclusive().intValue() + 1).toString();
    }

    public static final String q0(String str, char c2, String str2) {
        pn1.f(str, "<this>");
        pn1.f(str2, "missingDelimiterValue");
        int iK = K(str, c2, 0, false, 6, null);
        if (iK == -1) {
            return str2;
        }
        String strSubstring = str.substring(iK + 1, str.length());
        pn1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final String r0(String str, String str2, String str3) {
        pn1.f(str, "<this>");
        pn1.f(str2, "delimiter");
        pn1.f(str3, "missingDelimiterValue");
        int iL = L(str, str2, 0, false, 6, null);
        if (iL == -1) {
            return str3;
        }
        String strSubstring = str.substring(iL + str2.length(), str.length());
        pn1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String s0(String str, char c2, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return q0(str, c2, str2);
    }

    public static /* synthetic */ String t0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return r0(str, str2, str3);
    }

    public static String u0(String str, char c2, String str2) {
        pn1.f(str, "<this>");
        pn1.f(str2, "missingDelimiterValue");
        int iQ = Q(str, c2, 0, false, 6, null);
        if (iQ == -1) {
            return str2;
        }
        String strSubstring = str.substring(iQ + 1, str.length());
        pn1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String v0(String str, char c2, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return u0(str, c2, str2);
    }

    public static final String w0(String str, char c2, String str2) {
        pn1.f(str, "<this>");
        pn1.f(str2, "missingDelimiterValue");
        int iK = K(str, c2, 0, false, 6, null);
        if (iK == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iK);
        pn1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final String x0(String str, String str2, String str3) {
        pn1.f(str, "<this>");
        pn1.f(str2, "delimiter");
        pn1.f(str3, "missingDelimiterValue");
        int iL = L(str, str2, 0, false, 6, null);
        if (iL == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iL);
        pn1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String y0(String str, char c2, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return w0(str, c2, str2);
    }

    public static /* synthetic */ String z0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return x0(str, str2, str3);
    }
}
