package com.efs.sdk.memleaksdk.monitor.internal;

import android.os.Build;
import com.efs.sdk.memleaksdk.monitor.UMonitor;
import com.efs.sdk.memleaksdk.monitor.UMonitorJNI;
import com.efs.sdk.memleaksdk.monitor.internal.j;

/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8807a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final k f8808a = new k(0);
    }

    /* synthetic */ k(byte b2) {
        this();
    }

    private void a() {
        if (!this.f8807a && UMonitorJNI.f8338a) {
            this.f8807a = true;
            UMonitorJNI.initStrip();
        }
    }

    private k() {
    }

    public synchronized boolean a(String str, String str2) {
        g.b("UMonitor.Strip", "path: " + str + "\nstrip: " + str2);
        if (!UMonitor.isNotSupport()) {
            a();
            boolean zA = false;
            if (!this.f8807a) {
                g.d("UMonitor.Strip", "dump failed caused by so not loaded!");
                return false;
            }
            try {
                UMonitorJNI.initStripPath(str, str2);
                zA = j.a.f8806a.a(str);
                g.b("UMonitor.Strip", "dump result " + zA);
            } catch (Exception e) {
                g.b("UMonitor.Strip", "dump failed caused by ", e);
            }
            return zA;
        }
        throw new UnsupportedOperationException("not supported! android sdk version: " + Build.VERSION.SDK_INT);
    }
}
