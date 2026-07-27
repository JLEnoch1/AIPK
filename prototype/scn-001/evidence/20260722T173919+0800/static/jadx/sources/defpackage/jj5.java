package defpackage;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class jj5 implements s65 {
    @Override // defpackage.s65
    public boolean a(ml5 ml5Var, int i, mh5 mh5Var) {
        if (ml5Var == null) {
            return false;
        }
        return qr4.e(ml5Var, !TextUtils.isEmpty(ml5Var.h()) ? ze5.f(null).c(ml5Var.h(), null, true) : ze5.f(null).t(ml5Var.j()), i, mh5Var, false, null);
    }
}
