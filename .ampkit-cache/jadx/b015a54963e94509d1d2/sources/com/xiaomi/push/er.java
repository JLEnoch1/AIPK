package com.xiaomi.push;

import android.content.Context;
import android.content.pm.ServiceInfo;
import com.xiaomi.push.service.XMJobService;

/* JADX INFO: loaded from: classes5.dex */
public final class er {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static a f476a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String f477a = XMJobService.class.getCanonicalName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f19447a = 0;

    interface a {
        /* JADX INFO: renamed from: a */
        void mo430a();

        void a(boolean z);

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        boolean mo429a();
    }

    public static synchronized void a() {
        if (f476a == null) {
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.c("stop alarm.");
        f476a.mo430a();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007b A[EDGE_INSN: B:49:0x007b->B:31:0x007b BREAK  A[LOOP:0: B:11:0x002f->B:28:0x0075], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context) {
        es esVar;
        Context applicationContext = context.getApplicationContext();
        if ("com.xiaomi.xmsf".equals(applicationContext.getPackageName())) {
            esVar = new es(applicationContext);
        } else {
            int i = 0;
            try {
                ServiceInfo[] serviceInfoArr = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 4).services;
                if (serviceInfoArr != null) {
                    int length = serviceInfoArr.length;
                    int i2 = 0;
                    while (i < length) {
                        try {
                            ServiceInfo serviceInfo = serviceInfoArr[i];
                            if ("android.permission.BIND_JOB_SERVICE".equals(serviceInfo.permission)) {
                                String str = f477a;
                                if (str.equals(serviceInfo.name)) {
                                    i2 = 1;
                                    if (i2 == 1) {
                                        break;
                                    }
                                } else {
                                    try {
                                        if (str.equals(t.a(applicationContext, serviceInfo.name).getSuperclass().getCanonicalName())) {
                                        }
                                    } catch (Exception unused) {
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                            }
                            if (f477a.equals(serviceInfo.name) && "android.permission.BIND_JOB_SERVICE".equals(serviceInfo.permission)) {
                                i = 1;
                                break;
                            }
                            i++;
                        } catch (Exception e) {
                            e = e;
                            i = i2;
                            com.xiaomi.channel.commonutils.logger.b.m148a("check service err : " + e.getMessage());
                        }
                    }
                    i = i2;
                }
            } catch (Exception e2) {
                e = e2;
            }
            if (i == 0 && t.m778a(applicationContext)) {
                throw new RuntimeException("Should export service: " + f477a + " with permission android.permission.BIND_JOB_SERVICE in AndroidManifest.xml file");
            }
            esVar = new es(applicationContext);
        }
        f476a = esVar;
    }

    public static synchronized void a(Context context, int i) {
        int i2 = f19447a;
        if (!"com.xiaomi.xmsf".equals(context.getPackageName())) {
            if (i == 2) {
                f19447a = 2;
            } else {
                f19447a = 0;
            }
        }
        int i3 = f19447a;
        if (i2 != i3 && i3 == 2) {
            a();
            f476a = new eu(context);
        }
    }

    public static synchronized void a(boolean z) {
        if (f476a == null) {
            com.xiaomi.channel.commonutils.logger.b.m148a("timer is not initialized");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.c("register alarm. (" + z + ")");
        f476a.a(z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized boolean m428a() {
        a aVar = f476a;
        if (aVar == null) {
            return false;
        }
        return aVar.mo429a();
    }
}
