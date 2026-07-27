package com.baidu.location.f;

import android.location.Location;
import android.os.Build;
import com.baidu.location.b.p;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f4294a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Location f4295b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Location f4296c = null;
    public long d = 0;
    public long e = 0;
    private Timer f = null;
    private TimerTask g = null;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static c f4298a = new c();
    }

    private class b implements p.c {
        private b() {
        }

        @Override // com.baidu.location.b.p.c
        public void a(Location location) {
            if (location == null) {
                return;
            }
            c cVar = c.this;
            cVar.f4295b = location;
            cVar.e = System.currentTimeMillis();
        }
    }

    public static c a() {
        return a.f4298a;
    }

    private synchronized void e() {
        TimerTask timerTask = this.g;
        if (timerTask != null) {
            timerTask.cancel();
            this.g = null;
        }
        Timer timer = this.f;
        if (timer != null) {
            timer.cancel();
            this.f.purge();
            this.f = null;
        }
    }

    public void a(Location location) {
        this.f4296c = location;
        this.d = System.currentTimeMillis();
    }

    public boolean a(Location location, Location location2) {
        float[] fArr;
        if (location2 == null) {
            return false;
        }
        if (location == null) {
            return true;
        }
        try {
            fArr = new float[2];
            Location.distanceBetween(location.getLatitude(), location.getLongitude(), location2.getLatitude(), location2.getLongitude(), fArr);
        } catch (Exception unused) {
        }
        return fArr[0] >= 100.0f;
    }

    public String b(Location location) {
        if (location != null) {
            return String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_n=%d&ll_t=%d&ll_r=%d", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf((float) (((double) location.getSpeed()) * 3.6d)), Float.valueOf(location.getBearing()), 0, Long.valueOf(location.getTime() / 1000), Integer.valueOf((int) (location.hasAccuracy() ? location.getAccuracy() : -1.0f)));
        }
        return null;
    }

    public void b() {
        if (Build.VERSION.SDK_INT >= 31 && com.baidu.location.h.i.aF != 0) {
            if (!com.baidu.location.h.i.l()) {
                c();
                return;
            }
            e();
            if (this.f == null && this.g == null) {
                this.f = new Timer();
                TimerTask timerTask = new TimerTask() { // from class: com.baidu.location.f.c.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        c.this.c();
                    }
                };
                this.g = timerTask;
                this.f.schedule(timerTask, 60000L);
            }
            if (this.f4294a == null) {
                this.f4294a = new b();
                p.a().a(this.f4294a);
            }
        }
    }

    public synchronized void c() {
        if (this.f4294a != null) {
            p.a().b(this.f4294a);
            this.f4294a = null;
        }
        e();
    }

    public Location d() {
        return System.currentTimeMillis() - this.d < 30000 ? this.f4296c : System.currentTimeMillis() - this.e < 30000 ? this.f4295b : null;
    }
}
