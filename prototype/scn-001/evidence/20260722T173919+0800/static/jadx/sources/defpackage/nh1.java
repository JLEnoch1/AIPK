package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class nh1 {
    public static boolean a(Context context) {
        if (lh1.p(context) == null) {
            return false;
        }
        return lh1.n();
    }

    public static String b(Context context) {
        lh1 lh1VarP = lh1.p(context);
        if (lh1VarP == null) {
            return null;
        }
        return lh1VarP.u();
    }
}
