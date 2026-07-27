package com.mob.tools.c;

import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.CSCenter;
import com.mob.commons.ab;
import com.mob.commons.l;
import com.mob.tools.MobLog;
import com.mob.tools.b.c;
import com.mob.tools.b.d;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ThreadLocal<Boolean> f13893a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ThreadLocal<Boolean> f13894b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ThreadLocal<Boolean> f13895c = new ThreadLocal<>();
    private static volatile String e = null;
    private static final List<String> d = Arrays.asList("bgmdl", "gmnft", "gbrd", "govsit", "govsnm", "golgu", "gocnty", "galgu", "gtmne", "gsnmd", "gpgnm", "gpnmmt", "gpvsnm", "gpvsme", "cinmnps", "ckpmsi", "gaplcn", "gpgif", "gpgiffist", "gcrtpcnm", "gscpt", "cird", "cknavbl", "ipgist", "ckua", "ubenbl", "dvenbl", "vnmt", "iwpxy", "cx", "degb", "gdtlnktpfs", "gpgiffcin", "gpgifstrg", "gtaif", "gtaifprm", "rsaciy", "gsnmdfp", "gcrie", "gcriefce", "gdvk", "gdvkfc", "godhm", "godm", "gmpfis");

    @b
    public static Object a(String str, ArrayList<Object> arrayList) {
        try {
            return b(str, arrayList);
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    private static Object b(String str, ArrayList<Object> arrayList) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.mob.tools.b.a aVarA = a(str);
        if ("gmpfis".equals(str)) {
            if (arrayList != null && arrayList.size() == 4) {
                return aVarA.b(((Boolean) arrayList.get(0)).booleanValue(), ((Integer) arrayList.get(1)).intValue(), (String) arrayList.get(2), ((Integer) arrayList.get(3)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("cird".equals(str)) {
            return Boolean.valueOf(aVarA.a());
        }
        if ("cx".equals(str)) {
            return Boolean.valueOf(aVarA.b());
        }
        if ("ckpd".equals(str)) {
            return Boolean.valueOf(aVarA.c());
        }
        if ("degb".equals(str)) {
            return Boolean.valueOf(aVarA.d());
        }
        if ("vnmt".equals(str)) {
            return Boolean.valueOf(aVarA.e());
        }
        if ("ckua".equals(str)) {
            return Boolean.valueOf(aVarA.f());
        }
        if ("dvenbl".equals(str)) {
            return Boolean.valueOf(aVarA.g());
        }
        if ("ubenbl".equals(str)) {
            return Boolean.valueOf(aVarA.h());
        }
        if ("iwpxy".equals(str)) {
            return Boolean.valueOf(aVarA.i());
        }
        if ("gavti".equals(str)) {
            return aVarA.j();
        }
        if ("gsimt".equals(str)) {
            return aVarA.a(false);
        }
        if ("gsimtfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return aVarA.a(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gbsi".equals(str)) {
            return aVarA.b(false);
        }
        if ("gbsifce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return aVarA.b(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrie".equals(str)) {
            return aVarA.c(false);
        }
        if ("gcriefce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return aVarA.c(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrnmfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return aVarA.d(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrnm".equals(str)) {
            return aVarA.d(false);
        }
        if ("gmivsn".equals(str)) {
            return aVarA.k();
        }
        if ("bgmdl".equals(str)) {
            return aVarA.l();
        }
        if ("gmnft".equals(str)) {
            return aVarA.m();
        }
        if ("gbrd".equals(str)) {
            return aVarA.n();
        }
        if ("gdvtp".equals(str)) {
            return aVarA.o();
        }
        if ("gtecloc".equals(str)) {
            return aVarA.p();
        }
        if ("gnbclin".equals(str)) {
            return aVarA.q();
        }
        if ("wmcwi".equals(str)) {
            return aVarA.e(false);
        }
        if ("wmcwifce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return aVarA.e(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("govsit".equals(str)) {
            return Integer.valueOf(aVarA.s());
        }
        if ("govsnm".equals(str)) {
            return aVarA.t();
        }
        if ("golgu".equals(str)) {
            return aVarA.u();
        }
        if ("gocnty".equals(str)) {
            return aVarA.v();
        }
        if ("gcuin".equals(str)) {
            return aVarA.w();
        }
        if ("gtydvin".equals(str)) {
            return aVarA.x();
        }
        if ("gqmkn".equals(str)) {
            return aVarA.y();
        }
        if ("gszin".equals(str)) {
            return aVarA.z();
        }
        if ("gmrin".equals(str)) {
            return aVarA.A();
        }
        if ("galgu".equals(str)) {
            return aVarA.B();
        }
        if ("gscsz".equals(str)) {
            return aVarA.C();
        }
        if ("gneyp".equals(str)) {
            return aVarA.f(false);
        }
        if ("gneypnw".equals(str)) {
            return aVarA.D();
        }
        if ("gneypfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return aVarA.f(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gnktpfs".equals(str)) {
            return aVarA.E();
        }
        if ("gdtlnktpfs".equals(str)) {
            return aVarA.F();
        }
        if ("cknavbl".equals(str)) {
            return Boolean.valueOf(aVarA.G());
        }
        if ("gdntp".equals(str)) {
            return Integer.valueOf(aVarA.H());
        }
        if ("gtmne".equals(str)) {
            return aVarA.I();
        }
        if ("gflv".equals(str)) {
            return aVarA.J();
        }
        if ("gbsbd".equals(str)) {
            return aVarA.K();
        }
        if ("gbfspy".equals(str)) {
            return aVarA.L();
        }
        if ("gbplfo".equals(str)) {
            return aVarA.M();
        }
        if ("giads".equals(str)) {
            return aVarA.N();
        }
        if ("gia".equals(str)) {
            if (!com.mob.commons.b.a(l.a("003fii")) || ab.a().h() == 42) {
                return new ArrayList();
            }
            if (arrayList != null && arrayList.size() == 1) {
                return aVarA.a(((Boolean) arrayList.get(0)).booleanValue(), false);
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("giafce".equals(str)) {
            if (!com.mob.commons.b.a(l.a("003fii")) || ab.a().h() == 42) {
                return new ArrayList();
            }
            if (arrayList != null && arrayList.size() == 2) {
                return aVarA.a(((Boolean) arrayList.get(0)).booleanValue(), ((Boolean) arrayList.get(1)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gal".equals(str)) {
            return (!com.mob.commons.b.a(l.a("003fii")) || ab.a().h() == 42) ? new ArrayList() : aVarA.O();
        }
        if ("gsl".equals(str)) {
            return (!com.mob.commons.b.a(l.a("003fii")) || ab.a().h() == 42) ? new ArrayList() : aVarA.P();
        }
        if ("glctn".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return aVarA.a(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), ((Boolean) arrayList.get(2)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gstmpts".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return aVarA.a((String) arrayList.get(0));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gdvk".equals(str)) {
            return aVarA.Q();
        }
        if ("gdvkfc".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return aVarA.g(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("ipgist".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Boolean.valueOf(aVarA.b((String) arrayList.get(0)));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gscpt".equals(str)) {
            return aVarA.R();
        }
        if ("gsnmd".equals(str)) {
            return aVarA.S();
        }
        if ("gsnmdfp".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return aVarA.c((String) arrayList.get(0));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgnm".equals(str)) {
            return aVarA.T();
        }
        if ("gpnmmt".equals(str)) {
            return aVarA.U();
        }
        if ("gpnmfp".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return aVarA.d((String) arrayList.get(0));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpvsnm".equals(str)) {
            return Integer.valueOf(aVarA.V());
        }
        if ("gpvsme".equals(str)) {
            return aVarA.W();
        }
        if ("cinmnps".equals(str)) {
            return Boolean.valueOf(aVarA.X());
        }
        if ("gcrtpcnm".equals(str)) {
            return aVarA.Y();
        }
        if ("ciafgd".equals(str)) {
            return Boolean.valueOf(aVarA.Z());
        }
        if ("ckpmsi".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Boolean.valueOf(aVarA.e((String) arrayList.get(0)));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gaplcn".equals(str)) {
            return aVarA.aa();
        }
        if ("qritsvc".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return aVarA.a((Intent) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("rsaciy".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return aVarA.b((Intent) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgif".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return aVarA.a(false, 0, (String) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgiffcin".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return aVarA.a(((Boolean) arrayList.get(0)).booleanValue(), 0, (String) arrayList.get(1), ((Integer) arrayList.get(2)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgifstrg".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return aVarA.a(false, ((Integer) arrayList.get(0)).intValue(), (String) arrayList.get(1), ((Integer) arrayList.get(2)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgiffist".equals(str)) {
            if (arrayList != null && arrayList.size() == 4) {
                return aVarA.a(((Boolean) arrayList.get(0)).booleanValue(), ((Integer) arrayList.get(1)).intValue(), (String) arrayList.get(2), ((Integer) arrayList.get(3)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gdvda".equals(str)) {
            return aVarA.ab();
        }
        if ("gdvdtnas".equals(str)) {
            return aVarA.ac();
        }
        if ("galtut".equals(str)) {
            return Long.valueOf(aVarA.ad());
        }
        if ("gcrup".equals(str)) {
            return aVarA.af();
        }
        if ("gcifm".equals(str)) {
            return aVarA.ag();
        }
        if ("godm".equals(str)) {
            String strAh = aVarA.ah();
            if (TextUtils.isEmpty(e)) {
                e = ab.a().b("key_ched_od", (String) null);
            }
            if (TextUtils.isEmpty(strAh) || CSCenter.getInstance().invocationRecord().a()) {
                return TextUtils.isEmpty(e) ? strAh : e;
            }
            if (TextUtils.equals(e, strAh)) {
                return strAh;
            }
            e = strAh;
            ab.a().a("key_ched_od", strAh);
            return strAh;
        }
        if ("godhm".equals(str)) {
            return aVarA.ai();
        }
        if ("galdm".equals(str)) {
            return aVarA.aj();
        }
        if ("gtaif".equals(str)) {
            return aVarA.ak();
        }
        if ("gtaifok".equals(str)) {
            return aVarA.al();
        }
        if ("gtaifprm".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return aVarA.a((String) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gtaifprmfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return aVarA.a(((Boolean) arrayList.get(0)).booleanValue(), (String) arrayList.get(1), ((Integer) arrayList.get(2)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gtbdt".equals(str)) {
            return Long.valueOf(aVarA.am());
        }
        if ("gtscnin".equals(str)) {
            return Double.valueOf(aVarA.an());
        }
        if ("gtscnppi".equals(str)) {
            return Integer.valueOf(aVarA.ao());
        }
        if ("ishmos".equals(str)) {
            return Boolean.valueOf(aVarA.ap());
        }
        if ("gthmosv".equals(str)) {
            return aVarA.aq();
        }
        if ("gthmosdtlv".equals(str)) {
            return aVarA.ar();
        }
        if ("gthmpmst".equals(str)) {
            return Integer.valueOf(aVarA.as());
        }
        if ("gthmepmst".equals(str)) {
            return Integer.valueOf(aVarA.at());
        }
        if ("gtinnerlangmt".equals(str)) {
            return aVarA.au();
        }
        if ("gtgramgendt".equals(str)) {
            return Integer.valueOf(aVarA.av());
        }
        if ("ctedebbing".equals(str)) {
            return Boolean.valueOf(aVarA.aw());
        }
        if ("gtelcmefce".equals(str)) {
            if (arrayList != null && arrayList.size() == 4) {
                return aVarA.a(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), ((Boolean) arrayList.get(2)).booleanValue(), ((Boolean) arrayList.get(3)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gteacifo".equals(str)) {
            return aVarA.ax();
        }
        if ("gtdm".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return aVarA.h(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if (!"gtlstactme".equals(str)) {
            MobLog.getInstance().d("Not found: " + str, new Object[0]);
            return null;
        }
        if (arrayList != null && arrayList.size() == 1) {
            return Long.valueOf(aVarA.f((String) arrayList.get(0)));
        }
        throw new Throwable("array illegal: " + arrayList);
    }

    private static com.mob.tools.b.a a(String str) {
        CountDownLatch countDownLatchD;
        CountDownLatch countDownLatchD2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            MobLog.getInstance().w("WARNING: Call in main: key = " + str);
            b();
        }
        if (!(f13893a.get() == null ? false : f13893a.get().booleanValue())) {
            if (!d.contains(str) && !d.c() && (countDownLatchD2 = d.a(MobSDK.getContext()).d()) != null) {
                try {
                    MobLog.getInstance().d("dhs_ivkr k: " + str + ", cdl: " + countDownLatchD2, new Object[0]);
                    countDownLatchD2.await(3500L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
        } else {
            boolean zBooleanValue = f13894b.get() == null ? false : f13894b.get().booleanValue();
            boolean zBooleanValue2 = f13895c.get() == null ? false : f13895c.get().booleanValue();
            if (zBooleanValue) {
                MobLog.getInstance().d("isGCFThread true", new Object[0]);
            }
            if (!zBooleanValue && !zBooleanValue2 && !d.c() && (countDownLatchD = d.a(MobSDK.getContext()).d()) != null) {
                try {
                    MobLog.getInstance().d("dhs_ivkr_new k: " + str + ", cdl: " + countDownLatchD, new Object[0]);
                    countDownLatchD.await(3500L, TimeUnit.MILLISECONDS);
                } catch (Throwable th2) {
                    MobLog.getInstance().d(th2);
                }
            }
        }
        return a();
    }

    private static com.mob.tools.b.a a() {
        if (d.c()) {
            return c.a(MobSDK.getContext()).e();
        }
        return c.a(MobSDK.getContext()).c();
    }

    private static void b() {
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace != null) {
                String str = "";
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (stackTraceElement != null) {
                        str = str + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + "(" + stackTraceElement.getFileName() + Constants.COLON_SEPARATOR + stackTraceElement.getLineNumber() + ")\n";
                    }
                }
                MobLog.getInstance().d(str, new Object[0]);
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }
}
