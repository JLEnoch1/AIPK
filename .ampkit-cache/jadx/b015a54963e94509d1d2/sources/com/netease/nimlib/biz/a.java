package com.netease.nimlib.biz;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.netease.mobsec.grow.GrowDevice;
import com.netease.nimlib.o.v;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.util.NIMUtil;
import com.netease.nimlib.session.MsgDBHelper;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.netease.nimlib.biz.g.a f14339a = new com.netease.nimlib.biz.g.a(2, 30);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Class f14340b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f14341c = false;
    private static com.netease.nimlib.e.a d = null;
    private static String e = "";

    public static boolean b() {
        boolean zC = c.c();
        boolean zL = com.netease.nimlib.e.l();
        boolean z = zC && zL;
        com.netease.nimlib.log.c.b.a.d("AGCHelper", "current grow device enable = " + zC + ",enableGrowDevice option = " + zL);
        return z;
    }

    public static String c() {
        return e;
    }

    public static boolean d() {
        boolean zI = c.i();
        com.netease.nimlib.log.c.b.a.d("AGCHelper", "isExceptionContextDiskInfoEnabled = " + zI);
        return zI;
    }

    public static long e() {
        long jH = c.h();
        com.netease.nimlib.log.c.b.a.d("AGCHelper", "getExceptionContextDiskInfoFrequencyControl = " + jH);
        return jH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g(boolean z) {
        if (!f14341c || !b()) {
            return "";
        }
        if (z || TextUtils.isEmpty(e)) {
            try {
                if (f14340b == null) {
                    String str = GrowDevice.f14104a;
                    f14340b = GrowDevice.class;
                }
                Class cls = f14340b;
                e = (String) cls.getDeclaredMethod("getToken", new Class[0]).invoke(cls.getDeclaredMethod("get", new Class[0]).invoke(null, new Object[0]), new Object[0]);
                com.netease.nimlib.log.c.b.a.c("AGCHelper", "GrowDevice getToken = " + e);
                if (!TextUtils.isEmpty(e)) {
                    l.a(e);
                    c.a(e);
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("AGCHelper", "GrowDevice getToken failed,e = " + th);
                com.netease.nimlib.n.e.a("GrowDevice", com.netease.nimlib.n.b.k.kGetAddress, th.toString(), "GrowDevice getToken failed,e = " + th);
            }
        }
        return e;
    }

    public static boolean h() {
        boolean zL = c.l();
        com.netease.nimlib.log.c.b.a.d("AGCHelper", "isDatabaseMessageParameterizedEnable = " + zL);
        return zL;
    }

    public static void a() {
        if (com.netease.nimlib.e.r() || com.netease.nimlib.e.l()) {
            long jE = l.e();
            long jA = y.a();
            com.netease.nimlib.log.c.b.a.c("AGCHelper", "app gray config expiration = " + jE + "，currentTimeMillis = " + jA);
            if (jE < jA) {
                String strA = v.a();
                String strB = v.b();
                com.netease.nimlib.biz.d.d.c cVar = new com.netease.nimlib.biz.d.d.c(strA, strB);
                com.netease.nimlib.log.c.b.a.d("AGCHelper", "[SID 6,CID 27] app gray out ttl,phoneModel = " + strA + ", versionRelease = " + strB);
                i.a().a(new com.netease.nimlib.biz.g.c(cVar, f14339a) { // from class: com.netease.nimlib.biz.a.1
                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                    public void a(com.netease.nimlib.biz.e.a aVar) {
                        if (!aVar.n()) {
                            com.netease.nimlib.log.c.b.a.d("AGCHelper", "[SID 6,CID 27] request failed, error code = " + aVar.r());
                            return;
                        }
                        com.netease.nimlib.biz.e.d.b bVar = (com.netease.nimlib.biz.e.d.b) aVar;
                        l.b(y.a() + (bVar.c() * 1000));
                        l.b(bVar.a());
                        c.a(bVar.b());
                        com.netease.nimlib.log.c.b.a.d("AGCHelper", "[SID 6,CID 27] request success");
                        com.netease.nimlib.log.c.b.a.c("AGCHelper", "[SID 6,CID 27] ttl = " + bVar.c());
                        com.netease.nimlib.log.c.b.a.c("AGCHelper", "[SID 6,CID 27] mixStoreEnable = " + bVar.a());
                        com.netease.nimlib.log.c.b.a.c("AGCHelper", "[SID 6,CID 27] growDeviceEnable = " + bVar.d());
                        com.netease.nimlib.log.c.b.a.c("AGCHelper", "[SID 6,CID 27] abtestIntervalFlag = " + bVar.b());
                        if (com.netease.nimlib.e.r() && bVar.a()) {
                            com.netease.nimlib.log.c.b.a.d("AGCHelper", "[SID 6,CID 27] app gray mix store enable");
                            if (com.netease.nimlib.biz.b.b.a().e()) {
                                com.netease.nimlib.biz.b.b.a().c();
                            } else {
                                com.netease.nimlib.biz.b.b.a().a(new com.netease.nimlib.c.a<Boolean>() { // from class: com.netease.nimlib.biz.a.1.1
                                    @Override // com.netease.nimlib.c.a
                                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                    public void onCallback(Boolean bool) {
                                        com.netease.nimlib.log.c.b.a.d("AGCHelper", "HighAvailableManager init result = " + bool);
                                    }
                                });
                            }
                        } else {
                            com.netease.nimlib.log.c.b.a.d("AGCHelper", "[SID 6,CID 27] app gray mix store disable");
                        }
                        if (a.b()) {
                            a.a(com.netease.nimlib.c.b());
                            return;
                        }
                        l.a("");
                        c.a("");
                        String unused = a.e = "";
                    }
                });
                return;
            }
            com.netease.nimlib.log.c.b.a.d("AGCHelper", "[SID 6,CID 27] app gray in ttl");
            if (com.netease.nimlib.biz.b.b.a().b()) {
                com.netease.nimlib.log.c.b.a.d("AGCHelper", "[SID 6,CID 27] app gray mix store enable");
                if (com.netease.nimlib.biz.b.b.a().e()) {
                    com.netease.nimlib.biz.b.b.a().c();
                } else {
                    com.netease.nimlib.biz.b.b.a().a(new com.netease.nimlib.c.a<Boolean>() { // from class: com.netease.nimlib.biz.a.2
                        @Override // com.netease.nimlib.c.a
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public void onCallback(Boolean bool) {
                            com.netease.nimlib.log.c.b.a.d("AGCHelper", "HighAvailableManager init result = " + bool);
                        }
                    });
                }
            } else {
                com.netease.nimlib.log.c.b.a.d("AGCHelper", "[SID 6,CID 27] app gray mix store disable");
            }
            if (b()) {
                a(com.netease.nimlib.c.b());
                return;
            }
            l.a("");
            c.a("");
            e = "";
        }
    }

    public static void c(boolean z) {
        com.netease.nimlib.log.c.b.a.d("AGCHelper", "setDatabaseFunctionTransformationEnable = " + z);
        c.f(z);
        MsgDBHelper.abTestSelected = z;
    }

    public static boolean f() {
        boolean zJ = c.j();
        com.netease.nimlib.log.c.b.a.d("AGCHelper", "isDatabaseFunctionTransformationEnable = " + zJ);
        return zJ;
    }

    public static void d(boolean z) {
        com.netease.nimlib.log.c.b.a.d("AGCHelper", "setDatabaseMessageParameterizedEnable = " + z);
        c.g(z);
        MsgDBHelper.abTestSelectedMsg = z;
    }

    public static void e(boolean z) {
        com.netease.nimlib.log.c.b.a.d("AGCHelper", "setExceptionDatabaseTransformStringError20231225Enable = " + z);
        c.h(z);
    }

    private static void b(Context context) {
        try {
            if (f14340b == null) {
                String str = GrowDevice.f14104a;
                f14340b = GrowDevice.class;
            }
            Class cls = f14340b;
            cls.getDeclaredMethod("init", Context.class, String.class).invoke(cls.getDeclaredMethod("get", new Class[0]).invoke(null, new Object[0]), context, "060ddb572b854dc69d1c86a8bab3422c");
            com.netease.nimlib.log.c.b.a.c("AGCHelper", "GrowDevice init success");
            f14341c = true;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("AGCHelper", "GrowDevice init failed,e = " + th);
            com.netease.nimlib.n.e.a("GrowDevice", com.netease.nimlib.n.b.k.kLoad, th.toString(), "GrowDevice init failed,e = " + th);
        }
    }

    public static void b(boolean z) {
        c.e(z);
        com.netease.nimlib.log.c.b.a.d("AGCHelper", "setExceptionContextDiskInfoEnabled = " + z);
    }

    public static boolean g() {
        boolean zK = c.k();
        com.netease.nimlib.log.c.b.a.d("AGCHelper", "isDatabaseMessageParameterizedEnable = " + zK);
        return zK;
    }

    public static void a(boolean z) {
        com.netease.nimlib.log.c.b.a.d("AGCHelper", "setGrowDeviceEnable = " + z);
        c.b(z);
        if (com.netease.nimlib.l.d()) {
            if (!z) {
                l.a("");
                c.a("");
                e = "";
                return;
            }
            a(com.netease.nimlib.c.b());
        }
    }

    public static String a(Context context) {
        if (context == null) {
            return "";
        }
        try {
            if (!NIMUtil.isMainProcess(context) || !b()) {
                return "";
            }
            if (!TextUtils.isEmpty(e)) {
                return e;
            }
            if (!f14341c) {
                b(context);
                com.netease.nimlib.c.b.a.a(context).postDelayed(new Runnable() { // from class: com.netease.nimlib.biz.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        a.g(true);
                    }
                }, PushUIConfig.dismissTime);
            } else {
                g(false);
            }
            String strA = l.a();
            e = strA;
            return strA;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("AGCHelper", "getGrowDevice exception", th);
            return "";
        }
    }

    public static void a(long j) {
        c.c(j);
        com.netease.nimlib.log.c.b.a.d("AGCHelper", "setExceptionContextDiskInfoFrequencyControl = " + j);
    }
}
