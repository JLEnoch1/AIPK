package com.hihonor.push.sdk;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.Log;
import defpackage.ac5;
import defpackage.cj5;
import defpackage.ld5;
import defpackage.le5;
import defpackage.mb5;
import defpackage.pc5;
import defpackage.qg5;
import defpackage.vh5;
import defpackage.yd1;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class HonorMessageService extends Service {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f11961c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f11962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Messenger f11963b;

    public class a implements ac5<yd1> {
        public a() {
        }

        @Override // defpackage.ac5
        public void a(cj5 cj5Var) {
            Exception exc;
            String str;
            String str2;
            if (cj5Var.d()) {
                yd1 yd1Var = (yd1) cj5Var.c();
                if (yd1Var == null) {
                    Log.i("HonorMessageService", "parse remote data failed.");
                    return;
                }
                Log.i("HonorMessageService", "onMessageReceived. msgId is " + yd1Var.b());
                HonorMessageService.this.onMessageReceived(yd1Var);
                return;
            }
            synchronized (cj5Var.f2509a) {
                exc = cj5Var.d;
            }
            if (exc instanceof JSONException) {
                str = "HonorMessageService";
                str2 = "parse remote json data message error.";
            } else {
                str = "HonorMessageService";
                str2 = "parse remote data message error.";
            }
            Log.e(str, str2);
        }
    }

    public static class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<HonorMessageService> f11965a;

        public b(Looper looper, HonorMessageService honorMessageService) {
            super(looper);
            this.f11965a = new WeakReference<>(honorMessageService);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            HonorMessageService honorMessageService = this.f11965a.get();
            if (honorMessageService == null) {
                Log.w("HonorMessageService", "service is null for release");
                return;
            }
            Log.i("HonorMessageService", "handle message for broadcast.");
            Bundle data = message.getData();
            if (data != null) {
                Intent intent = new Intent();
                intent.putExtras(data);
                int i = HonorMessageService.f11961c;
                honorMessageService.a(intent);
            }
        }
    }

    public HonorMessageService() {
        b bVar = new b(Looper.getMainLooper(), this);
        this.f11962a = bVar;
        this.f11963b = new Messenger(bVar);
    }

    public final void a(Intent intent) {
        try {
            if (TextUtils.equals(intent.getStringExtra("event_type"), "down_msg_receive_token")) {
                String stringExtra = intent.getStringExtra("push_token");
                mb5 mb5Var = mb5.f24159b;
                if (!TextUtils.equals(stringExtra, mb5Var.c(getApplicationContext()))) {
                    mb5Var.b(getApplicationContext(), stringExtra);
                }
                Log.i("HonorMessageService", "onNewToken");
                onNewToken(stringExtra);
            } else {
                b(intent);
            }
            Log.i("HonorMessageService", "dispatch message end.");
        } catch (Exception e) {
            Log.e("HonorMessageService", "dispatch message error. " + e.getMessage());
        }
    }

    public final void b(Intent intent) {
        Log.i("HonorMessageService", "parse remote data start.");
        le5 le5Var = new le5(intent);
        ExecutorService executorService = ld5.f23889c.f23891b;
        pc5 pc5Var = new pc5();
        try {
            executorService.execute(new vh5(pc5Var, le5Var));
        } catch (Exception e) {
            pc5Var.a(e);
        }
        cj5 cj5Var = pc5Var.f25212a;
        a aVar = new a();
        cj5Var.getClass();
        cj5Var.a(new qg5(ld5.f23889c.f23890a, aVar));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f11963b.getBinder();
    }

    public void onMessageReceived(yd1 yd1Var) {
    }

    public void onNewToken(String str) {
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        Log.i("HonorMessageService", "handle message for service.");
        a(intent);
        return 2;
    }
}
