package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class v extends u {
    public static Integer f(String str) {
        kotlin.jvm.internal.l.d(str, "<this>");
        return g(str, 10);
    }

    public static final Integer g(String str, int i6) {
        boolean z5;
        int i7;
        int i8;
        kotlin.jvm.internal.l.d(str, "<this>");
        b.a(i6);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i9 = 0;
        char cCharAt = str.charAt(0);
        int i10 = -2147483647;
        if (kotlin.jvm.internal.l.e(cCharAt, 48) < 0) {
            i7 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                i10 = Integer.MIN_VALUE;
                z5 = true;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z5 = false;
            }
        } else {
            z5 = false;
            i7 = 0;
        }
        int i11 = -59652323;
        while (i7 < length) {
            int iB = b.b(str.charAt(i7), i6);
            if (iB < 0) {
                return null;
            }
            if ((i9 < i11 && (i11 != -59652323 || i9 < (i11 = i10 / i6))) || (i8 = i9 * i6) < i10 + iB) {
                return null;
            }
            i9 = i8 - iB;
            i7++;
        }
        return z5 ? Integer.valueOf(i9) : Integer.valueOf(-i9);
    }
}
