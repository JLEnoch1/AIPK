package com.ss.android.socialbase.appdownloader;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.ss.android.socialbase.appdownloader.view.JumpUnknownSourceActivity;
import com.ss.android.socialbase.downloader.downloader.cw;
import com.ss.android.socialbase.downloader.j.j;
import defpackage.uk5;
import defpackage.wy4;
import java.lang.ref.SoftReference;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<Integer> f17812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f17814c;
    private long d;
    private SoftReference<JumpUnknownSourceActivity> e;
    private Handler f;
    private Runnable g;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.b();
        }
    }

    /* JADX INFO: renamed from: com.ss.android.socialbase.appdownloader.b$b, reason: collision with other inner class name */
    class C0606b implements j.InterfaceC0618j {
        C0606b() {
        }

        @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
        public void cw() {
        }

        @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
        public void xt() {
            if (b.this.f17812a.isEmpty()) {
                return;
            }
            long j = com.ss.android.socialbase.downloader.jy.j.cw().j("install_on_resume_install_interval", 120000L);
            long jCurrentTimeMillis = System.currentTimeMillis() - b.this.d;
            if (jCurrentTimeMillis < j) {
                if (b.this.f.hasCallbacks(b.this.g)) {
                    return;
                }
                b.this.f.postDelayed(b.this.g, j - jCurrentTimeMillis);
            } else {
                b.this.d = System.currentTimeMillis();
                b.this.b();
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f17817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f17818b;

        c(Context context, Integer num) {
            this.f17817a = context;
            this.f17818b = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.m(this.f17817a, this.f17818b.intValue(), false);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f17820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f17821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f17822c;

        d(Context context, int i, boolean z) {
            this.f17820a = context;
            this.f17821b = i;
            this.f17822c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.c(this.f17820a, this.f17821b, this.f17822c);
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f17823a = new b(null);
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        Integer numPoll;
        if (Build.VERSION.SDK_INT < 29 || j.j().xt()) {
            synchronized (this.f17812a) {
                numPoll = this.f17812a.poll();
            }
            this.f.removeCallbacks(this.g);
            if (numPoll == null) {
                this.f17813b = false;
                return;
            }
            Context contextNd = cw.nd();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                this.f.post(new c(contextNd, numPoll));
            } else {
                m(contextNd, numPoll.intValue(), false);
            }
            this.f.postDelayed(this.g, 20000L);
        }
    }

    public static b f() {
        return e.f17823a;
    }

    private boolean k() {
        return System.currentTimeMillis() - this.f17814c < 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int m(Context context, int i, boolean z) {
        int iJ = wy4.J(context, i, z);
        if (iJ == 1) {
            this.f17813b = true;
        }
        this.f17814c = System.currentTimeMillis();
        return iJ;
    }

    public int c(Context context, int i, boolean z) {
        if (z) {
            return m(context, i, z);
        }
        if (k()) {
            this.f.postDelayed(new d(context, i, z), 1000L);
            return 1;
        }
        if (j.j().xt()) {
            com.ss.android.socialbase.downloader.m.j.cw("leaves", "on Foreground");
            return m(context, i, z);
        }
        if (uk5.m()) {
            return 1;
        }
        boolean z2 = Build.VERSION.SDK_INT < 29;
        if (this.f17812a.isEmpty() && !this.f17813b && z2) {
            return m(context, i, z);
        }
        int iJ = com.ss.android.socialbase.downloader.jy.j.cw().j("install_queue_size", 3);
        synchronized (this.f17812a) {
            while (this.f17812a.size() > iJ) {
                this.f17812a.poll();
            }
        }
        if (z2) {
            this.f.removeCallbacks(this.g);
            this.f.postDelayed(this.g, com.ss.android.socialbase.downloader.jy.j.j(i).j("install_queue_timeout", 20000L));
        }
        synchronized (this.f17812a) {
            if (!this.f17812a.contains(Integer.valueOf(i))) {
                this.f17812a.offer(Integer.valueOf(i));
            }
        }
        return 1;
    }

    public void h(JumpUnknownSourceActivity jumpUnknownSourceActivity) {
        this.e = new SoftReference<>(jumpUnknownSourceActivity);
    }

    void i(com.ss.android.socialbase.downloader.ae.cw cwVar, String str) {
        if (cwVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        b();
    }

    public JumpUnknownSourceActivity n() {
        SoftReference<JumpUnknownSourceActivity> softReference = this.e;
        JumpUnknownSourceActivity jumpUnknownSourceActivity = softReference == null ? null : softReference.get();
        this.e = null;
        return jumpUnknownSourceActivity;
    }

    private b() {
        this.f17812a = new ArrayDeque();
        this.f17813b = false;
        this.f = new Handler(Looper.getMainLooper());
        this.g = new a();
        j.j().j(new C0606b());
    }
}
