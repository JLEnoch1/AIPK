package com.mob.commons;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.tools.MobHandlerThread;
import com.mob.tools.MobLog;
import com.mob.tools.utils.ActivityTracker;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static l f13465a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Handler f13467c;
    private volatile long f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet<k> f13466b = new HashSet<>();
    private String d = null;
    private volatile long e = -1;

    private l() {
        String str = null;
        this.f = 0L;
        this.f = SystemClock.elapsedRealtime();
        if (!TextUtils.isEmpty("M-")) {
            str = z.f13533a + a("004+iehljmjh");
        }
        this.f13467c = MobHandlerThread.newHandler(str, new Handler.Callback() { // from class: com.mob.commons.l.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    l.this.e = SystemClock.elapsedRealtime();
                    l.this.a(false);
                    l.this.d();
                } else if (i == 1) {
                    l.this.a(true);
                } else if (i == 2) {
                    l.this.a(((Long) message.obj).longValue(), true);
                } else if (i == 3) {
                    try {
                        k kVar = (k) message.obj;
                        if (kVar != null) {
                            l.this.f13466b.add(kVar);
                            kVar.a(l.this.e > 0, true, 0L);
                        }
                    } catch (Throwable th) {
                        MobLog.getInstance().d(th);
                    }
                }
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        ActivityTracker.getInstance(MobSDK.getContext()).addTracker(new ActivityTracker.Tracker() { // from class: com.mob.commons.FBManager$2
            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onCreated(Activity activity, Bundle bundle) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onDestroyed(Activity activity) {
                if (this.f13230a.e > 0) {
                    onStopped(activity);
                }
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onPaused(Activity activity) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onResumed(Activity activity) {
                try {
                    this.f13230a.f = SystemClock.elapsedRealtime();
                    if (this.f13230a.e == 0) {
                        this.f13230a.e = SystemClock.elapsedRealtime();
                        if (this.f13230a.f13467c != null) {
                            this.f13230a.f13467c.sendEmptyMessage(1);
                        }
                    }
                    this.f13230a.d = activity == null ? null : activity.toString();
                } catch (Throwable unused) {
                }
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onSaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onStarted(Activity activity) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onStopped(Activity activity) {
                try {
                    if (this.f13230a.d != null) {
                        if (!this.f13230a.d.equals(activity == null ? null : activity.toString())) {
                            return;
                        }
                    }
                    if (this.f13230a.f13467c != null) {
                        long jElapsedRealtime = this.f13230a.e > 0 ? SystemClock.elapsedRealtime() - this.f13230a.e : 0L;
                        Message message = new Message();
                        message.what = 2;
                        message.obj = Long.valueOf(jElapsedRealtime);
                        this.f13230a.f13467c.sendMessage(message);
                    }
                    this.f13230a.e = 0L;
                    this.f13230a.d = null;
                } catch (Throwable unused) {
                }
            }
        });
    }

    public long c() {
        return this.f;
    }

    public boolean b() {
        return this.e == 0;
    }

    public static synchronized l a() {
        if (f13465a == null) {
            l lVar = new l();
            f13465a = lVar;
            if (lVar.f13467c != null) {
                f13465a.f13467c.sendEmptyMessage(0);
            }
        }
        return f13465a;
    }

    public void a(k kVar) {
        if (kVar == null) {
            return;
        }
        synchronized (this.f13466b) {
            if (this.f13466b.contains(kVar)) {
                return;
            }
            if (this.f13467c != null) {
                Message message = new Message();
                message.what = 3;
                message.obj = kVar;
                this.f13467c.sendMessage(message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if (z) {
            a(true, false, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, boolean z) {
        if (z) {
            a(false, false, j);
        }
    }

    private void a(boolean z, boolean z2, long j) {
        synchronized (this.f13466b) {
            Iterator<k> it = this.f13466b.iterator();
            while (it.hasNext()) {
                it.next().a(z, z2, j);
            }
        }
    }

    public static String a(String str) {
        return v.a(str, 101);
    }
}
