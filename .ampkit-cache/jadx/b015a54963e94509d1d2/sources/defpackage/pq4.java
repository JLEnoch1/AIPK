package defpackage;

import android.content.Context;
import android.content.Intent;
import com.taobao.accs.common.Constants;

/* JADX INFO: loaded from: classes4.dex */
public class pq4 extends by4 {
    @Override // defpackage.t25
    public zk a(Context context, int i, Intent intent) {
        if (4105 == i) {
            return c(intent);
        }
        return null;
    }

    protected zk c(Intent intent) {
        try {
            oq4 oq4Var = new oq4();
            oq4Var.a(Integer.parseInt(sn4.d(intent.getStringExtra("command"))));
            oq4Var.c(Integer.parseInt(sn4.d(intent.getStringExtra("code"))));
            oq4Var.f(sn4.d(intent.getStringExtra("content")));
            oq4Var.b(sn4.d(intent.getStringExtra(Constants.KEY_APP_KEY)));
            oq4Var.d(sn4.d(intent.getStringExtra("appSecret")));
            oq4Var.h(sn4.d(intent.getStringExtra("appPackage")));
            dy4.a("OnHandleIntent-message:" + oq4Var.toString());
            return oq4Var;
        } catch (Exception e) {
            dy4.a("OnHandleIntent--" + e.getMessage());
            return null;
        }
    }
}
