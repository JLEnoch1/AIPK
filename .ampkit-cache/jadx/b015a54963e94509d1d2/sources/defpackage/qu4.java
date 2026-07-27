package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class qu4 extends by4 {
    @Override // defpackage.t25
    public zk a(Context context, int i, Intent intent) {
        if (4103 != i && 4098 != i) {
            return null;
        }
        zk zkVarC = c(intent);
        b25.o().e((s70) zkVarC, "push_transmit", i);
        return zkVarC;
    }

    protected zk c(Intent intent) {
        try {
            s70 s70Var = new s70();
            s70Var.h(sn4.d(intent.getStringExtra("messageID")));
            s70Var.j(sn4.d(intent.getStringExtra("taskID")));
            s70Var.e(sn4.d(intent.getStringExtra("appPackage")));
            s70Var.k(sn4.d(intent.getStringExtra("title")));
            s70Var.f(sn4.d(intent.getStringExtra("content")));
            s70Var.g(sn4.d(intent.getStringExtra("description")));
            String strD = sn4.d(intent.getStringExtra("notifyID"));
            s70Var.i(TextUtils.isEmpty(strD) ? 0 : Integer.parseInt(strD));
            return s70Var;
        } catch (Exception e) {
            dy4.a("OnHandleIntent--" + e.getMessage());
            return null;
        }
    }
}
