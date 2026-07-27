package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import io.sentry.SentryLevel;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class f93 {
    private static final Charset g = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final iq f20736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mf1 f20737c;
    private final String[] d;
    private final String[] e;
    private final Runtime f;

    public f93(Context context, iq iqVar, mf1 mf1Var) {
        this(context, iqVar, mf1Var, new String[]{"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su", "/su/bin", "/system/xbin/daemonsu"}, new String[]{"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "com.koushikdutta.superuser", "com.thirdparty.superuser", "eu.chainfire.supersu", "com.noshufou.android.su"}, Runtime.getRuntime());
    }

    private boolean a() {
        for (String str : this.d) {
            try {
            } catch (RuntimeException e) {
                this.f20737c.a(SentryLevel.ERROR, e, "Error when trying to check if root file %s exists.", str);
            }
            if (new File(str).exists()) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"NewApi"})
    private boolean b(mf1 mf1Var) {
        iq iqVar = new iq(mf1Var);
        PackageManager packageManager = this.f20735a.getPackageManager();
        if (packageManager != null) {
            for (String str : this.e) {
                try {
                    if (iqVar.d() >= 33) {
                        packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L));
                        return true;
                    }
                    packageManager.getPackageInfo(str, 0);
                    return true;
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean c() {
        Process process = null;
        try {
            try {
                Process processExec = this.f.exec(new String[]{"/system/xbin/which", "su"});
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream(), g));
                try {
                    boolean z = bufferedReader.readLine() != null;
                    bufferedReader.close();
                    processExec.destroy();
                    return z;
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } finally {
                if (0 != 0) {
                    process.destroy();
                }
            }
        } catch (IOException unused) {
            this.f20737c.c(SentryLevel.DEBUG, "SU isn't found on this Device.", new Object[0]);
            if (0 != 0) {
            }
            return false;
        } catch (Throwable th3) {
            this.f20737c.b(SentryLevel.DEBUG, "Error when trying to check if SU exists.", th3);
            return false;
        }
    }

    private boolean d() {
        String strA = this.f20736b.a();
        return strA != null && strA.contains("test-keys");
    }

    public boolean e() {
        return d() || a() || c() || b(this.f20737c);
    }

    f93(Context context, iq iqVar, mf1 mf1Var, String[] strArr, String[] strArr2, Runtime runtime) {
        this.f20735a = (Context) tl2.c(context, "The application context is required.");
        this.f20736b = (iq) tl2.c(iqVar, "The BuildInfoProvider is required.");
        this.f20737c = (mf1) tl2.c(mf1Var, "The Logger is required.");
        this.d = (String[]) tl2.c(strArr, "The root Files are required.");
        this.e = (String[]) tl2.c(strArr2, "The root packages are required.");
        this.f = (Runtime) tl2.c(runtime, "The Runtime is required.");
    }
}
