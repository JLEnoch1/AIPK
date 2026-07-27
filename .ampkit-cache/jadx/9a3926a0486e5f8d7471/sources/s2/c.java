package s2;

import com.google.android.exoplayer2.util.y;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13446c;

    private c(int i6, int i7, String str) {
        this.f13444a = i6;
        this.f13445b = i7;
        this.f13446c = str;
    }

    public static c a(y yVar) {
        String str;
        yVar.N(2);
        int iA = yVar.A();
        int i6 = iA >> 1;
        int iA2 = ((yVar.A() >> 3) & 31) | ((iA & 1) << 5);
        if (i6 == 4 || i6 == 5 || i6 == 7) {
            str = "dvhe";
        } else if (i6 == 8) {
            str = "hev1";
        } else {
            if (i6 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder(str.length() + 26);
        sb.append(str);
        sb.append(".0");
        sb.append(i6);
        sb.append(".0");
        sb.append(iA2);
        return new c(i6, iA2, sb.toString());
    }
}
