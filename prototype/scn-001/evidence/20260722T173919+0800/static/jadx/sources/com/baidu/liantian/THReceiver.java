package com.baidu.liantian;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.liantian.g.w;
import com.umeng.analytics.pro.bt;

/* JADX INFO: loaded from: classes.dex */
public class THReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, final Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            intent.toString();
            b.a();
            w.a().a(new Runnable() { // from class: com.baidu.liantian.THReceiver.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        intent.toString();
                        b.a();
                        System.currentTimeMillis();
                        if ("r".equals(intent.getStringExtra("t"))) {
                            String stringExtra = intent.getStringExtra(bt.aD);
                            Intent intent2 = new Intent();
                            intent2.putExtra("t", "r");
                            intent2.putExtra(bt.aD, stringExtra);
                            a.a(context, intent2);
                        }
                    } catch (Throwable unused) {
                        com.baidu.liantian.g.e.a();
                    }
                }
            });
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
    }
}
