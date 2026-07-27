package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class sp4 extends BroadcastReceiver {
    sp4() {
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        boolean zContains = false;
        int intExtra = intent.getIntExtra("openIdNotifyFlag", 0);
        bu4.e("shouldUpdateId, notifyFlag : ".concat(String.valueOf(intExtra)));
        if (intExtra == 1) {
            if (TextUtils.equals(intent.getStringExtra("openIdPackage"), context.getPackageName())) {
                zContains = true;
            }
        } else if (intExtra == 2) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("openIdPackageList");
            if (stringArrayListExtra != null) {
                zContains = stringArrayListExtra.contains(context.getPackageName());
            }
        } else if (intExtra == 0) {
        }
        if (zContains) {
            String stringExtra = intent.getStringExtra("openIdType");
            bu4 bu4VarB = bu4.b();
            jn2 jn2Var = "oaid".equals(stringExtra) ? bu4VarB.f2268b : "vaid".equals(stringExtra) ? bu4VarB.d : "aaid".equals(stringExtra) ? bu4VarB.f2269c : "udid".equals(stringExtra) ? bu4VarB.f2267a : null;
            if (jn2Var == null) {
                return;
            }
            jn2Var.e();
        }
    }
}
