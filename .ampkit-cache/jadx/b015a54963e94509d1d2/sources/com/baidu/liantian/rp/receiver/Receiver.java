package com.baidu.liantian.rp.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.baidu.liantian.b;
import com.baidu.liantian.e;
import com.baidu.liantian.g.g;

/* JADX INFO: loaded from: classes.dex */
public class Receiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action) && action.equals("com.b.r.p")) {
                e eVar = new e(context);
                int iY = eVar.y();
                b.a();
                com.baidu.liantian.g.e.a(context, iY * 3600000);
                g.a(context).c();
                eVar.b(System.currentTimeMillis());
            }
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
    }
}
