package defpackage;

import android.content.Context;
import ms.bz.bd.c.Pgl.m0;
import ms.bz.bd.c.Pgl.n0;

/* JADX INFO: loaded from: classes5.dex */
public final class wt2 {
    public static synchronized vt2 a(String str) {
        m0 m0VarE;
        m0VarE = n0.e(str);
        return m0VarE != null ? new vt2(m0VarE) : null;
    }

    public static synchronized boolean b(Context context, ut2 ut2Var) {
        return n0.d(context, ut2Var.b());
    }

    public static synchronized void c(String str) {
        n0.c(str);
    }
}
