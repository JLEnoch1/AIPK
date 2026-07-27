package com.xiaomi.push;

import com.xiaomi.push.gv;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.av;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes5.dex */
public class gz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f19554a = ew.PING_RTT.a();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static Hashtable<Integer, Long> f19555a = new Hashtable<>();
    }

    public static void a() {
        a(0, f19554a);
    }

    public static void a(int i) {
        ex exVarM503a = gx.m501a().m503a();
        exVarM503a.a(ew.CHANNEL_STATS_COUNTER.a());
        exVarM503a.c(i);
        gx.m501a().a(exVarM503a);
    }

    public static synchronized void a(int i, int i2) {
        if (i2 < 16777215) {
            a.f19555a.put(Integer.valueOf((i << 24) | i2), Long.valueOf(System.currentTimeMillis()));
        } else {
            com.xiaomi.channel.commonutils.logger.b.d("stats key should less than 16777215");
        }
    }

    public static void a(int i, int i2, int i3, String str, int i4) {
        ex exVarM503a = gx.m501a().m503a();
        exVarM503a.a((byte) i);
        exVarM503a.a(i2);
        exVarM503a.b(i3);
        exVarM503a.b(str);
        exVarM503a.c(i4);
        gx.m501a().a(exVarM503a);
    }

    public static synchronized void a(int i, int i2, String str, int i3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i4 = (i << 24) | i2;
        if (a.f19555a.containsKey(Integer.valueOf(i4))) {
            ex exVarM503a = gx.m501a().m503a();
            exVarM503a.a(i2);
            exVarM503a.b((int) (jCurrentTimeMillis - a.f19555a.get(Integer.valueOf(i4)).longValue()));
            exVarM503a.b(str);
            if (i3 > -1) {
                exVarM503a.c(i3);
            }
            gx.m501a().a(exVarM503a);
            a.f19555a.remove(Integer.valueOf(i2));
        } else {
            com.xiaomi.channel.commonutils.logger.b.d("stats key not found");
        }
    }

    public static void a(XMPushService xMPushService, av.b bVar) {
        new gs(xMPushService, bVar).a();
    }

    public static void a(String str, int i, Exception exc) {
        ex exVarM503a = gx.m501a().m503a();
        if (i > 0) {
            exVarM503a.a(ew.GSLB_REQUEST_SUCCESS.a());
            exVarM503a.b(str);
            exVarM503a.b(i);
            gx.m501a().a(exVarM503a);
            return;
        }
        try {
            gv.a aVarA = gv.a(exc);
            exVarM503a.a(aVarA.f19547a.a());
            exVarM503a.c(aVarA.f598a);
            exVarM503a.b(str);
            gx.m501a().a(exVarM503a);
        } catch (NullPointerException unused) {
        }
    }

    public static void a(String str, Exception exc) {
        try {
            gv.a aVarB = gv.b(exc);
            ex exVarM503a = gx.m501a().m503a();
            exVarM503a.a(aVarB.f19547a.a());
            exVarM503a.c(aVarB.f598a);
            exVarM503a.b(str);
            gx.m501a().a(exVarM503a);
        } catch (NullPointerException unused) {
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static byte[] m507a() {
        ey eyVarM504a = gx.m501a().m504a();
        if (eyVarM504a != null) {
            return ip.a(eyVarM504a);
        }
        return null;
    }

    public static void b() {
        a(0, f19554a, null, -1);
    }

    public static void b(String str, Exception exc) {
        try {
            gv.a aVarD = gv.d(exc);
            ex exVarM503a = gx.m501a().m503a();
            exVarM503a.a(aVarD.f19547a.a());
            exVarM503a.c(aVarD.f598a);
            exVarM503a.b(str);
            gx.m501a().a(exVarM503a);
        } catch (NullPointerException unused) {
        }
    }
}
