package com.mob.commons.b;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static h f13335a;

    /* JADX INFO: renamed from: com.mob.commons.b.e$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13338a;

        static {
            int[] iArr = new int[a.values().length];
            f13338a = iArr;
            try {
                iArr[a.XIAOMI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13338a[a.REDMI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13338a[a.MEITU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13338a[a.BLACKSHARK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13338a[a.VIVO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13338a[a.HUA_WEI.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13338a[a.HORNOR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13338a[a.OPPO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13338a[a.REALME.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13338a[a.ONEPLUS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13338a[a.MOTO.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13338a[a.ZUK.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13338a[a.LENOVO.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13338a[a.ASUS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13338a[a.SAMSUNG.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f13338a[a.MEIZU.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f13338a[a.MBLU.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f13338a[a.ALPS.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f13338a[a.NUBIA.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f13338a[a.ZTE.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f13338a[a.FERRMEOS.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f13338a[a.SSUI.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f13338a[a.COOLPAD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f13338a[a.QIKU.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f13338a[a.COOSEA.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
        }
    }

    public static synchronized void a(Context context) {
        if (f13335a != null) {
            return;
        }
        a aVarA = a(context, Build.MANUFACTURER, Build.BRAND);
        if (aVarA == a.UNSUPPORT) {
            return;
        }
        switch (AnonymousClass2.f13338a[aVarA.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                f13335a = new q(context);
                break;
            case 5:
                f13335a = new p(context);
                break;
            case 6:
                f13335a = new g(context);
                break;
            case 7:
                f13335a = new f(context);
                break;
            case 8:
            case 9:
                f13335a = new m(context);
                break;
            case 10:
                f13335a = new l(context);
                break;
            case 11:
            case 12:
            case 13:
                f13335a = new j(context);
                break;
            case 14:
                f13335a = new com.mob.commons.b.a(context);
                break;
            case 15:
                f13335a = new o(context);
                break;
            case 16:
            case 17:
            case 18:
                f13335a = new i(context);
                break;
            case 19:
                f13335a = new k(context);
                break;
            case 20:
            case 21:
            case 22:
                f13335a = new r(context);
                break;
            case 23:
                f13335a = new b(context);
                break;
            case 24:
                f13335a = new n(context);
                break;
            case 25:
                f13335a = new c(context);
                break;
        }
    }

    public static String b(Context context) {
        a(context);
        h hVar = f13335a;
        if (hVar == null) {
            return null;
        }
        if (hVar instanceof f) {
            String strD = hVar.d();
            if (!TextUtils.isEmpty(strD) && !Pattern.compile("^[0fF\\-]+").matcher(strD).matches()) {
                return strD;
            }
            f13335a = new g(context);
        } else if (hVar instanceof l) {
            String strD2 = hVar.d();
            if (!TextUtils.isEmpty(strD2) && !Pattern.compile("^[0fF\\-]+").matcher(strD2).matches()) {
                return strD2;
            }
            f13335a = new m(context);
        }
        return f13335a.d();
    }

    private static boolean c(Context context) {
        try {
            final Object[] objArr = new Object[1];
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            DH.requester(context).getMpfo(com.mob.commons.l.a("027eMfmfhfnJe0fmfmPilfHfefnfe$h.fffk ehXfkfehkfiMllNfmflXk"), 0).request(new DH.DHResponder() { // from class: com.mob.commons.b.e.1
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                    objArr[0] = dHResponse.getMpfo(new int[0]);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(3L, TimeUnit.SECONDS);
            return objArr[0] != null;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return false;
        }
    }

    enum a {
        UNSUPPORT(-1, com.mob.commons.l.a("009@fi[g'hkfiJll.fmflPk")),
        HUA_WEI(0, com.mob.commons.l.a("006'hmgmhfihikgg"), com.mob.commons.l.a("021Aflfmfnhhfifk4iYfefnff,h!flhkfkfm4gKfnIhAfhfifk")),
        XIAOMI(1, com.mob.commons.l.a("0064iifkNf4fmfhfk"), com.mob.commons.l.a("023_flfmfnfhfkfifkfnfifkfnffRh6flhkfkfmJg?fnXgf?fhYh")),
        VIVO(2, com.mob.commons.l.a("004Rfffkfffm"), com.mob.commons.l.a("0184flfmfnfffkfffmfnfmhkfnffGh%flhkfkfm:g")),
        OPPO(3, com.mob.commons.l.a("0042fmZll0fm"), com.mob.commons.l.a("024Jflfmfnhhfifk_iAfefnffPhHflhkfkfmEg<fnfmVll.fmflfmfh")),
        MOTO(4, com.mob.commons.l.a("008'fhfm<kDfmflfm'if")),
        LENOVO(5, com.mob.commons.l.a("006ihgTfmfffm")),
        ASUS(6, com.mob.commons.l.a("004f'hkfihk")),
        SAMSUNG(7, com.mob.commons.l.a("007@hkJf<fhhkfiDgJgl")),
        MEIZU(8, com.mob.commons.l.a("005CfhWh7fkiffi")),
        ALPS(9, com.mob.commons.l.a("004fil_hk")),
        NUBIA(10, com.mob.commons.l.a("005g>fihhfkWf")),
        ONEPLUS(11, com.mob.commons.l.a("007TfmRghliJfihk")),
        BLACKSHARK(12, com.mob.commons.l.a("010=hhKifeIgjhkFjf_flgj")),
        ZTE(13, com.mob.commons.l.a("003@ifLkh")),
        FERRMEOS(14, com.mob.commons.l.a("0087ghflUhh>fh1hPfmhk")),
        SSUI(15, com.mob.commons.l.a("004Nhkhkfifk")),
        HORNOR(16, "HONOR"),
        REALME(17, "REALME"),
        REDMI(18, "REDMI"),
        MEITU(19, "MEITU"),
        ZUK(20, "ZUK"),
        MBLU(21, "MBLU"),
        COOLPAD(22, "COOLPAD"),
        COOSEA(23, "COOSEA"),
        QIKU(24, "360OS", com.mob.commons.l.a("018DflfmfnhhfifkZi*fefnfifkffQhFflhkfkfmQg"));

        private final int A;
        private String B;
        private String C;

        a(int i, String str) {
            this.A = i;
            this.B = str;
        }

        a(int i, String str, String str2) {
            this.A = i;
            this.B = str;
            this.C = str2;
        }
    }

    private static boolean c() {
        return "PRIZE".equalsIgnoreCase(DH.SyncMtd.getSystemProperties("ro.odm.manufacturer"));
    }

    private static boolean b() {
        String systemProperties = DH.SyncMtd.getSystemProperties(com.mob.commons.l.a("015.flfmfnhkhkfifkfn_l3flfmfefi9ek"));
        return (TextUtils.isEmpty(systemProperties) || systemProperties.equalsIgnoreCase(com.mob.commons.l.a("007GfiGg+gjIgJfmhi,g"))) ? false : true;
    }

    public static a a(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            for (a aVar : a.values()) {
                if (aVar.B.equalsIgnoreCase(str) || aVar.B.equalsIgnoreCase(str2) || !(TextUtils.isEmpty(aVar.C) || TextUtils.isEmpty(DH.SyncMtd.getSystemProperties(aVar.C)))) {
                    return aVar;
                }
            }
        }
        if (!a() && !b()) {
            if (c(context)) {
                return a.COOLPAD;
            }
            if (c()) {
                return a.COOSEA;
            }
            return a.UNSUPPORT;
        }
        return a.ZTE;
    }

    private static boolean a() {
        String systemProperties = DH.SyncMtd.getSystemProperties(com.mob.commons.l.a("021OflfmfnhhfifkVi>fefnghflThhTfh hTfnCif$hhAhi"));
        return !TextUtils.isEmpty(systemProperties) && systemProperties.equalsIgnoreCase(com.mob.commons.l.a("008Sieilikikjeikijgn"));
    }
}
