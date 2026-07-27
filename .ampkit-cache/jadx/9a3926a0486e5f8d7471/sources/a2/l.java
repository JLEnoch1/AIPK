package a2;

import java.util.Locale;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f127d;

    private l(String[] strArr, int[] iArr, String[] strArr2, int i6) {
        this.f124a = strArr;
        this.f125b = iArr;
        this.f126c = strArr2;
        this.f127d = i6;
    }

    public static l b(String str) {
        String[] strArr = new String[5];
        int[] iArr = new int[4];
        String[] strArr2 = new String[4];
        return new l(strArr, iArr, strArr2, c(str, strArr, iArr, strArr2));
    }

    private static int c(String str, String[] strArr, int[] iArr, String[] strArr2) {
        String strSubstring;
        strArr[0] = HttpUrl.FRAGMENT_ENCODE_SET;
        int length = 0;
        int i6 = 0;
        while (length < str.length()) {
            int iIndexOf = str.indexOf("$", length);
            if (iIndexOf == -1) {
                String strValueOf = String.valueOf(strArr[i6]);
                String strValueOf2 = String.valueOf(str.substring(length));
                strArr[i6] = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
                length = str.length();
            } else if (iIndexOf != length) {
                String strValueOf3 = String.valueOf(strArr[i6]);
                String strValueOf4 = String.valueOf(str.substring(length, iIndexOf));
                strArr[i6] = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
                length = iIndexOf;
            } else if (str.startsWith("$$", length)) {
                strArr[i6] = String.valueOf(strArr[i6]).concat("$");
                length += 2;
            } else {
                int i7 = length + 1;
                int iIndexOf2 = str.indexOf("$", i7);
                String strSubstring2 = str.substring(i7, iIndexOf2);
                if (strSubstring2.equals("RepresentationID")) {
                    iArr[i6] = 1;
                } else {
                    int iIndexOf3 = strSubstring2.indexOf("%0");
                    if (iIndexOf3 != -1) {
                        strSubstring = strSubstring2.substring(iIndexOf3);
                        if (!strSubstring.endsWith("d") && !strSubstring.endsWith("x")) {
                            strSubstring = strSubstring.concat("d");
                        }
                        strSubstring2 = strSubstring2.substring(0, iIndexOf3);
                    } else {
                        strSubstring = "%01d";
                    }
                    strSubstring2.hashCode();
                    switch (strSubstring2) {
                        case "Number":
                            iArr[i6] = 2;
                            break;
                        case "Time":
                            iArr[i6] = 4;
                            break;
                        case "Bandwidth":
                            iArr[i6] = 3;
                            break;
                        default:
                            throw new IllegalArgumentException(str.length() != 0 ? "Invalid template: ".concat(str) : new String("Invalid template: "));
                    }
                    strArr2[i6] = strSubstring;
                }
                i6++;
                strArr[i6] = HttpUrl.FRAGMENT_ENCODE_SET;
                length = iIndexOf2 + 1;
            }
        }
        return i6;
    }

    public String a(String str, long j6, int i6, long j7) {
        String str2;
        StringBuilder sb = new StringBuilder();
        int i7 = 0;
        while (true) {
            int i8 = this.f127d;
            if (i7 >= i8) {
                sb.append(this.f124a[i8]);
                return sb.toString();
            }
            sb.append(this.f124a[i7]);
            int i9 = this.f125b[i7];
            if (i9 == 1) {
                sb.append(str);
            } else {
                if (i9 == 2) {
                    str2 = String.format(Locale.US, this.f126c[i7], Long.valueOf(j6));
                } else if (i9 == 3) {
                    str2 = String.format(Locale.US, this.f126c[i7], Integer.valueOf(i6));
                } else if (i9 == 4) {
                    str2 = String.format(Locale.US, this.f126c[i7], Long.valueOf(j7));
                }
                sb.append(str2);
            }
            i7++;
        }
    }
}
