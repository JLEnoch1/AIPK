package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes4.dex */
public final class ok1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24858a;
    private Runnable e;
    private boolean f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24860c = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f24859b = new b();
    private Handler d = new Handler();

    /* JADX INFO: Access modifiers changed from: private */
    final class b extends BroadcastReceiver {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(boolean z) {
            ok1.this.f(z);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                final boolean z = intent.getIntExtra("plugged", -1) <= 0;
                ok1.this.d.post(new Runnable() { // from class: pk1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f25263a.b(z);
                    }
                });
            }
        }
    }

    public ok1(Context context, Runnable runnable) {
        this.f24858a = context;
        this.e = runnable;
    }

    private void e() {
        this.d.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(boolean z) {
        this.f = z;
        if (this.f24860c) {
            c();
        }
    }

    private void registerReceiver() {
        if (this.f24860c) {
            return;
        }
        this.f24858a.registerReceiver(this.f24859b, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        this.f24860c = true;
    }

    private void unregisterReceiver() {
        if (this.f24860c) {
            this.f24858a.unregisterReceiver(this.f24859b);
            this.f24860c = false;
        }
    }

    public void c() {
        e();
        if (this.f) {
            this.d.postDelayed(this.e, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }
    }

    public void d() {
        e();
        unregisterReceiver();
    }

    public void g() {
        registerReceiver();
        c();
    }
}
