package com.xiaomi.push;

import android.content.Context;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r9) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.er.a(android.content.Context):void");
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
