package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import androidx.core.location.LocationRequestCompat;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19271a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f255a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f256a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile b f257a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f19272b;

    private class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final LinkedBlockingQueue<b> f259a;

        public a() {
            super("PackageProcessor");
            this.f259a = new LinkedBlockingQueue<>();
        }

        private void a(int i, b bVar) {
            try {
                al.this.f255a.sendMessage(al.this.f255a.obtainMessage(i, bVar));
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }

        public void a(b bVar) {
            try {
                this.f259a.add(bVar);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long j = al.this.f19271a > 0 ? al.this.f19271a : LocationRequestCompat.PASSIVE_INTERVAL;
            while (!al.this.f258a) {
                try {
                    b bVarPoll = this.f259a.poll(j, TimeUnit.SECONDS);
                    al.this.f257a = bVarPoll;
                    if (bVarPoll != null) {
                        a(0, bVarPoll);
                        bVarPoll.b();
                        a(1, bVarPoll);
                    } else if (al.this.f19271a > 0) {
                        al.this.a();
                    }
                } catch (InterruptedException e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                }
            }
        }
    }

    public static abstract class b {
        public void a() {
        }

        public abstract void b();

        /* JADX INFO: renamed from: c */
        public void mo322c() {
        }
    }

    public al() {
        this(false);
    }

    public al(boolean z) {
        this(z, 0);
    }

    public al(boolean z, int i) {
        this.f255a = null;
        this.f258a = false;
        this.f19271a = 0;
        this.f255a = new am(this, Looper.getMainLooper());
        this.f19272b = z;
        this.f19271a = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a() {
        this.f256a = null;
        this.f258a = true;
    }

    public synchronized void a(b bVar) {
        if (this.f256a == null) {
            a aVar = new a();
            this.f256a = aVar;
            aVar.setDaemon(this.f19272b);
            this.f258a = false;
            this.f256a.start();
        }
        this.f256a.a(bVar);
    }

    public void a(b bVar, long j) {
        this.f255a.postDelayed(new an(this, bVar), j);
    }
}
