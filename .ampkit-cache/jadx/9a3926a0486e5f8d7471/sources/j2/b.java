package j2;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11432e;

    private b(int i6, int i7, int i8, int i9, int i10) {
        this.f11428a = i6;
        this.f11429b = i7;
        this.f11430c = i8;
        this.f11431d = i9;
        this.f11432e = i10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b a(String str) {
        com.google.android.exoplayer2.util.a.a(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        int i9 = -1;
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            String strS0 = s0.S0(strArrSplit[i10].trim());
            strS0.hashCode();
            switch (strS0) {
                case "end":
                    i7 = i10;
                    break;
                case "text":
                    i9 = i10;
                    break;
                case "start":
                    i6 = i10;
                    break;
                case "style":
                    i8 = i10;
                    break;
            }
        }
        if (i6 == -1 || i7 == -1) {
            return null;
        }
        return new b(i6, i7, i8, i9, strArrSplit.length);
    }
}
