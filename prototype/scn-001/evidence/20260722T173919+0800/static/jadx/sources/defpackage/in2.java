package defpackage;

import android.content.Context;
import defpackage.au4;

/* JADX INFO: loaded from: classes4.dex */
public class in2 {
    public static void a(Context context) {
        rp4.f25978b = au4.b.f1920a.b(context.getApplicationContext());
        rp4.f25977a = true;
    }

    public static boolean b() {
        if (rp4.f25977a) {
            return rp4.f25978b;
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    public static String c(Context context) {
        if (rp4.f25977a) {
            return au4.b.f1920a.a(context.getApplicationContext(), "OUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }
}
