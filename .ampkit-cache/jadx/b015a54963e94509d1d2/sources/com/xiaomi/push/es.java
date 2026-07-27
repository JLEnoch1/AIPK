package com.xiaomi.push;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.xiaomi.push.er;

/* JADX INFO: loaded from: classes5.dex */
class es implements er.a {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Context f479a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private PendingIntent f478a = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile long f19448a = 0;

    public es(Context context) {
        this.f479a = null;
        this.f479a = context;
    }

    private void a(AlarmManager alarmManager, long j, PendingIntent pendingIntent) {
        try {
            AlarmManager.class.getMethod("setExact", Integer.TYPE, Long.TYPE, PendingIntent.class).invoke(alarmManager, 0, Long.valueOf(j), pendingIntent);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    long a() {
        return fr.b();
    }

    @Override // com.xiaomi.push.er.a
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo430a() {
        if (this.f478a != null) {
            try {
                ((AlarmManager) this.f479a.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(this.f478a);
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f478a = null;
                com.xiaomi.channel.commonutils.logger.b.c("unregister timer");
                this.f19448a = 0L;
                throw th;
            }
            this.f478a = null;
            com.xiaomi.channel.commonutils.logger.b.c("unregister timer");
            this.f19448a = 0L;
        }
        this.f19448a = 0L;
    }

    public void a(Intent intent, long j) {
        AlarmManager alarmManager = (AlarmManager) this.f479a.getSystemService(NotificationCompat.CATEGORY_ALARM);
        PendingIntent broadcast = PendingIntent.getBroadcast(this.f479a, 0, intent, 0);
        this.f478a = broadcast;
        if (Build.VERSION.SDK_INT >= 23) {
            bh.a((Object) alarmManager, "setExactAndAllowWhileIdle", 0, Long.valueOf(j), this.f478a);
        } else {
            a(alarmManager, j, broadcast);
        }
        com.xiaomi.channel.commonutils.logger.b.c("register timer " + j);
    }

    @Override // com.xiaomi.push.er.a
    public void a(boolean z) {
        long jA = a();
        if (z || this.f19448a != 0) {
            if (z) {
                mo430a();
            }
            if (!z && this.f19448a != 0) {
                this.f19448a += jA;
                if (this.f19448a < System.currentTimeMillis()) {
                }
                Intent intent = new Intent(com.xiaomi.push.service.az.o);
                intent.setPackage(this.f479a.getPackageName());
                a(intent, this.f19448a);
            }
            jA -= SystemClock.elapsedRealtime() % jA;
            this.f19448a = System.currentTimeMillis() + jA;
            Intent intent2 = new Intent(com.xiaomi.push.service.az.o);
            intent2.setPackage(this.f479a.getPackageName());
            a(intent2, this.f19448a);
        }
    }

    @Override // com.xiaomi.push.er.a
    /* JADX INFO: renamed from: a */
    public boolean mo429a() {
        return this.f19448a != 0;
    }
}
