package com.baidu.liantian;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.baidu.liantian.g.w;
import com.umeng.analytics.pro.bt;

/* JADX INFO: loaded from: classes.dex */
public class LiantianActivity extends Activity {
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        try {
            final Intent intent = getIntent();
            if ("teac".equals(intent.getAction())) {
                b.a();
                Intent intent2 = new Intent(intent);
                intent2.setAction("teac");
                intent2.setComponent(new ComponentName(getApplicationContext().getPackageName(), LiantianService.class.getCanonicalName()));
                startService(intent2);
            }
            if (bt.at.equals(intent.getStringExtra("t"))) {
                final Context applicationContext = getApplicationContext();
                w.a().a(new Runnable() { // from class: com.baidu.liantian.LiantianActivity.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            intent.toString();
                            b.a();
                            String stringExtra = intent.getStringExtra(bt.aD);
                            Intent intent3 = new Intent();
                            intent3.putExtra("t", bt.at);
                            intent3.putExtra(bt.aD, stringExtra);
                            a.a(applicationContext.getApplicationContext(), intent3);
                        } catch (Throwable unused) {
                            com.baidu.liantian.g.e.a();
                        }
                    }
                });
            }
            super.onCreate(bundle);
            b.a();
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
        finish();
    }
}
