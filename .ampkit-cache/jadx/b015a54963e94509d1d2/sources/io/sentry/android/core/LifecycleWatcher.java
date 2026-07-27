package io.sentry.android.core;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.location.LocationConst;
import defpackage.af1;
import defpackage.lf0;
import defpackage.lf1;
import defpackage.n60;
import defpackage.xc3;
import io.sentry.SentryLevel;
import io.sentry.Session;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
final class LifecycleWatcher implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicLong f22404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f22405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimerTask f22406c;
    private final Timer d;
    private final Object e;
    private final lf1 f;
    private final boolean g;
    private final boolean h;
    private final af1 i;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (LifecycleWatcher.this.g) {
                LifecycleWatcher.this.f.s();
            }
            LifecycleWatcher.this.f.getOptions().getReplayController().stop();
        }
    }

    LifecycleWatcher(lf1 lf1Var, long j, boolean z, boolean z2) {
        this(lf1Var, j, z, z2, n60.b());
    }

    private void d(String str) {
        if (this.h) {
            io.sentry.c cVar = new io.sentry.c();
            cVar.q(NotificationCompat.CATEGORY_NAVIGATION);
            cVar.n(LocationConst.HDYawConst.KEY_HD_YAW_STATE, str);
            cVar.m("app.lifecycle");
            cVar.o(SentryLevel.INFO);
            this.f.r(cVar);
        }
    }

    private void e() {
        synchronized (this.e) {
            TimerTask timerTask = this.f22406c;
            if (timerTask != null) {
                timerTask.cancel();
                this.f22406c = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(io.sentry.o oVar) {
        Session sessionY;
        if (this.f22404a.get() != 0 || (sessionY = oVar.y()) == null || sessionY.k() == null) {
            return;
        }
        this.f22404a.set(sessionY.k().getTime());
    }

    private void g() {
        synchronized (this.e) {
            e();
            if (this.d != null) {
                a aVar = new a();
                this.f22406c = aVar;
                this.d.schedule(aVar, this.f22405b);
            }
        }
    }

    private void h() {
        e();
        long jA = this.i.a();
        this.f.x(new xc3() { // from class: io.sentry.android.core.y
            @Override // defpackage.xc3
            public final void a(io.sentry.o oVar) {
                this.f22526a.f(oVar);
            }
        });
        long j = this.f22404a.get();
        if (j == 0 || j + this.f22405b <= jA) {
            if (this.g) {
                this.f.v();
            }
            this.f.getOptions().getReplayController().start();
        }
        this.f.getOptions().getReplayController().resume();
        this.f22404a.set(jA);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        lf0.a(this, lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        lf0.b(this, lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        lf0.c(this, lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        lf0.d(this, lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        h();
        d("foreground");
        o.a().c(false);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        this.f22404a.set(this.i.a());
        this.f.getOptions().getReplayController().pause();
        g();
        o.a().c(true);
        d("background");
    }

    LifecycleWatcher(lf1 lf1Var, long j, boolean z, boolean z2, af1 af1Var) {
        this.f22404a = new AtomicLong(0L);
        this.d = new Timer(true);
        this.e = new Object();
        this.f22405b = j;
        this.g = z;
        this.h = z2;
        this.f = lf1Var;
        this.i = af1Var;
    }
}
