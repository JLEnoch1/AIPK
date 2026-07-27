package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.LocaleList;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import defpackage.b90;
import defpackage.di0;
import defpackage.f93;
import defpackage.iq;
import defpackage.m50;
import io.sentry.IConnectionStatusProvider;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.p;
import io.sentry.protocol.Device;
import java.io.File;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class t {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile t h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SentryAndroidOptions f22514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final iq f22515c;
    private final Boolean d;
    private final p.a e;
    private final io.sentry.protocol.e f;
    private final Long g;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22516a;

        static {
            int[] iArr = new int[IConnectionStatusProvider.ConnectionStatus.values().length];
            f22516a = iArr;
            try {
                iArr[IConnectionStatusProvider.ConnectionStatus.DISCONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22516a[IConnectionStatusProvider.ConnectionStatus.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public t(Context context, SentryAndroidOptions sentryAndroidOptions) {
        this.f22513a = context;
        this.f22514b = sentryAndroidOptions;
        iq iqVar = new iq(sentryAndroidOptions.getLogger());
        this.f22515c = iqVar;
        m50.a().c();
        this.f = t();
        this.d = iqVar.f();
        this.e = p.C(context, sentryAndroidOptions.getLogger(), iqVar);
        ActivityManager.MemoryInfo memoryInfoP = p.p(context, sentryAndroidOptions.getLogger());
        if (memoryInfoP != null) {
            this.g = Long.valueOf(memoryInfoP.totalMem);
        } else {
            this.g = null;
        }
    }

    private Intent b() {
        return p.registerReceiver(this.f22513a, this.f22515c, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    public static Float c(Intent intent, SentryOptions sentryOptions) {
        try {
            int intExtra = intent.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra != -1 && intExtra2 != -1) {
                return Float.valueOf((intExtra / intExtra2) * 100.0f);
            }
            return null;
        } catch (Throwable th) {
            sentryOptions.getLogger().b(SentryLevel.ERROR, "Error getting device battery level.", th);
            return null;
        }
    }

    private Float d(Intent intent) {
        try {
            int intExtra = intent.getIntExtra("temperature", -1);
            if (intExtra != -1) {
                return Float.valueOf(intExtra / 10.0f);
            }
            return null;
        } catch (Throwable th) {
            this.f22514b.getLogger().b(SentryLevel.ERROR, "Error getting battery temperature.", th);
            return null;
        }
    }

    private Date e() {
        try {
            return b90.d(System.currentTimeMillis() - SystemClock.elapsedRealtime());
        } catch (IllegalArgumentException e) {
            this.f22514b.getLogger().a(SentryLevel.ERROR, e, "Error getting the device's boot time.", new Object[0]);
            return null;
        }
    }

    private String f() {
        try {
            return w.a(this.f22513a);
        } catch (Throwable th) {
            this.f22514b.getLogger().b(SentryLevel.ERROR, "Error getting installationId.", th);
            return null;
        }
    }

    private File g(File file) {
        File[] externalFilesDirs = this.f22513a.getExternalFilesDirs(null);
        if (externalFilesDirs != null) {
            String absolutePath = file != null ? file.getAbsolutePath() : null;
            for (File file2 : externalFilesDirs) {
                if (file2 != null && (absolutePath == null || absolutePath.isEmpty() || !file2.getAbsolutePath().contains(absolutePath))) {
                    return file2;
                }
            }
        } else {
            this.f22514b.getLogger().c(SentryLevel.INFO, "Not possible to read getExternalFilesDirs", new Object[0]);
        }
        return null;
    }

    private StatFs h(File file) {
        try {
            File fileG = g(file);
            if (fileG != null) {
                return new StatFs(fileG.getPath());
            }
            return null;
        } catch (Throwable unused) {
            this.f22514b.getLogger().c(SentryLevel.INFO, "Not possible to read external files directory", new Object[0]);
            return null;
        }
    }

    public static t i(Context context, SentryAndroidOptions sentryAndroidOptions) {
        if (h == null) {
            synchronized (t.class) {
                if (h == null) {
                    h = new t(p.h(context), sentryAndroidOptions);
                }
            }
        }
        return h;
    }

    private Device.DeviceOrientation k() {
        Device.DeviceOrientation deviceOrientationA;
        Throwable th;
        try {
            deviceOrientationA = di0.a(this.f22513a.getResources().getConfiguration().orientation);
            if (deviceOrientationA == null) {
                try {
                    this.f22514b.getLogger().c(SentryLevel.INFO, "No device orientation available (ORIENTATION_SQUARE|ORIENTATION_UNDEFINED)", new Object[0]);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    this.f22514b.getLogger().b(SentryLevel.ERROR, "Error getting device orientation.", th);
                    return deviceOrientationA;
                }
            }
        } catch (Throwable th3) {
            deviceOrientationA = null;
            th = th3;
        }
        return deviceOrientationA;
    }

    private TimeZone m() {
        if (this.f22515c.d() >= 24) {
            LocaleList locales = this.f22513a.getResources().getConfiguration().getLocales();
            if (!locales.isEmpty()) {
                return Calendar.getInstance(locales.get(0)).getTimeZone();
            }
        }
        return Calendar.getInstance().getTimeZone();
    }

    private Long n(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f22514b.getLogger().b(SentryLevel.ERROR, "Error getting total external storage amount.", th);
            return null;
        }
    }

    private Long o(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f22514b.getLogger().b(SentryLevel.ERROR, "Error getting total internal storage amount.", th);
            return null;
        }
    }

    private Long q(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f22514b.getLogger().b(SentryLevel.ERROR, "Error getting unused external storage amount.", th);
            return null;
        }
    }

    private Long r(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f22514b.getLogger().b(SentryLevel.ERROR, "Error getting unused internal storage amount.", th);
            return null;
        }
    }

    public static Boolean s(Intent intent, SentryOptions sentryOptions) {
        try {
            int intExtra = intent.getIntExtra("plugged", -1);
            boolean z = true;
            if (intExtra != 1 && intExtra != 2) {
                z = false;
            }
            return Boolean.valueOf(z);
        } catch (Throwable th) {
            sentryOptions.getLogger().b(SentryLevel.ERROR, "Error getting device charging state.", th);
            return null;
        }
    }

    private io.sentry.protocol.e t() {
        io.sentry.protocol.e eVar = new io.sentry.protocol.e();
        eVar.j(AnalyticsConstants.SDK_TYPE);
        eVar.m(Build.VERSION.RELEASE);
        eVar.h(Build.DISPLAY);
        String strO = p.o(this.f22514b.getLogger());
        if (strO != null) {
            eVar.i(strO);
        }
        if (this.f22514b.isEnableRootCheck()) {
            eVar.k(Boolean.valueOf(new f93(this.f22513a, this.f22515c, this.f22514b.getLogger()).e()));
        }
        return eVar;
    }

    private void u(Device device, boolean z) {
        Intent intentB = b();
        if (intentB != null) {
            device.N(c(intentB, this.f22514b));
            device.R(s(intentB, this.f22514b));
            device.O(d(intentB));
        }
        int i = a.f22516a[this.f22514b.getConnectionStatusProvider().b().ordinal()];
        device.h0(i != 1 ? i != 2 ? null : Boolean.TRUE : Boolean.FALSE);
        ActivityManager.MemoryInfo memoryInfoP = p.p(this.f22513a, this.f22514b.getLogger());
        if (memoryInfoP != null && z) {
            device.W(Long.valueOf(memoryInfoP.availMem));
            device.b0(Boolean.valueOf(memoryInfoP.lowMemory));
        }
        File externalFilesDir = this.f22513a.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            StatFs statFs = new StatFs(externalFilesDir.getPath());
            device.q0(o(statFs));
            device.X(r(statFs));
        }
        StatFs statFsH = h(externalFilesDir);
        if (statFsH != null) {
            device.U(n(statFsH));
            device.T(q(statFsH));
        }
        if (device.I() == null) {
            device.S(this.f22514b.getConnectionStatusProvider().a());
        }
    }

    public Device a(boolean z, boolean z2) {
        Device device = new Device();
        if (this.f22514b.isSendDefaultPii()) {
            device.g0(p.l(this.f22513a));
        }
        device.c0(Build.MANUFACTURER);
        device.Q(Build.BRAND);
        device.V(p.n(this.f22514b.getLogger()));
        device.e0(Build.MODEL);
        device.f0(Build.ID);
        device.M(p.k(this.f22515c));
        device.i0(k());
        Boolean bool = this.d;
        if (bool != null) {
            device.p0(bool);
        }
        DisplayMetrics displayMetricsM = p.m(this.f22513a, this.f22514b.getLogger());
        if (displayMetricsM != null) {
            device.o0(Integer.valueOf(displayMetricsM.widthPixels));
            device.n0(Integer.valueOf(displayMetricsM.heightPixels));
            device.l0(Float.valueOf(displayMetricsM.density));
            device.m0(Integer.valueOf(displayMetricsM.densityDpi));
        }
        device.P(e());
        device.r0(m());
        if (device.J() == null) {
            device.Y(f());
        }
        Locale locale = Locale.getDefault();
        if (device.K() == null) {
            device.Z(locale.getLanguage());
        }
        if (device.L() == null) {
            device.a0(locale.toString());
        }
        List<Integer> listC = m50.a().c();
        if (!listC.isEmpty()) {
            device.k0(Double.valueOf(((Integer) Collections.max(listC)).doubleValue()));
            device.j0(Integer.valueOf(listC.size()));
        }
        device.d0(this.g);
        if (z && this.f22514b.isCollectAdditionalContext()) {
            u(device, z2);
        }
        return device;
    }

    public io.sentry.protocol.e j() {
        return this.f;
    }

    public p.a l() {
        return this.e;
    }

    public Long p() {
        return this.g;
    }
}
