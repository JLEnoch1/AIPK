package com.baidu.liantian;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.baidu.liantian.ac.Callback;
import com.baidu.liantian.ac.U;
import com.baidu.liantian.core.ApkInfo;
import com.baidu.liantian.g.w;
import com.umeng.analytics.pro.bt;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LiantianReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Callback f3852a = new Callback() { // from class: com.baidu.liantian.LiantianReceiver.1
        @Override // com.baidu.liantian.ac.Callback
        public final Object onEnd(Object... objArr) {
            return super.onEnd(objArr);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3853b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f3854c = 0;
    private long d = 0;

    public final LiantianReceiver a() {
        try {
            this.f3854c = System.currentTimeMillis();
            this.f3853b = true;
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
        return this;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            intent.toString();
            toString();
            b.a();
            if (!this.f3853b || System.currentTimeMillis() - this.f3854c >= 2000) {
                if (ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION.equals(intent.getAction())) {
                    if (System.currentTimeMillis() - this.d < 100 || !com.baidu.liantian.g.e.f(context)) {
                        return;
                    } else {
                        this.d = System.currentTimeMillis();
                    }
                }
                intent.toString();
                b.a();
                final Context applicationContext = context.getApplicationContext();
                final boolean z = this.f3853b;
                w.a().a(new Runnable() { // from class: com.baidu.liantian.LiantianReceiver.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z2;
                        ApkInfo apkInfoD;
                        List<ApkInfo> listB;
                        try {
                            intent.toString();
                            b.a();
                            if ("r".equals(intent.getStringExtra("t"))) {
                                String stringExtra = intent.getStringExtra(bt.aD);
                                Intent intent2 = new Intent();
                                intent2.putExtra("t", "r");
                                intent2.putExtra(bt.aD, stringExtra);
                                a.a(applicationContext, intent2);
                            }
                            String action = intent.getAction();
                            if (z && ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION.equals(action) && com.baidu.liantian.g.e.f(applicationContext) && U.sMonitorNetworkWhenUpgradeNoNet) {
                                new U(applicationContext.getApplicationContext(), 3, false).start();
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z && ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION.equals(action) && com.baidu.liantian.g.e.f3946a && !z2 && com.baidu.liantian.g.e.e(applicationContext)) {
                                new U(applicationContext.getApplicationContext(), 3, false).start();
                            }
                            if (z) {
                                return;
                            }
                            String stringExtra2 = intent.getStringExtra("from_plugin_package");
                            if (!TextUtils.isEmpty(stringExtra2)) {
                                if (applicationContext.getPackageName().equals(stringExtra2)) {
                                    LiantianReceiver.a(applicationContext.getClassLoader(), intent, applicationContext);
                                    return;
                                }
                                com.baidu.liantian.core.f fVarA = com.baidu.liantian.core.f.a();
                                if (fVarA == null || (apkInfoD = fVarA.d(stringExtra2)) == null) {
                                    return;
                                }
                                LiantianReceiver.a(apkInfoD.classLoader, intent, applicationContext);
                                return;
                            }
                            com.baidu.liantian.core.f fVarA2 = com.baidu.liantian.core.f.a();
                            if (fVarA2 == null || (listB = fVarA2.b()) == null) {
                                return;
                            }
                            for (int i = 0; i < listB.size(); i++) {
                                ApkInfo apkInfo = listB.get(i);
                                if (apkInfo.intentFilters != null) {
                                    for (int i2 = 0; i2 < apkInfo.intentFilters.size(); i2++) {
                                        try {
                                            com.baidu.liantian.core.g gVar = apkInfo.intentFilters.get(i2);
                                            if (gVar.d.match(intent.getAction(), intent.getType(), intent.getScheme(), intent.getData(), intent.getCategories(), "PIF") >= 0) {
                                                apkInfo.toString();
                                                b.a();
                                                Class<?> clsLoadClass = apkInfo.classLoader.loadClass(gVar.f3921b);
                                                clsLoadClass.getDeclaredMethod(gVar.f3922c, Context.class, Intent.class).invoke(clsLoadClass.newInstance(), applicationContext.getApplicationContext(), intent);
                                            }
                                        } catch (Throwable unused) {
                                            com.baidu.liantian.g.e.a();
                                        }
                                    }
                                }
                            }
                        } catch (Throwable unused2) {
                            com.baidu.liantian.g.e.a();
                        }
                    }
                });
            }
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
    }

    static /* synthetic */ void a(ClassLoader classLoader, Intent intent, Context context) {
        try {
            Class<?> clsLoadClass = classLoader.loadClass(intent.getStringExtra("target_class"));
            clsLoadClass.getDeclaredMethod(intent.getStringExtra("target_method"), Context.class, Intent.class).invoke(clsLoadClass.newInstance(), context.getApplicationContext(), intent);
        } catch (Throwable th) {
            th.getMessage();
            b.c();
        }
    }
}
