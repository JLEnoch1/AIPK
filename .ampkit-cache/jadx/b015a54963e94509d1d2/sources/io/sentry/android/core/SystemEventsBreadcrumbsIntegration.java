package io.sentry.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.baidu.platform.comapi.map.MapBundleKey;
import defpackage.e90;
import defpackage.gm1;
import defpackage.hm1;
import defpackage.jd1;
import defpackage.kq3;
import defpackage.lf1;
import defpackage.tl2;
import defpackage.z7;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class SystemEventsBreadcrumbsIntegration implements gm1, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f22431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SentryAndroidOptions f22432c;
    private final List<String> d;
    private boolean e;
    private final Object f;

    static final class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final lf1 f22433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SentryAndroidOptions f22434b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e90 f22435c = new e90(z7.b(), 60000, 0);

        a(lf1 lf1Var, SentryAndroidOptions sentryAndroidOptions) {
            this.f22433a = lf1Var;
            this.f22434b = sentryAndroidOptions;
        }

        private io.sentry.c b(long j, Intent intent, String str, boolean z) {
            io.sentry.c cVar = new io.sentry.c(j);
            cVar.q("system");
            cVar.m("device.event");
            String strD = kq3.d(str);
            if (strD != null) {
                cVar.n(com.umeng.ccg.a.z, strD);
            }
            if (z) {
                Float fC = t.c(intent, this.f22434b);
                if (fC != null) {
                    cVar.n(MapBundleKey.MapObjKey.OBJ_LEVEL, fC);
                }
                Boolean boolS = t.s(intent, this.f22434b);
                if (boolS != null) {
                    cVar.n("charging", boolS);
                }
            } else {
                Bundle extras = intent.getExtras();
                HashMap map = new HashMap();
                if (extras != null && !extras.isEmpty()) {
                    for (String str2 : extras.keySet()) {
                        try {
                            Object obj = extras.get(str2);
                            if (obj != null) {
                                map.put(str2, obj.toString());
                            }
                        } catch (Throwable th) {
                            this.f22434b.getLogger().a(SentryLevel.ERROR, th, "%s key of the %s action threw an error.", str2, str);
                        }
                    }
                    cVar.n("extras", map);
                }
            }
            cVar.o(SentryLevel.INFO);
            return cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(long j, Intent intent, String str, boolean z) {
            io.sentry.c cVarB = b(j, intent, str, z);
            jd1 jd1Var = new jd1();
            jd1Var.k("android:intent", intent);
            this.f22433a.t(cVarB, jd1Var);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            final String action = intent.getAction();
            final boolean zEquals = "android.intent.action.BATTERY_CHANGED".equals(action);
            if (zEquals && this.f22435c.a()) {
                return;
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                this.f22434b.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f22462a.c(jCurrentTimeMillis, intent, action, zEquals);
                    }
                });
            } catch (Throwable th) {
                this.f22434b.getLogger().a(SentryLevel.ERROR, th, "Failed to submit system event breadcrumb action.", new Object[0]);
            }
        }
    }

    public SystemEventsBreadcrumbsIntegration(Context context) {
        this(context, h());
    }

    public static List<String> h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.intent.action.ACTION_SHUTDOWN");
        arrayList.add("android.intent.action.AIRPLANE_MODE");
        arrayList.add("android.intent.action.BATTERY_CHANGED");
        arrayList.add("android.intent.action.CAMERA_BUTTON");
        arrayList.add("android.intent.action.CONFIGURATION_CHANGED");
        arrayList.add("android.intent.action.DATE_CHANGED");
        arrayList.add("android.intent.action.DEVICE_STORAGE_LOW");
        arrayList.add("android.intent.action.DEVICE_STORAGE_OK");
        arrayList.add("android.intent.action.DOCK_EVENT");
        arrayList.add("android.intent.action.DREAMING_STARTED");
        arrayList.add("android.intent.action.DREAMING_STOPPED");
        arrayList.add("android.intent.action.INPUT_METHOD_CHANGED");
        arrayList.add("android.intent.action.LOCALE_CHANGED");
        arrayList.add("android.intent.action.SCREEN_OFF");
        arrayList.add("android.intent.action.SCREEN_ON");
        arrayList.add("android.intent.action.TIMEZONE_CHANGED");
        arrayList.add("android.intent.action.TIME_SET");
        arrayList.add("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        arrayList.add("android.os.action.POWER_SAVE_MODE_CHANGED");
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(lf1 lf1Var, SentryOptions sentryOptions) {
        synchronized (this.f) {
            if (!this.e) {
                r(lf1Var, (SentryAndroidOptions) sentryOptions);
            }
        }
    }

    private void r(lf1 lf1Var, SentryAndroidOptions sentryAndroidOptions) {
        this.f22431b = new a(lf1Var, sentryAndroidOptions);
        IntentFilter intentFilter = new IntentFilter();
        Iterator<String> it = this.d.iterator();
        while (it.hasNext()) {
            intentFilter.addAction(it.next());
        }
        try {
            p.registerReceiver(this.f22430a, sentryAndroidOptions, this.f22431b, intentFilter);
            sentryAndroidOptions.getLogger().c(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration installed.", new Object[0]);
            hm1.a("SystemEventsBreadcrumbs");
        } catch (Throwable th) {
            sentryAndroidOptions.setEnableSystemEventBreadcrumbs(false);
            sentryAndroidOptions.getLogger().b(SentryLevel.ERROR, "Failed to initialize SystemEventsBreadcrumbsIntegration.", th);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f) {
            this.e = true;
        }
        a aVar = this.f22431b;
        if (aVar != null) {
            this.f22430a.unregisterReceiver(aVar);
            this.f22431b = null;
            SentryAndroidOptions sentryAndroidOptions = this.f22432c;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().c(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration remove.", new Object[0]);
            }
        }
    }

    @Override // defpackage.gm1
    public void m(final lf1 lf1Var, final SentryOptions sentryOptions) {
        tl2.c(lf1Var, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) tl2.c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f22432c = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().c(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f22432c.isEnableSystemEventBreadcrumbs()));
        if (this.f22432c.isEnableSystemEventBreadcrumbs()) {
            try {
                sentryOptions.getExecutorService().submit(new Runnable() { // from class: xr3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f27846a.q(lf1Var, sentryOptions);
                    }
                });
            } catch (Throwable th) {
                sentryOptions.getLogger().b(SentryLevel.DEBUG, "Failed to start SystemEventsBreadcrumbsIntegration on executor thread.", th);
            }
        }
    }

    public SystemEventsBreadcrumbsIntegration(Context context, List<String> list) {
        this.e = false;
        this.f = new Object();
        this.f22430a = (Context) tl2.c(p.h(context), "Context is required");
        this.d = (List) tl2.c(list, "Actions list is required");
    }
}
