package com.secret.prettyhezi.Payment;

import com.secret.prettyhezi.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b[] f7055a;

    public static b a(int i6) {
        if (f7055a == null) {
            return null;
        }
        int i7 = 0;
        while (true) {
            b[] bVarArr = f7055a;
            if (i7 >= bVarArr.length) {
                return null;
            }
            b bVar = bVarArr[i7];
            if (bVar.type == i6) {
                return bVar;
            }
            i7++;
        }
    }

    public static String b(int i6) {
        if (i6 == 1) {
            return "支付宝";
        }
        if (i6 != 2) {
            return null;
        }
        return "微信";
    }

    public static int c(int i6) {
        if (i6 == 1) {
            return R.drawable.ali;
        }
        if (i6 != 2) {
            return 0;
        }
        return R.drawable.wx;
    }

    public static int d(int i6) {
        b bVarA = a(i6);
        if (bVarA == null) {
            return 0;
        }
        return bVarA.status == 0 ? 1 : 2;
    }
}
