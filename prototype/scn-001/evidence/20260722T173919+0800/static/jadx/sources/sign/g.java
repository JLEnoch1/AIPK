package sign;

import defpackage.xo4;

/* JADX INFO: loaded from: classes4.dex */
public class g extends Exception {
    public g(String str) {
        super(str);
    }

    public static String a(int i) {
        return i == 1 ? xo4.a("THID_KEY_ERROR:", i) : i == 2 ? xo4.a("THID_LIC_EXPIRED:", i) : i == 3 ? xo4.a("THID_LIC_ERROR:", i) : i == 4 ? xo4.a("THID_MODEL_ERROR:", i) : i == 5 ? xo4.a("THID_NEED_INIT:", i) : xo4.a("unknown error:", i);
    }

    public g(int i) {
        super(a(i));
    }
}
