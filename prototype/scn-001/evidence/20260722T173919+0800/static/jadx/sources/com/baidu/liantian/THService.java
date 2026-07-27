package com.baidu.liantian;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.baidu.liantian.g.w;
import com.umeng.analytics.pro.bt;

/* JADX INFO: loaded from: classes.dex */
public class THService extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(final Intent intent, int i, int i2) {
        try {
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
        if (intent == null) {
            return super.onStartCommand(intent, i, i2);
        }
        w.a().a(new Runnable() { // from class: com.baidu.liantian.THService.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    intent.getAction();
                    b.a();
                    if ("s".equals(intent.getStringExtra("t"))) {
                        String stringExtra = intent.getStringExtra(bt.aD);
                        Intent intent2 = new Intent();
                        intent2.putExtra("t", "s");
                        intent2.putExtra(bt.aD, stringExtra);
                        a.a(THService.this.getApplicationContext(), intent2);
                    }
                } catch (Throwable unused2) {
                    com.baidu.liantian.g.e.a();
                }
            }
        });
        return super.onStartCommand(intent, i, i2);
    }
}
