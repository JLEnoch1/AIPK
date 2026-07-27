package com.vivo.push.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import com.vivo.push.PushClient;
import com.vivo.push.cache.ClientConfigManagerImpl;
import com.vivo.push.e;
import com.vivo.push.util.ContextDelegate;
import com.vivo.push.util.VivoPushException;
import com.vivo.push.util.p;
import com.vivo.push.util.r;
import com.xiaomi.mipush.sdk.Constants;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;

/* JADX INFO: loaded from: classes5.dex */
public class PushServiceReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HandlerThread f19124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Handler f19125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f19126c = new a();

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f19127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f19128b;

        a() {
        }

        static /* synthetic */ void a(a aVar, Context context, String str) {
            aVar.f19127a = ContextDelegate.getContext(context);
            aVar.f19128b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NetworkInfo networkInfoA = r.a(this.f19127a);
            if (!(networkInfoA != null ? networkInfoA.isConnectedOrConnecting() : false)) {
                p.d("PushServiceReceiver", this.f19127a.getPackageName() + ": 无网络  by " + this.f19128b);
                p.a(this.f19127a, "触发静态广播:无网络(" + this.f19128b + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f19127a.getPackageName() + ")");
                return;
            }
            p.d("PushServiceReceiver", this.f19127a.getPackageName() + ": 执行开始出发动作: " + this.f19128b);
            p.a(this.f19127a, "触发静态广播(" + this.f19128b + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f19127a.getPackageName() + ")");
            e.a().a(this.f19127a);
            if (ClientConfigManagerImpl.getInstance(this.f19127a).isCancleBroadcastReceiver()) {
                return;
            }
            try {
                PushClient.getInstance(this.f19127a).initialize();
            } catch (VivoPushException e) {
                e.printStackTrace();
                p.a(this.f19127a, " 初始化异常 error= " + e.getMessage());
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Context context2 = ContextDelegate.getContext(context);
        String action = intent.getAction();
        if (ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION.equals(action) || "android.intent.action.ACTION_POWER_CONNECTED".equals(action) || "android.intent.action.ACTION_POWER_DISCONNECTED".equals(action)) {
            if (f19124a == null) {
                HandlerThread handlerThread = new HandlerThread("PushServiceReceiver");
                f19124a = handlerThread;
                handlerThread.start();
                f19125b = new Handler(f19124a.getLooper());
            }
            p.d("PushServiceReceiver", context2.getPackageName() + ": start PushSerevice for by " + action + "  ; handler : " + f19125b);
            a.a(f19126c, context2, action);
            f19125b.removeCallbacks(f19126c);
            f19125b.postDelayed(f19126c, 2000L);
        }
    }
}
