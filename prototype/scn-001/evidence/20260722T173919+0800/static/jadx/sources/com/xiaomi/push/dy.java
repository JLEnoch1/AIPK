package com.xiaomi.push;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.view.PointerIconCompat;

/* JADX INFO: loaded from: classes5.dex */
class dy implements ed {
    dy() {
    }

    private void a(Activity activity, Intent intent) {
        String stringExtra = intent.getStringExtra("awake_info");
        if (!TextUtils.isEmpty(stringExtra)) {
            String strB = dv.b(stringExtra);
            if (!TextUtils.isEmpty(strB)) {
                dw.a(activity.getApplicationContext(), strB, 1007, "play with activity successfully");
                return;
            }
        }
        dw.a(activity.getApplicationContext(), "activity", PointerIconCompat.TYPE_TEXT, "B get incorrect message");
    }

    private void b(Context context, dz dzVar) {
        String strM408a = dzVar.m408a();
        String strB = dzVar.b();
        String strD = dzVar.d();
        int iA = dzVar.a();
        if (context == null || TextUtils.isEmpty(strM408a) || TextUtils.isEmpty(strB) || TextUtils.isEmpty(strD)) {
            if (TextUtils.isEmpty(strD)) {
                dw.a(context, "activity", PointerIconCompat.TYPE_TEXT, "argument error");
                return;
            } else {
                dw.a(context, strD, PointerIconCompat.TYPE_TEXT, "argument error");
                return;
            }
        }
        if (!com.xiaomi.push.service.g.b(context, strM408a, strB)) {
            dw.a(context, strD, 1003, "B is not ready");
            return;
        }
        dw.a(context, strD, 1002, "B is ready");
        dw.a(context, strD, 1004, "A is ready");
        Intent intent = new Intent(strB);
        intent.setPackage(strM408a);
        intent.putExtra("awake_info", dv.a(strD));
        intent.addFlags(276824064);
        intent.setAction(strB);
        if (iA == 1) {
            try {
                if (!ea.m411a(context)) {
                    dw.a(context, strD, PointerIconCompat.TYPE_TEXT, "A not in foreground");
                    return;
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                dw.a(context, strD, PointerIconCompat.TYPE_TEXT, "A meet a exception when help B's activity");
                return;
            }
        }
        context.startActivity(intent);
        dw.a(context, strD, 1005, "A is successful");
        dw.a(context, strD, 1006, "The job is finished");
    }

    @Override // com.xiaomi.push.ed
    public void a(Context context, Intent intent, String str) {
        if (context == null || !(context instanceof Activity) || intent == null) {
            dw.a(context, "activity", PointerIconCompat.TYPE_TEXT, "B receive incorrect message");
        } else {
            a((Activity) context, intent);
        }
    }

    @Override // com.xiaomi.push.ed
    public void a(Context context, dz dzVar) {
        if (dzVar != null) {
            b(context, dzVar);
        } else {
            dw.a(context, "activity", PointerIconCompat.TYPE_TEXT, "A receive incorrect message");
        }
    }
}
