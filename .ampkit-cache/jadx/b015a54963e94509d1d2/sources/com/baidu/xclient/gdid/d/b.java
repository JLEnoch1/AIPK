package com.baidu.xclient.gdid.d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.xclient.gdid.d;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;

/* JADX INFO: loaded from: classes2.dex */
public class b extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f6183a = "action_tir_mshield";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6184b = true;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Intent f6185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f6186b;

        public a(Intent intent, Context context) {
            this.f6185a = intent;
            this.f6186b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Intent intent = this.f6185a;
                if (intent == null) {
                    return;
                }
                String action = intent.getAction();
                if (b.f6183a.equals(action)) {
                    d.a().a(false, true);
                    return;
                }
                if (ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION.equals(action)) {
                    if (b.this.f6184b) {
                        b.this.f6184b = false;
                    } else if (com.baidu.xclient.gdid.j.d.a(this.f6186b)) {
                        d.a().a(false, false);
                    }
                }
            } catch (Throwable th) {
                com.baidu.xclient.gdid.j.d.a(th);
            }
        }
    }

    public final void a(Context context, Intent intent) {
        com.baidu.xclient.gdid.j.b.a().a(new a(intent, context));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            a(context, intent);
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
        }
    }
}
