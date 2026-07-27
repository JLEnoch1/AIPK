package com.netease.nimlib.push.net.lbs;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import com.netease.nimlib.push.g;
import com.netease.nimlib.push.net.lbs.a;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public static final IPVersion f16018a = IPVersion.IPV4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static IPVersion f16019b = null;

    /* JADX INFO: renamed from: com.netease.nimlib.push.net.lbs.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16020a;

        static {
            int[] iArr = new int[IPVersion.values().length];
            f16020a = iArr;
            try {
                iArr[IPVersion.IPV4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16020a[IPVersion.IPV6.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16020a[IPVersion.ANY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16020a[IPVersion.IPV6_FIRST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.netease.nimlib.push.net.lbs.a$a, reason: collision with other inner class name */
    public interface InterfaceC0570a {
        void onObtainedSupportive(Boolean bool);
    }

    public static IPVersion a() {
        IPVersion iPVersionC;
        IPVersion iPVersionD = d();
        int i = AnonymousClass1.f16020a[iPVersionD.ordinal()];
        if (i == 1) {
            iPVersionC = IPVersion.IPV4;
        } else if (i != 2) {
            iPVersionC = null;
            if (i == 3) {
                try {
                    iPVersionC = c();
                    com.netease.nimlib.log.c.b.a.f("LBSIPVHelper", "detect ip version result = " + iPVersionC);
                } catch (InterruptedException unused) {
                    com.netease.nimlib.log.c.b.a.f("LBSIPVHelper", "detect ip version error");
                }
                if (iPVersionC == null) {
                    iPVersionC = f16018a;
                }
            } else if (i == 4) {
                try {
                    iPVersionC = b();
                    com.netease.nimlib.log.c.b.a.f("LBSIPVHelper", "detect ip version with ipv6 first result = " + iPVersionC);
                } catch (InterruptedException e) {
                    com.netease.nimlib.log.c.b.a.f("LBSIPVHelper", "detect ip version with ipv6 first error");
                    e.printStackTrace();
                }
            }
        } else {
            iPVersionC = IPVersion.IPV6;
        }
        if (iPVersionC != null) {
            iPVersionD = iPVersionC;
        }
        f16019b = iPVersionD;
        g.a(iPVersionD);
        com.netease.nimlib.log.c.b.a.d("LBSIPVHelper", "choose ip protocol version: " + f16019b);
        return f16019b;
    }

    public static synchronized IPVersion b() throws InterruptedException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Semaphore semaphore = new Semaphore(1);
        final Boolean[] boolArr = {null, null};
        semaphore.acquire();
        a(new InterfaceC0570a() { // from class: gm4
            @Override // com.netease.nimlib.push.net.lbs.a.InterfaceC0570a
            public final void onObtainedSupportive(Boolean bool) {
                a.a(boolArr, semaphore, bool);
            }
        });
        b(new InterfaceC0570a() { // from class: rm4
            @Override // com.netease.nimlib.push.net.lbs.a.InterfaceC0570a
            public final void onObtainedSupportive(Boolean bool) {
                a.a(boolArr, countDownLatch, bool);
            }
        });
        countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
        Boolean bool = Boolean.TRUE;
        if (bool.equals(boolArr[1])) {
            return IPVersion.IPV6;
        }
        semaphore.acquire();
        semaphore.release();
        if (bool.equals(boolArr[0])) {
            return IPVersion.IPV4;
        }
        return IPVersion.IPV6;
    }

    public static synchronized IPVersion c() throws InterruptedException {
        final CountDownLatch countDownLatch = new CountDownLatch(2);
        final Semaphore semaphore = new Semaphore(2);
        final Boolean[] boolArr = {null, null};
        com.netease.nimlib.log.c.b.a.d("LBSIPVHelper", "start detecting IP Version");
        semaphore.acquire();
        a(new InterfaceC0570a() { // from class: wm4
            @Override // com.netease.nimlib.push.net.lbs.a.InterfaceC0570a
            public final void onObtainedSupportive(Boolean bool) {
                a.b(boolArr, countDownLatch, semaphore, bool);
            }
        });
        semaphore.acquire();
        b(new InterfaceC0570a() { // from class: bn4
            @Override // com.netease.nimlib.push.net.lbs.a.InterfaceC0570a
            public final void onObtainedSupportive(Boolean bool) {
                a.a(boolArr, countDownLatch, semaphore, bool);
            }
        });
        countDownLatch.await(200L, TimeUnit.MILLISECONDS);
        Boolean bool = Boolean.TRUE;
        if (!bool.equals(boolArr[0]) && !bool.equals(boolArr[1])) {
            Boolean bool2 = Boolean.FALSE;
            if (bool2.equals(boolArr[0]) && bool2.equals(boolArr[1])) {
                return null;
            }
            com.netease.nimlib.log.c.b.a.d("LBSIPVHelper", "arrive the first time limit, t=200");
            semaphore.acquire();
            if (!bool.equals(boolArr[0]) && !bool.equals(boolArr[1])) {
                semaphore.acquire();
            }
            if (boolArr[0] == null && boolArr[1] == null) {
                com.netease.nimlib.log.c.b.a.d("LBSIPVHelper", "detect timeout, t=1000");
            } else {
                com.netease.nimlib.log.c.b.a.d("LBSIPVHelper", "detect completed, ipv4: " + bool.equals(boolArr[0]) + "; ipv6: " + bool.equals(boolArr[1]));
            }
            return a(boolArr[0], boolArr[1]);
        }
        return a(boolArr[0], boolArr[1]);
    }

    public static IPVersion d() {
        IPVersion iPVersion = com.netease.nimlib.c.i() == null ? null : com.netease.nimlib.c.i().ipProtocolVersion;
        return iPVersion == null ? f16018a : iPVersion;
    }

    @NonNull
    public static IPVersion e() {
        com.netease.nimlib.log.c.b.a.d("LBSIPVHelper", "last chosen ip version is " + f16019b);
        return (f16019b == IPVersion.IPV4 || f16019b == IPVersion.IPV6 || f16019b == IPVersion.ANY) ? f16019b : a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Boolean[] boolArr, CountDownLatch countDownLatch, Semaphore semaphore, Boolean bool) {
        Boolean bool2 = Boolean.TRUE;
        Boolean boolValueOf = Boolean.valueOf(bool2.equals(bool));
        boolArr[0] = boolValueOf;
        com.netease.nimlib.log.c.b.a.d("LBSIPVHelper", !bool2.equals(boolValueOf) ? "IPv4 unavailable" : "IPv4 available");
        countDownLatch.countDown();
        semaphore.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Boolean[] boolArr, Semaphore semaphore, Boolean bool) {
        Boolean bool2 = Boolean.TRUE;
        Boolean boolValueOf = Boolean.valueOf(bool2.equals(bool));
        boolArr[0] = boolValueOf;
        com.netease.nimlib.log.c.b.a.d("LBSIPVHelper", !bool2.equals(boolValueOf) ? "IPv4 unavailable" : "IPv4 available");
        semaphore.release();
    }

    private static void b(InterfaceC0570a interfaceC0570a) {
        a(com.netease.nimlib.d.g.d(), "LBSIPVHelper/IPv6", interfaceC0570a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Boolean[] boolArr, CountDownLatch countDownLatch, Boolean bool) {
        Boolean bool2 = Boolean.TRUE;
        Boolean boolValueOf = Boolean.valueOf(bool2.equals(bool));
        boolArr[1] = boolValueOf;
        com.netease.nimlib.log.c.b.a.d("LBSIPVHelper", !bool2.equals(boolValueOf) ? "IPv6 unavailable" : "IPv6 available");
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Boolean[] boolArr, CountDownLatch countDownLatch, Semaphore semaphore, Boolean bool) {
        Boolean bool2 = Boolean.TRUE;
        Boolean boolValueOf = Boolean.valueOf(bool2.equals(bool));
        boolArr[1] = boolValueOf;
        com.netease.nimlib.log.c.b.a.d("LBSIPVHelper", !bool2.equals(boolValueOf) ? "IPv6 unavailable" : "IPv6 available");
        countDownLatch.countDown();
        semaphore.release();
    }

    private static IPVersion a(Boolean bool, Boolean bool2) {
        Boolean bool3 = Boolean.TRUE;
        if (bool3.equals(bool)) {
            return bool3.equals(bool2) ? IPVersion.ANY : IPVersion.IPV4;
        }
        if (bool3.equals(bool2)) {
            return IPVersion.IPV6;
        }
        return null;
    }

    private static void a(InterfaceC0570a interfaceC0570a) {
        a(com.netease.nimlib.d.g.c(), "LBSIPVHelper/IPv4", interfaceC0570a);
    }

    private static void a(final String str, String str2, final InterfaceC0570a interfaceC0570a) {
        final Boolean[] boolArr = {null};
        HandlerThread handlerThread = new HandlerThread(str2);
        handlerThread.start();
        new Handler(handlerThread.getLooper()).post(new Runnable() { // from class: am4
            @Override // java.lang.Runnable
            public final void run() {
                a.a(str, interfaceC0570a, boolArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00df  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(java.lang.String r17, com.netease.nimlib.push.net.lbs.a.InterfaceC0570a r18, java.lang.Boolean[] r19) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.push.net.lbs.a.a(java.lang.String, com.netease.nimlib.push.net.lbs.a$a, java.lang.Boolean[]):void");
    }
}
