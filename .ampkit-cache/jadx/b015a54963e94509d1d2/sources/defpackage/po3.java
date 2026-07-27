package defpackage;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes3.dex */
final class po3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25298c;
    public final int d;
    public final int e;

    private po3(int i, int i2, int i3, int i4, int i5) {
        this.f25296a = i;
        this.f25297b = i2;
        this.f25298c = i3;
        this.d = i4;
        this.e = i5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0032  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static po3 a(String str) {
        mf.a(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), Constants.ACCEPT_TIME_SEPARATOR_SP);
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < strArrSplit.length; i5++) {
            String strE = lf.e(strArrSplit[i5].trim());
            strE.hashCode();
            switch (strE) {
                case "end":
                    i2 = i5;
                    break;
                case "text":
                    i4 = i5;
                    break;
                case "start":
                    i = i5;
                    break;
                case "style":
                    i3 = i5;
                    break;
            }
        }
        if (i == -1 || i2 == -1 || i4 == -1) {
            return null;
        }
        return new po3(i, i2, i3, i4, strArrSplit.length);
    }
}
