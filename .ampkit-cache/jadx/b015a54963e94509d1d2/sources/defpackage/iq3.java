package defpackage;

import anetwork.channel.util.RequestConstant;
import com.baidu.mapapi.http.HttpClient;
import com.umeng.analytics.pro.ei;
import freemarker.core.ParseException;
import freemarker.template.Version;
import freemarker.template.utility.ClassUtil;
import freemarker.template.utility.NullArgumentException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.util.Locale;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes5.dex */
public class iq3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f22836a = u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f22837b = {'&', 'l', 't', ';'};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f22838c = {'&', 'g', 't', ';'};
    private static final char[] d = {'&', 'a', 'm', 'p', ';'};
    private static final char[] e = {'&', 'q', 'u', 'o', 't', ';'};
    private static final char[] f = {'&', '#', '3', '9', ';'};
    private static final char[] g = {'&', 'a', 'p', 'o', 's', ';'};

    public static boolean A(char c2) {
        return c2 < 170 ? (c2 >= 'a' && c2 <= 'z') || (c2 >= '@' && c2 <= 'Z') || c2 == '$' || c2 == '_' : c2 < 43000 ? c2 < 11631 ? c2 < 8488 ? c2 < 8336 ? c2 < 216 ? c2 < 186 ? c2 == 170 || c2 == 181 : c2 == 186 || (c2 >= 192 && c2 <= 214) : c2 < 8305 ? (c2 >= 216 && c2 <= 246) || (c2 >= 248 && c2 <= 8191) : c2 == 8305 || c2 == 8319 : c2 < 8469 ? c2 < 8455 ? (c2 >= 8336 && c2 <= 8348) || c2 == 8450 : c2 == 8455 || (c2 >= 8458 && c2 <= 8467) : c2 < 8484 ? c2 == 8469 || (c2 >= 8473 && c2 <= 8477) : c2 == 8484 || c2 == 8486 : c2 < 11312 ? c2 < 8517 ? c2 < 8495 ? c2 == 8488 || (c2 >= 8490 && c2 <= 8493) : (c2 >= 8495 && c2 <= 8505) || (c2 >= 8508 && c2 <= 8511) : c2 < 8579 ? (c2 >= 8517 && c2 <= 8521) || c2 == 8526 : (c2 >= 8579 && c2 <= 8580) || (c2 >= 11264 && c2 <= 11310) : c2 < 11520 ? c2 < 11499 ? (c2 >= 11312 && c2 <= 11358) || (c2 >= 11360 && c2 <= 11492) : (c2 >= 11499 && c2 <= 11502) || (c2 >= 11506 && c2 <= 11507) : c2 < 11565 ? (c2 >= 11520 && c2 <= 11557) || c2 == 11559 : c2 == 11565 || (c2 >= 11568 && c2 <= 11623) : c2 < 12784 ? c2 < 11728 ? c2 < 11696 ? c2 < 11680 ? c2 == 11631 || (c2 >= 11648 && c2 <= 11670) : (c2 >= 11680 && c2 <= 11686) || (c2 >= 11688 && c2 <= 11694) : c2 < 11712 ? (c2 >= 11696 && c2 <= 11702) || (c2 >= 11704 && c2 <= 11710) : (c2 >= 11712 && c2 <= 11718) || (c2 >= 11720 && c2 <= 11726) : c2 < 12337 ? c2 < 11823 ? (c2 >= 11728 && c2 <= 11734) || (c2 >= 11736 && c2 <= 11742) : c2 == 11823 || (c2 >= 12293 && c2 <= 12294) : c2 < 12352 ? (c2 >= 12337 && c2 <= 12341) || (c2 >= 12347 && c2 <= 12348) : (c2 >= 12352 && c2 <= 12687) || (c2 >= 12704 && c2 <= 12730) : c2 < 42623 ? c2 < 42192 ? c2 < 13312 ? (c2 >= 12784 && c2 <= 12799) || (c2 >= 13056 && c2 <= 13183) : (c2 >= 13312 && c2 <= 19893) || (c2 >= 19968 && c2 <= 42124) : c2 < 42512 ? (c2 >= 42192 && c2 <= 42237) || (c2 >= 42240 && c2 <= 42508) : (c2 >= 42512 && c2 <= 42539) || (c2 >= 42560 && c2 <= 42606) : c2 < 42891 ? c2 < 42775 ? (c2 >= 42623 && c2 <= 42647) || (c2 >= 42656 && c2 <= 42725) : (c2 >= 42775 && c2 <= 42783) || (c2 >= 42786 && c2 <= 42888) : c2 < 42912 ? (c2 >= 42891 && c2 <= 42894) || (c2 >= 42896 && c2 <= 42899) : c2 >= 42912 && c2 <= 42922 : c2 < 43808 ? c2 < 43588 ? c2 < 43259 ? c2 < 43072 ? c2 < 43015 ? (c2 >= 43000 && c2 <= 43009) || (c2 >= 43011 && c2 <= 43013) : (c2 >= 43015 && c2 <= 43018) || (c2 >= 43020 && c2 <= 43042) : c2 < 43216 ? (c2 >= 43072 && c2 <= 43123) || (c2 >= 43138 && c2 <= 43187) : (c2 >= 43216 && c2 <= 43225) || (c2 >= 43250 && c2 <= 43255) : c2 < 43396 ? c2 < 43312 ? c2 == 43259 || (c2 >= 43264 && c2 <= 43301) : (c2 >= 43312 && c2 <= 43334) || (c2 >= 43360 && c2 <= 43388) : c2 < 43520 ? (c2 >= 43396 && c2 <= 43442) || (c2 >= 43471 && c2 <= 43481) : (c2 >= 43520 && c2 <= 43560) || (c2 >= 43584 && c2 <= 43586) : c2 < 43712 ? c2 < 43648 ? c2 < 43616 ? (c2 >= 43588 && c2 <= 43595) || (c2 >= 43600 && c2 <= 43609) : (c2 >= 43616 && c2 <= 43638) || c2 == 43642 : c2 < 43701 ? (c2 >= 43648 && c2 <= 43695) || c2 == 43697 : (c2 >= 43701 && c2 <= 43702) || (c2 >= 43705 && c2 <= 43709) : c2 < 43762 ? c2 < 43739 ? c2 == 43712 || c2 == 43714 : (c2 >= 43739 && c2 <= 43741) || (c2 >= 43744 && c2 <= 43754) : c2 < 43785 ? (c2 >= 43762 && c2 <= 43764) || (c2 >= 43777 && c2 <= 43782) : (c2 >= 43785 && c2 <= 43790) || (c2 >= 43793 && c2 <= 43798) : c2 < 64326 ? c2 < 64275 ? c2 < 44032 ? c2 < 43968 ? (c2 >= 43808 && c2 <= 43814) || (c2 >= 43816 && c2 <= 43822) : (c2 >= 43968 && c2 <= 44002) || (c2 >= 44016 && c2 <= 44025) : c2 < 55243 ? (c2 >= 44032 && c2 <= 55203) || (c2 >= 55216 && c2 <= 55238) : (c2 >= 55243 && c2 <= 55291) || (c2 >= 63744 && c2 <= 64262) : c2 < 64312 ? c2 < 64287 ? (c2 >= 64275 && c2 <= 64279) || c2 == 64285 : (c2 >= 64287 && c2 <= 64296) || (c2 >= 64298 && c2 <= 64310) : c2 < 64320 ? (c2 >= 64312 && c2 <= 64316) || c2 == 64318 : (c2 >= 64320 && c2 <= 64321) || (c2 >= 64323 && c2 <= 64324) : c2 < 65313 ? c2 < 65008 ? c2 < 64848 ? (c2 >= 64326 && c2 <= 64433) || (c2 >= 64467 && c2 <= 64829) : (c2 >= 64848 && c2 <= 64911) || (c2 >= 64914 && c2 <= 64967) : c2 < 65142 ? (c2 >= 65008 && c2 <= 65019) || (c2 >= 65136 && c2 <= 65140) : (c2 >= 65142 && c2 <= 65276) || (c2 >= 65296 && c2 <= 65305) : c2 < 65482 ? c2 < 65382 ? (c2 >= 65313 && c2 <= 65338) || (c2 >= 65345 && c2 <= 65370) : (c2 >= 65382 && c2 <= 65470) || (c2 >= 65474 && c2 <= 65479) : c2 < 65498 ? (c2 >= 65482 && c2 <= 65487) || (c2 >= 65490 && c2 <= 65495) : c2 >= 65498 && c2 <= 65500;
    }

    private static boolean B(char c2) {
        return c2 == '$' || c2 == '#';
    }

    public static boolean C(char[] cArr) {
        return E(cArr, 0, cArr.length);
    }

    public static boolean D(char[] cArr, int i) {
        return E(cArr, i, cArr.length);
    }

    public static boolean E(char[] cArr, int i, int i2) {
        while (i < i2) {
            if (cArr[i] > ' ') {
                return false;
            }
            i++;
        }
        return true;
    }

    public static String F(Object obj) {
        return G(obj != null ? obj.toString() : null);
    }

    public static String G(String str) {
        if (str == null) {
            return "null";
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + 4);
        sb.append('\"');
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt == '\\') {
                sb.append("\\\\");
            } else if (cCharAt >= ' ') {
                sb.append(cCharAt);
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\f') {
                sb.append("\\f");
            } else if (cCharAt == '\b') {
                sb.append("\\b");
            } else if (cCharAt == '\t') {
                sb.append("\\t");
            } else {
                sb.append("\\u00");
                sb.append(b0(cCharAt / 16));
                sb.append(b0(cCharAt & 15));
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    public static String H(Object obj) {
        return I(obj != null ? obj.toString() : null);
    }

    public static String I(String str) {
        if (str == null) {
            return "null";
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + 4);
        sb.append('\"');
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt == '\\') {
                sb.append("\\\\");
            } else if (cCharAt == '<') {
                sb.append("\\u003C");
            } else if (cCharAt >= ' ') {
                sb.append(cCharAt);
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\f') {
                sb.append("\\f");
            } else if (cCharAt == '\b') {
                sb.append("\\b");
            } else if (cCharAt == '\t') {
                sb.append("\\t");
            } else {
                sb.append("\\u00");
                sb.append(b0(cCharAt / 16));
                sb.append(b0(cCharAt & 15));
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    public static String J(String str) {
        return L(str, false);
    }

    public static String K(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"' || cCharAt == '\\' || cCharAt < ' ') {
                StringBuilder sb = new StringBuilder(length + 4);
                sb.append(str.substring(0, i));
                while (true) {
                    if (cCharAt == '\"') {
                        sb.append("\\\"");
                    } else if (cCharAt == '\\') {
                        sb.append("\\\\");
                    } else if (cCharAt >= ' ') {
                        sb.append(cCharAt);
                    } else if (cCharAt == '\n') {
                        sb.append("\\n");
                    } else if (cCharAt == '\r') {
                        sb.append("\\r");
                    } else if (cCharAt == '\f') {
                        sb.append("\\f");
                    } else if (cCharAt == '\b') {
                        sb.append("\\b");
                    } else if (cCharAt == '\t') {
                        sb.append("\\t");
                    } else {
                        sb.append("\\u00");
                        int i2 = cCharAt / 16;
                        sb.append((char) (i2 < 10 ? i2 + 48 : (i2 - 10) + 97));
                        int i3 = cCharAt & 15;
                        sb.append((char) (i3 < 10 ? i3 + 48 : (i3 - 10) + 97));
                    }
                    i++;
                    if (i >= length) {
                        return sb.toString();
                    }
                    cCharAt = str.charAt(i);
                }
            } else {
                i++;
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String L(String str, boolean z) {
        char cCharAt;
        char cCharAt2;
        int i;
        NullArgumentException.check("s", str);
        int length = str.length();
        StringBuilder sb = null;
        int i2 = 0;
        while (i2 < length) {
            char cCharAt3 = str.charAt(i2);
            if ((cCharAt3 <= '>' || cCharAt3 >= 127 || cCharAt3 == '\\') && cCharAt3 != ' ' && (cCharAt3 < 160 || cCharAt3 >= 8232)) {
                if (cCharAt3 <= 31) {
                    i = cCharAt3 == '\n' ? 110 : cCharAt3 == '\r' ? 114 : cCharAt3 == '\f' ? 102 : cCharAt3 == '\b' ? 98 : cCharAt3 == '\t' ? 116 : 1;
                    if (i == 0) {
                        if (sb == null) {
                            sb = new StringBuilder(length + 6);
                            sb.append(str.substring(0, i2));
                        }
                        sb.append('\\');
                        if (i > 32) {
                            sb.append((char) i);
                        } else if (i != 1) {
                            sb.append(cCharAt3);
                        } else if (z || cCharAt3 >= 256) {
                            sb.append('u');
                            sb.append(b0((cCharAt3 >> '\f') & 15));
                            sb.append(b0((cCharAt3 >> '\b') & 15));
                            sb.append(b0((cCharAt3 >> 4) & 15));
                            sb.append(b0(cCharAt3 & 15));
                        } else {
                            sb.append('x');
                            sb.append(b0(cCharAt3 >> 4));
                            sb.append(b0(cCharAt3 & 15));
                        }
                    } else if (sb != null) {
                        sb.append(cCharAt3);
                    }
                } else if (cCharAt3 != '\"') {
                    if (cCharAt3 == '\'') {
                        i = z ? 0 : 3;
                    } else {
                        if (cCharAt3 != '\\' && (cCharAt3 != '/' || (i2 != 0 && str.charAt(i2 - 1) != '<'))) {
                            if (cCharAt3 == '>') {
                                if (i2 == 0 || (((cCharAt2 = str.charAt(i2 + (-1))) == ']' || cCharAt2 == '-') && (i2 == 1 || str.charAt(i2 + (-2)) == cCharAt2))) {
                                    if (z) {
                                    }
                                }
                            } else if (cCharAt3 != '<' ? (cCharAt3 < 127 || cCharAt3 > 159) && cCharAt3 != 8232 && cCharAt3 != 8233 : i2 != length - 1 && (cCharAt = str.charAt(i2 + 1)) != '!' && cCharAt != '?') {
                            }
                        }
                    }
                    if (i == 0) {
                    }
                }
            }
            i2++;
        }
        return sb == null ? str : sb.toString();
    }

    public static String M(String str) {
        return L(str, true);
    }

    public static String N(String str, int i) {
        return O(str, i, ' ');
    }

    public static String O(String str, int i, char c2) {
        int length = str.length();
        if (i <= length) {
            return str;
        }
        StringBuilder sb = new StringBuilder(i);
        int i2 = i - length;
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(c2);
        }
        sb.append(str);
        return sb.toString();
    }

    public static String P(String str, int i, String str2) {
        int length = str.length();
        if (i <= length) {
            return str;
        }
        StringBuilder sb = new StringBuilder(i);
        int i2 = i - length;
        int length2 = str2.length();
        if (length2 == 0) {
            throw new IllegalArgumentException("The \"filling\" argument can't be 0 length string.");
        }
        int i3 = i2 / length2;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(str2);
        }
        int i5 = i2 % length2;
        for (int i6 = 0; i6 < i5; i6++) {
            sb.append(str2.charAt(i6));
        }
        sb.append(str);
        return sb.toString();
    }

    private static boolean Q(String str, int i) {
        if (i == 0) {
            return true;
        }
        if (str.charAt(i - 1) != ']') {
            return false;
        }
        return i == 1 || str.charAt(i + (-2)) == ']';
    }

    public static String R(String str, String str2, String str3) {
        return S(str, str2, str3, false, false);
    }

    public static String S(String str, String str2, String str3, boolean z, boolean z2) {
        int length = str2.length();
        int i = 0;
        if (length == 0) {
            int length2 = str3.length();
            if (length2 == 0) {
                return str;
            }
            if (z2) {
                return str3 + str;
            }
            int length3 = str.length();
            StringBuilder sb = new StringBuilder(((length3 + 1) * length2) + length3);
            sb.append(str3);
            while (i < length3) {
                sb.append(str.charAt(i));
                sb.append(str3);
                i++;
            }
            return sb.toString();
        }
        if (z) {
            str2 = str2.toLowerCase();
        }
        String lowerCase = z ? str.toLowerCase() : str;
        int iIndexOf = lowerCase.indexOf(str2);
        if (iIndexOf == -1) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + (Math.max(str3.length() - length, 0) * 3));
        do {
            sb2.append(str.substring(i, iIndexOf));
            sb2.append(str3);
            i = iIndexOf + length;
            iIndexOf = lowerCase.indexOf(str2, i);
            if (iIndexOf == -1) {
                break;
            }
        } while (!z2);
        sb2.append(str.substring(i));
        return sb2.toString();
    }

    public static String T(String str, int i) {
        return U(str, i, ' ');
    }

    public static String U(String str, int i, char c2) {
        int length = str.length();
        if (i <= length) {
            return str;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        int i2 = i - length;
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(c2);
        }
        return sb.toString();
    }

    public static String V(String str, int i, String str2) {
        int length = str.length();
        if (i <= length) {
            return str;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        int i2 = i - length;
        int length2 = str2.length();
        if (length2 == 0) {
            throw new IllegalArgumentException("The \"filling\" argument can't be 0 length string.");
        }
        int i3 = length % length2;
        int i4 = length2 - i3 <= i2 ? length2 : i3 + i2;
        for (int i5 = i3; i5 < i4; i5++) {
            sb.append(str2.charAt(i5));
        }
        int i6 = i2 - (i4 - i3);
        int i7 = i6 / length2;
        for (int i8 = 0; i8 < i7; i8++) {
            sb.append(str2);
        }
        int i9 = i6 % length2;
        for (int i10 = 0; i10 < i9; i10++) {
            sb.append(str2.charAt(i10));
        }
        return sb.toString();
    }

    private static boolean W(char c2, boolean z) {
        return (c2 >= 'a' && c2 <= 'z') || (c2 >= 'A' && c2 <= 'Z') || ((c2 >= '0' && c2 <= '9') || c2 == '_' || c2 == '-' || c2 == '.' || c2 == '!' || c2 == '~' || ((c2 >= '\'' && c2 <= '*') || (z && c2 == '/')));
    }

    private static int X(char[] cArr, char[] cArr2, int i) {
        int length = cArr.length;
        int i2 = 0;
        while (i2 < length) {
            cArr2[i] = cArr[i2];
            i2++;
            i++;
        }
        return i;
    }

    public static String[] Y(String str, char c2) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        int i3 = 1;
        while (true) {
            int iIndexOf = str.indexOf(c2, i2);
            if (iIndexOf == -1) {
                break;
            }
            i3++;
            i2 = iIndexOf + 1;
        }
        String[] strArr = new String[i3];
        int i4 = 0;
        while (i <= length) {
            int iIndexOf2 = str.indexOf(c2, i);
            if (iIndexOf2 == -1) {
                iIndexOf2 = length;
            }
            strArr[i4] = str.substring(i, iIndexOf2);
            i = iIndexOf2 + 1;
            i4++;
        }
        return strArr;
    }

    public static String[] Z(String str, String str2, boolean z) {
        int length = str2.length();
        String lowerCase = z ? str.toLowerCase() : str;
        int length2 = str.length();
        int i = 0;
        if (length == 0) {
            String[] strArr = new String[length2];
            while (i < length2) {
                strArr[i] = String.valueOf(str.charAt(i));
                i++;
            }
            return strArr;
        }
        if (z) {
            str2 = str2.toLowerCase();
        }
        int i2 = 1;
        int i3 = 0;
        while (true) {
            int iIndexOf = lowerCase.indexOf(str2, i3);
            if (iIndexOf == -1) {
                break;
            }
            i2++;
            i3 = iIndexOf + length;
        }
        String[] strArr2 = new String[i2];
        int i4 = 0;
        while (i <= length2) {
            int iIndexOf2 = lowerCase.indexOf(str2, i);
            if (iIndexOf2 == -1) {
                iIndexOf2 = length2;
            }
            strArr2[i4] = str.substring(i, iIndexOf2);
            i = iIndexOf2 + length;
            i4++;
        }
        return strArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str) throws ParseException {
        int i;
        int i2;
        int i3;
        int iIndexOf = str.indexOf(92);
        if (iIndexOf == -1) {
            return str;
        }
        int length = str.length() - 1;
        StringBuilder sb = new StringBuilder(length);
        int i4 = 0;
        do {
            sb.append(str.substring(i4, iIndexOf));
            if (iIndexOf >= length) {
                throw new ParseException("The last character of string literal is backslash", 0, 0);
            }
            char cCharAt = str.charAt(iIndexOf + 1);
            if (cCharAt == '\"') {
                sb.append('\"');
            } else if (cCharAt != '\'') {
                if (cCharAt == '=') {
                    sb.append(cCharAt);
                } else if (cCharAt == '\\') {
                    sb.append('\\');
                } else if (cCharAt == 'l') {
                    sb.append('<');
                } else if (cCharAt == 'n') {
                    sb.append('\n');
                } else if (cCharAt == 'r') {
                    sb.append('\r');
                } else if (cCharAt == 't') {
                    sb.append('\t');
                } else if (cCharAt == 'x') {
                    int i5 = iIndexOf + 2;
                    int i6 = i5 + 3;
                    if (length <= i6) {
                        i6 = length;
                    }
                    int i7 = i5;
                    int i8 = 0;
                    while (i7 <= i6) {
                        char cCharAt2 = str.charAt(i7);
                        if (cCharAt2 < '0' || cCharAt2 > '9') {
                            if (cCharAt2 >= 'a' && cCharAt2 <= 'f') {
                                i = i8 << 4;
                                i2 = cCharAt2 - 'a';
                            } else {
                                if (cCharAt2 < 'A' || cCharAt2 > 'F') {
                                    break;
                                }
                                i = i8 << 4;
                                i2 = cCharAt2 - 'A';
                            }
                            i3 = i2 + 10;
                        } else {
                            i = i8 << 4;
                            i3 = cCharAt2 - '0';
                        }
                        i8 = i + i3;
                        i7++;
                    }
                    if (i5 >= i7) {
                        throw new ParseException("Invalid \\x escape in a string literal", 0, 0);
                    }
                    sb.append((char) i8);
                    i4 = i7;
                } else if (cCharAt != '{') {
                    if (cCharAt == 'a') {
                        sb.append('&');
                    } else if (cCharAt == 'b') {
                        sb.append('\b');
                    } else if (cCharAt == 'f') {
                        sb.append('\f');
                    } else {
                        if (cCharAt != 'g') {
                            throw new ParseException("Invalid escape sequence (\\" + cCharAt + ") in a string literal", 0, 0);
                        }
                        sb.append('>');
                    }
                }
                iIndexOf = str.indexOf(92, i4);
            } else {
                sb.append('\'');
            }
            i4 = iIndexOf + 2;
            iIndexOf = str.indexOf(92, i4);
        } while (iIndexOf != -1);
        sb.append(str.substring(i4));
        return sb.toString();
    }

    private static String a0(int i, char c2) {
        int i2 = 1;
        if (i < 1) {
            throw new IllegalArgumentException("Can't convert 0 or negative numbers to latin-number: " + i);
        }
        int i3 = 1;
        while (true) {
            int i4 = i2 * 26;
            int i5 = i3 + i4;
            if (i5 > i) {
                break;
            }
            i2 = i4;
            i3 = i5;
        }
        StringBuilder sb = new StringBuilder();
        while (i2 != 0) {
            int i6 = (i - i3) / i2;
            sb.append((char) (c2 + i6));
            i3 += i6 * i2;
            i2 /= 26;
        }
        return sb.toString();
    }

    public static String b(String str, char c2) {
        return c(str, c2, false);
    }

    private static char b0(int i) {
        return (char) (i < 10 ? i + 48 : (i - 10) + 65);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String c(String str, char c2, boolean z) {
        char c3;
        int length = str.length();
        if (c2 == 0) {
            c3 = 0;
        } else {
            c3 = '\'';
            if (c2 != '\"') {
                if (c2 != '\'') {
                    throw new IllegalArgumentException("Unsupported quotation character: " + c2);
                }
                c3 = '\"';
            }
        }
        int length2 = f22836a.length;
        StringBuilder sb = null;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            char c4 = '=';
            if (cCharAt == '=') {
                if (i <= 0 || str.charAt(i - 1) != '[') {
                    c4 = 0;
                }
            } else if (cCharAt < length2) {
                c4 = f22836a[cCharAt];
            } else {
                c4 = '{';
                if (cCharAt != '{' || i <= 0 || !B(str.charAt(i - 1))) {
                }
            }
            if (c4 != 0 && c4 != c3) {
                if (sb == null) {
                    sb = new StringBuilder(str.length() + 4 + (z ? 2 : 0));
                    if (z) {
                        sb.append(c2);
                    }
                    sb.append(str.substring(0, i));
                }
                if (c4 == 1) {
                    sb.append("\\x00");
                    int i2 = (cCharAt >> 4) & 15;
                    char c5 = (char) (cCharAt & 15);
                    sb.append((char) (i2 < 10 ? i2 + 48 : (i2 - 10) + 65));
                    sb.append((char) (c5 < '\n' ? c5 + '0' : (c5 - '\n') + 65));
                } else {
                    sb.append('\\');
                    sb.append(c4);
                }
            } else if (sb != null) {
                sb.append(cCharAt);
            }
        }
        if (sb != null) {
            if (z) {
                sb.append(c2);
            }
            return sb.toString();
        }
        if (!z) {
            return str;
        }
        return c2 + str + c2;
    }

    public static String c0(int i) {
        return a0(i, 'a');
    }

    @Deprecated
    public static String d(String str) {
        return n(str);
    }

    public static String d0(int i) {
        return a0(i, 'A');
    }

    public static String e(String str) {
        int length = str.length();
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '{' || cCharAt == '}' || cCharAt == '\\') {
                if (i == -1) {
                    i = i4;
                }
                i2++;
                i3 = i4;
            }
        }
        if (i == -1) {
            return str;
        }
        char[] cArr = new char[i2 + length];
        if (i != 0) {
            str.getChars(0, i, cArr, 0);
        }
        int i5 = i;
        while (i <= i3) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 == '{' || cCharAt2 == '}' || cCharAt2 == '\\') {
                cArr[i5] = '\\';
                i5++;
            }
            cArr[i5] = cCharAt2;
            i++;
            i5++;
        }
        if (i3 != length - 1) {
            str.getChars(i3 + 1, length, cArr, i5);
        }
        return String.valueOf(cArr);
    }

    public static String e0(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return obj.toString();
        } catch (Throwable th) {
            return w(obj, th);
        }
    }

    public static void f(String str, Writer writer) throws IOException {
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '{' || cCharAt == '}' || cCharAt == '\\') {
                int i3 = i2 - i;
                if (i3 != 0) {
                    writer.write(str, i, i3);
                }
                writer.write(92);
                i = i2;
            }
        }
        if (i < length) {
            writer.write(str, i, length - i);
        }
    }

    public static int f0(String str) {
        return new Version(str).intValue();
    }

    public static String g(String str, String str2) throws UnsupportedEncodingException {
        return h(str, str2, false);
    }

    private static String h(String str, String str2, boolean z) throws UnsupportedEncodingException {
        int length = str.length();
        int i = 0;
        while (i < length && W(str.charAt(i), z)) {
            i++;
        }
        if (i == length) {
            return str;
        }
        StringBuilder sb = new StringBuilder((length / 3) + length + 2);
        sb.append(str.substring(0, i));
        int i2 = i + 1;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (W(cCharAt, z)) {
                if (i != -1) {
                    for (byte b2 : str.substring(i, i2).getBytes(str2)) {
                        sb.append('%');
                        int i3 = b2 & ei.m;
                        int i4 = (b2 >> 4) & 15;
                        sb.append((char) (i4 < 10 ? i4 + 48 : (i4 - 10) + 65));
                        sb.append((char) (i3 < 10 ? i3 + 48 : (i3 - 10) + 65));
                    }
                    i = -1;
                }
                sb.append(cCharAt);
            } else if (i == -1) {
                i = i2;
            }
            i2++;
        }
        if (i != -1) {
            for (byte b3 : str.substring(i, i2).getBytes(str2)) {
                sb.append('%');
                int i5 = b3 & ei.m;
                int i6 = (b3 >> 4) & 15;
                sb.append((char) (i6 < 10 ? i6 + 48 : (i6 - 10) + 65));
                sb.append((char) (i5 < 10 ? i5 + 48 : (i5 - 10) + 65));
            }
        }
        return sb.toString();
    }

    public static String i(String str, String str2) throws UnsupportedEncodingException {
        return h(str, str2, true);
    }

    public static String j(String str) {
        return q(str, true, true, f);
    }

    public static void k(String str, Writer writer) throws IOException {
        r(str, f, writer);
    }

    public static String l(String str) {
        return q(str, true, true, g);
    }

    public static void m(String str, Writer writer) throws IOException {
        r(str, g, writer);
    }

    public static String n(String str) {
        return q(str, true, true, null);
    }

    public static String o(String str) {
        return q(str, false, false, null);
    }

    public static String p(String str) {
        return q(str, false, true, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String q(String str, boolean z, boolean z2, char[] cArr) {
        int length;
        int length2 = str.length();
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length2; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt != '\"') {
                if (cCharAt == '<') {
                    length = f22837b.length;
                } else if (cCharAt != '>') {
                    if (cCharAt == '&') {
                        length = d.length;
                    } else if (cCharAt == '\'' && cArr != null) {
                        length = cArr.length;
                    }
                } else if (z || Q(str, i4)) {
                    length = f22838c.length;
                }
                i2 += length - 1;
                if (i == -1) {
                    i = i4;
                }
                i3 = i4;
            } else if (z2) {
                length = e.length;
                i2 += length - 1;
                if (i == -1) {
                }
                i3 = i4;
            }
        }
        if (i == -1) {
            return str;
        }
        char[] cArr2 = new char[i2 + length2];
        if (i != 0) {
            str.getChars(0, i, cArr2, 0);
        }
        int iX = i;
        while (i <= i3) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 != '\"') {
                if (cCharAt2 == '<') {
                    iX = X(f22837b, cArr2, iX);
                } else if (cCharAt2 != '>') {
                    if (cCharAt2 == '&') {
                        iX = X(d, cArr2, iX);
                    } else if (cCharAt2 == '\'' && cArr != null) {
                        iX = X(cArr, cArr2, iX);
                    } else {
                        cArr2[iX] = cCharAt2;
                        iX++;
                    }
                } else if (z || Q(str, i)) {
                    iX = X(f22838c, cArr2, iX);
                }
            } else if (z2) {
                iX = X(e, cArr2, iX);
            }
            i++;
        }
        if (i3 != length2 - 1) {
            str.getChars(i3 + 1, length2, cArr2, iX);
        }
        return String.valueOf(cArr2);
    }

    private static void r(String str, char[] cArr, Writer writer) throws IOException {
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '<' || cCharAt == '>' || cCharAt == '&' || cCharAt == '\"' || cCharAt == '\'') {
                int i3 = i2 - i;
                if (i3 != 0) {
                    writer.write(str, i, i3);
                }
                i = i2 + 1;
                if (cCharAt == '\"') {
                    writer.write(e);
                } else if (cCharAt == '&') {
                    writer.write(d);
                } else if (cCharAt == '<') {
                    writer.write(f22837b);
                } else if (cCharAt != '>') {
                    writer.write(cArr);
                } else {
                    writer.write(f22838c);
                }
            }
        }
        if (i < length) {
            writer.write(str, i, length - i);
        }
    }

    public static String s(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, " \t\r\n", true);
        StringBuilder sb = new StringBuilder(str.length());
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            sb.append(strNextToken.substring(0, 1).toUpperCase());
            sb.append(strNextToken.substring(1).toLowerCase());
        }
        return sb.toString();
    }

    public static String t(String str) {
        return str.endsWith(HttpClient.NEWLINE) ? str.substring(0, str.length() - 2) : (str.endsWith("\r") || str.endsWith("\n")) ? str.substring(0, str.length() - 1) : str;
    }

    private static char[] u() {
        char[] cArr = new char[93];
        for (int i = 0; i < 32; i++) {
            cArr[i] = 1;
        }
        cArr[92] = '\\';
        cArr[39] = '\'';
        cArr[34] = '\"';
        cArr[60] = 'l';
        cArr[62] = 'g';
        cArr[38] = 'a';
        cArr[8] = 'b';
        cArr[9] = 't';
        cArr[10] = 'n';
        cArr[12] = 'f';
        cArr[13] = 'r';
        return cArr;
    }

    public static Locale v(String str) {
        if (str == null) {
            return null;
        }
        Locale.getDefault();
        if (str.length() > 0 && str.charAt(0) == '\"') {
            str = str.substring(1, str.length() - 1);
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",_ ");
        String strNextToken = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : "";
        String strNextToken2 = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : "";
        return !stringTokenizer.hasMoreTokens() ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, stringTokenizer.nextToken());
    }

    private static String w(Object obj, Throwable th) {
        String strI;
        try {
            strI = th.toString();
        } catch (Throwable unused) {
            strI = ClassUtil.i(th);
        }
        return "[" + ClassUtil.i(obj) + ".toString() failed: " + strI + "]";
    }

    public static String x(String str) {
        char c2 = '\"';
        if (str.indexOf(34) != -1 && str.indexOf(39) == -1) {
            c2 = '\'';
        }
        return c(str, c2, true);
    }

    public static boolean y(String str) {
        if (str.startsWith("\"")) {
            str = str.substring(1, str.length() - 1);
        }
        if (str.equalsIgnoreCase("n") || str.equalsIgnoreCase("no") || str.equalsIgnoreCase("f") || str.equalsIgnoreCase(RequestConstant.FALSE)) {
            return false;
        }
        if (str.equalsIgnoreCase("y") || str.equalsIgnoreCase("yes") || str.equalsIgnoreCase("t") || str.equalsIgnoreCase(RequestConstant.TRUE)) {
            return true;
        }
        throw new IllegalArgumentException("Illegal boolean value: " + str);
    }

    public static boolean z(char c2) {
        return A(c2) || (c2 >= '0' && c2 <= '9');
    }
}
