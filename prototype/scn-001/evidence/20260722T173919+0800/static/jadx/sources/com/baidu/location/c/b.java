package com.baidu.location.c;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.baidu.location.b.o;
import com.baidu.location.h.i;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f4181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4182b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f4183c = null;
    private AlarmManager d = null;
    private a e = null;
    private PendingIntent f = null;
    private long g = 0;

    private class a extends BroadcastReceiver {
        private a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (b.this.f4182b && intent.getAction().equals("com.baidu.location.autonotifyloc_9.5.2.1") && b.this.f4183c != null) {
                b.this.f = null;
                b.this.f4183c.sendEmptyMessage(1);
            }
        }
    }

    private b() {
    }

    public static synchronized b a() {
        if (f4181a == null) {
            f4181a = new b();
        }
        return f4181a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (System.currentTimeMillis() - this.g < 1000) {
            return;
        }
        PendingIntent pendingIntent = this.f;
        if (pendingIntent != null) {
            this.d.cancel(pendingIntent);
            this.f = null;
        }
        if (this.f == null) {
            this.f = PendingIntent.getBroadcast(com.baidu.location.f.getServiceContext(), 0, new Intent("com.baidu.location.autonotifyloc_9.5.2.1"), 201326592);
            this.d.set(0, System.currentTimeMillis() + ((long) i.W), this.f);
        }
        Message message = new Message();
        message.what = 22;
        if (System.currentTimeMillis() - this.g < i.X) {
            return;
        }
        this.g = System.currentTimeMillis();
        if (com.baidu.location.f.d.a().k()) {
            return;
        }
        o.c().b(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f4182b) {
            try {
                PendingIntent pendingIntent = this.f;
                if (pendingIntent != null) {
                    this.d.cancel(pendingIntent);
                    this.f = null;
                }
                com.baidu.location.f.getServiceContext().unregisterReceiver(this.e);
            } catch (Exception unused) {
            }
            this.d = null;
            this.e = null;
            this.f4183c = null;
            this.f4182b = false;
        }
    }

    public void b() {
        if (!this.f4182b && i.W >= 10000) {
            if (this.f4183c == null) {
                this.f4183c = new Handler() { // from class: com.baidu.location.c.b.1
                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        int i = message.what;
                        try {
                            if (i == 1) {
                                b.this.f();
                            } else if (i != 2) {
                            } else {
                                b.this.g();
                            }
                        } catch (Exception unused) {
                        }
                    }
                };
            }
            this.d = (AlarmManager) com.baidu.location.f.getServiceContext().getSystemService(NotificationCompat.CATEGORY_ALARM);
            this.e = new a();
            com.baidu.location.f.getServiceContext().registerReceiver(this.e, new IntentFilter("com.baidu.location.autonotifyloc_9.5.2.1"), "android.permission.ACCESS_FINE_LOCATION", null);
            this.f = PendingIntent.getBroadcast(com.baidu.location.f.getServiceContext(), 0, new Intent("com.baidu.location.autonotifyloc_9.5.2.1"), 201326592);
            this.d.set(0, System.currentTimeMillis() + ((long) i.W), this.f);
            this.f4182b = true;
            this.g = System.currentTimeMillis();
        }
    }

    public void c() {
        Handler handler;
        if (this.f4182b && (handler = this.f4183c) != null) {
            handler.sendEmptyMessage(2);
        }
    }

    public void d() {
        Handler handler;
        if (this.f4182b && (handler = this.f4183c) != null) {
            handler.sendEmptyMessage(1);
        }
    }

    public void e() {
        Handler handler;
        if (this.f4182b && (handler = this.f4183c) != null) {
            handler.sendEmptyMessage(1);
        }
    }
}
