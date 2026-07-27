package defpackage;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class si5 implements xq4 {
    @Override // defpackage.xq4
    public boolean a(ml5 ml5Var, int i, mh5 mh5Var, lz4 lz4Var) {
        if (ml5Var == null) {
            return false;
        }
        return qr4.e(ml5Var, !TextUtils.isEmpty(ml5Var.h()) ? ze5.f(ij5.getContext()).c(ml5Var.h(), null, true) : ze5.f(ij5.getContext()).t(ml5Var.j()), i, mh5Var, true, lz4Var);
    }
}
