package com.netease.nimlib.mixpush;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.netease.nimlib.mixpush.hw.a;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.mixpush.MixPushConfig;
import defpackage.xd1;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f15435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f15436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SharedPreferences f15437c;
    private static Semaphore d = new Semaphore(1);
    private static com.netease.nimlib.mixpush.b.a e = new com.netease.nimlib.mixpush.b.a();
    private static c f;

    public static final boolean b() {
        return f15435a;
    }

    public static final int c() {
        return f15436b;
    }

    public static com.netease.nimlib.mixpush.b.a d() {
        return e;
    }

    public static void e() {
        e.a();
    }

    public static int f() {
        String strA = com.netease.nimlib.p.a.a();
        int i = 0;
        if (w.a((CharSequence) strA)) {
            return 0;
        }
        String lowerCase = strA.toLowerCase();
        if (lowerCase.equals("xiaomi")) {
            i = 5;
        } else if (lowerCase.equals(AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU)) {
            i = 7;
        } else if (lowerCase.equals(AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO)) {
            i = 9;
        } else if (lowerCase.equals(AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO) || lowerCase.equals("oneplus") || lowerCase.equals("realme")) {
            i = 10;
        } else if (!lowerCase.equals(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI) && (!lowerCase.equals(AgooConstants.MESSAGE_SYSTEM_SOURCE_HONOR) || a(com.netease.nimlib.c.b()))) {
            i = (lowerCase.equals(AgooConstants.MESSAGE_SYSTEM_SOURCE_HONOR) && a(com.netease.nimlib.c.b())) ? 11 : 8;
        } else if (k() && b(com.netease.nimlib.c.b())) {
            i = 6;
        }
        com.netease.nimlib.log.b.l("get push type from local " + i);
        return i;
    }

    public static final void g() {
        com.netease.nimlib.log.b.l("after sync, set hasPushed to false");
        f15435a = false;
    }

    public static final void h() {
        if (e.c()) {
            return;
        }
        com.netease.nimlib.mixpush.c.d.b(com.netease.nimlib.c.b(), e.d());
    }

    public static final void i() {
        com.netease.nimlib.mixpush.b.a.a(null, f15437c);
    }

    private static boolean k() {
        try {
            boolean zA = new a.C0557a().a();
            com.netease.nimlib.log.b.l(" isEmuiVersionSupportPush result: " + zA);
            return zA;
        } catch (Throwable th) {
            com.netease.nimlib.log.b.l(" isEmuiVersionSupportPush error:" + th);
            return false;
        }
    }

    public static void a(c cVar) {
        f = cVar;
    }

    private static boolean b(Context context) {
        try {
            int iIsHuaweiMobileServicesAvailable = HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(context);
            com.netease.nimlib.log.b.l(" isHuaweiMobileServicesAvailable result :" + iIsHuaweiMobileServicesAvailable);
            return iIsHuaweiMobileServicesAvailable == 0;
        } catch (Throwable th) {
            com.netease.nimlib.log.b.l(" isHuaweiMobileServicesAvailable error :" + th);
            return false;
        }
    }

    public static com.netease.nimlib.biz.d.a c(com.netease.nimlib.mixpush.b.a aVar) {
        return com.netease.nimlib.c.n() ? new com.netease.nimlib.mixpush.f.a(aVar) : new com.netease.nimlib.mixpush.d.a(aVar);
    }

    private static void d(final com.netease.nimlib.mixpush.b.a aVar) {
        AsyncTask.execute(new Runnable() { // from class: com.netease.nimlib.mixpush.e.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    e.d.tryAcquire(30L, TimeUnit.SECONDS);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                com.netease.nimlib.log.b.l("commit mix push token:" + aVar);
                com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(e.c(aVar)) { // from class: com.netease.nimlib.mixpush.e.2.1
                    @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                    public void a(com.netease.nimlib.biz.e.a aVar2) {
                        com.netease.nimlib.log.b.l("commit mix push token on result");
                        e.d.release();
                        com.netease.nimlib.biz.e.e.a aVar3 = (com.netease.nimlib.biz.e.e.a) aVar2;
                        if (!aVar3.n()) {
                            com.netease.nimlib.log.b.l("commit mix push token failed, error code=" + aVar3.r());
                            return;
                        }
                        com.netease.nimlib.mixpush.b.a.a(aVar);
                        StringBuilder sb = new StringBuilder();
                        sb.append("commit mix push token success, type=");
                        com.netease.nimlib.mixpush.b.a aVar4 = aVar;
                        sb.append(aVar4 == null ? null : Integer.valueOf(aVar4.d()));
                        com.netease.nimlib.log.b.l(sb.toString());
                    }
                });
            }
        });
    }

    public static c a() {
        return f;
    }

    public static boolean a(com.netease.nimlib.mixpush.b.a aVar) {
        if (aVar != null && !aVar.c()) {
            if (e.c()) {
                com.netease.nimlib.log.b.l(String.format("change current token from %s to %s", e, aVar));
                e = aVar;
                return true;
            }
            int iC = c();
            if (e.d() == iC) {
                return false;
            }
            if (aVar.d() == iC) {
                com.netease.nimlib.log.b.l(String.format("change current token from %s to %s", e, aVar));
                e = aVar;
                return true;
            }
            int iF = f();
            if (e.d() != iF && aVar.d() == iF) {
                com.netease.nimlib.log.b.l(String.format("change current token from %s to %s", e, aVar));
                e = aVar;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Context context, int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        f15437c = com.netease.nimlib.biz.l.Q();
        f15436b = i;
        f15435a = z;
        if (com.netease.nimlib.mixpush.c.e.a(context).isEmpty()) {
            com.netease.nimlib.log.b.l("afterLogin: local push environment unsupport");
            z4 = false;
        } else {
            z4 = true;
        }
        com.netease.nimlib.log.b.l("afterLogin: pushType " + i + " hasPushed " + z + " deviceChanged " + z2 + " localEnabled " + z3 + " localEnvSupport " + z4);
        if (z && !z3) {
            d(null);
        }
        e();
        if (z3) {
            if (z2) {
                com.netease.nimlib.mixpush.b.a.a(null);
            }
            MixPushConfig mixPushConfig = com.netease.nimlib.c.f().mixPushConfig;
            if (mixPushConfig != null && mixPushConfig.autoSelectPushType) {
                com.netease.nimlib.mixpush.c.d.a(context);
            } else {
                com.netease.nimlib.mixpush.c.d.a(context, f15436b);
            }
        }
    }

    private static boolean a(Context context) {
        try {
            return xd1.b().a(context);
        } catch (Throwable th) {
            com.netease.nimlib.log.b.l(" isHonorMobileServicesAvailable error:" + th);
            return false;
        }
    }

    public static final void b(@Nullable com.netease.nimlib.mixpush.b.a aVar) {
        c cVar = f;
        if (cVar != null) {
            cVar.a(aVar);
        }
        if (f15436b == 0) {
            return;
        }
        if (aVar != null && aVar.b()) {
            if (com.netease.nimlib.biz.l.n()) {
                d(aVar);
            }
        } else {
            com.netease.nimlib.mixpush.b.a.a(null);
            d(null);
        }
    }

    public static final void a(final com.netease.nimlib.ipc.a.c cVar) {
        if (cVar == null) {
            return;
        }
        com.netease.nimlib.log.b.l("after login, mix push state=" + cVar);
        String strC = cVar.c();
        String strC2 = com.netease.nimlib.push.c.c();
        final boolean z = (TextUtils.isEmpty(strC) || TextUtils.isEmpty(strC2) || strC.equals(strC2)) ? false : true;
        final boolean zN = com.netease.nimlib.biz.l.n();
        final int iA = cVar.a();
        final Context contextB = com.netease.nimlib.c.b();
        if (b.a(iA)) {
            b(contextB, iA, cVar.b(), z, zN);
        } else {
            com.netease.nimlib.c.b.a.a(contextB).postDelayed(new Runnable() { // from class: com.netease.nimlib.mixpush.e.1
                @Override // java.lang.Runnable
                public void run() {
                    e.b(contextB, iA, cVar.b(), z, zN);
                }
            }, 300L);
        }
    }

    public static final void a(boolean z, com.netease.nimlib.i.l lVar) {
        g.a().a(z, lVar, -1);
    }

    public static void a(boolean z, com.netease.nimlib.i.l lVar, int i) {
        g.a().a(z, lVar, i);
    }

    public static int a(boolean z) {
        int i;
        String strA = com.netease.nimlib.p.a.a();
        if (strA == null) {
            strA = "";
        }
        String upperCase = strA.toUpperCase();
        upperCase.hashCode();
        i = 9;
        switch (upperCase) {
            case "REALME":
            case "ONEPLUS":
            case "OPPO":
                i = 10;
                break;
            case "XIAOMI":
            case "BLACKSHARK":
                i = 5;
                break;
            case "PTAC":
            case "HUAWEI":
                i = 6;
                break;
            case "VIVO":
                break;
            case "HONOR":
                i = 11;
                break;
            case "MEIZU":
                i = 7;
                break;
            default:
                i = 8;
                break;
        }
        boolean z2 = com.netease.nimlib.mixpush.fcm.a.a() == 2;
        if (z && z2) {
            return 8;
        }
        return i;
    }
}
