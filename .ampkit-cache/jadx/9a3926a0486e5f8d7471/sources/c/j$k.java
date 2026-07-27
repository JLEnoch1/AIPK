package c;

import k5.d;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes2.dex */
final class j$k implements j$g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String[] f3191c = {"+HH", "+HHmm", "+HH:mm", "+HHMM", "+HH:MM", "+HHMMss", "+HH:MM:ss", "+HHMMSS", "+HH:MM:SS"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final j$k f3192d = new j$k("+HH:MM:ss", "Z");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3194b;

    static {
        new j$k("+HH:MM:ss", "0");
    }

    j$k(String str, String str2) {
        int i6 = 0;
        while (true) {
            String[] strArr = f3191c;
            if (i6 >= 9) {
                throw new IllegalArgumentException("Invalid zone offset pattern: ".concat(str));
            }
            if (strArr[i6].equals(str)) {
                this.f3194b = i6;
                this.f3193a = str2;
                return;
            }
            i6++;
        }
    }

    @Override // c.j$g
    public final boolean a(j$r j_r, StringBuilder sb) {
        Long lE = j_r.e(d.j$a.OFFSET_SECONDS);
        if (lE == null) {
            return false;
        }
        long jLongValue = lE.longValue();
        int i6 = (int) jLongValue;
        if (jLongValue != i6) {
            throw new ArithmeticException();
        }
        if (i6 == 0) {
            sb.append(this.f3193a);
        } else {
            int iAbs = Math.abs((i6 / 3600) % 100);
            int iAbs2 = Math.abs((i6 / 60) % 60);
            int iAbs3 = Math.abs(i6 % 60);
            int length = sb.length();
            sb.append(i6 < 0 ? "-" : d.ANY_NON_NULL_MARKER);
            sb.append((char) ((iAbs / 10) + 48));
            sb.append((char) ((iAbs % 10) + 48));
            int i7 = this.f3194b;
            if (i7 >= 3 || (i7 >= 1 && iAbs2 > 0)) {
                int i8 = i7 % 2;
                sb.append(i8 == 0 ? ":" : HttpUrl.FRAGMENT_ENCODE_SET);
                sb.append((char) ((iAbs2 / 10) + 48));
                sb.append((char) ((iAbs2 % 10) + 48));
                iAbs += iAbs2;
                if (i7 >= 7 || (i7 >= 5 && iAbs3 > 0)) {
                    sb.append(i8 != 0 ? HttpUrl.FRAGMENT_ENCODE_SET : ":");
                    sb.append((char) ((iAbs3 / 10) + 48));
                    sb.append((char) ((iAbs3 % 10) + 48));
                    iAbs += iAbs3;
                }
            }
            if (iAbs == 0) {
                sb.setLength(length);
                sb.append(this.f3193a);
            }
        }
        return true;
    }

    public final String toString() {
        return "Offset(" + f3191c[this.f3194b] + ",'" + this.f3193a.replace("'", "''") + "')";
    }
}
