package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class lk0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23938c;

    private lk0(int i, int i2, String str) {
        this.f23936a = i;
        this.f23937b = i2;
        this.f23938c = str;
    }

    @Nullable
    public static lk0 a(cq2 cq2Var) {
        String str;
        cq2Var.T(2);
        int iF = cq2Var.F();
        int i = iF >> 1;
        int iF2 = ((cq2Var.F() >> 3) & 31) | ((iF & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else {
            if (i != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i);
        sb.append(iF2 >= 10 ? "." : ".0");
        sb.append(iF2);
        return new lk0(i, iF2, sb.toString());
    }
}
