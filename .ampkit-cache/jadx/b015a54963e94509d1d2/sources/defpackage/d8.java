package defpackage;

import defpackage.od1;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.UncaughtExceptionHandlerIntegration;
import io.sentry.android.core.AnrV2Integration;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.performance.AppStartMetrics;
import java.io.File;
import java.io.FileOutputStream;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class d8 extends ap0 {
    private final af1 h;

    public d8(SentryAndroidOptions sentryAndroidOptions) {
        this(sentryAndroidOptions, z7.b());
    }

    public static boolean R(SentryOptions sentryOptions) {
        String outboxPath = sentryOptions.getOutboxPath();
        if (outboxPath == null) {
            sentryOptions.getLogger().c(SentryLevel.DEBUG, "Outbox path is null, the startup crash marker file does not exist", new Object[0]);
            return false;
        }
        File file = new File(outboxPath, "startup_crash");
        try {
            boolean zExists = file.exists();
            if (zExists && !file.delete()) {
                sentryOptions.getLogger().c(SentryLevel.ERROR, "Failed to delete the startup crash marker file. %s.", file.getAbsolutePath());
            }
            return zExists;
        } catch (Throwable th) {
            sentryOptions.getLogger().b(SentryLevel.ERROR, "Error reading/deleting the startup crash marker file on the disk", th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(SentryAndroidOptions sentryAndroidOptions, AnrV2Integration.b bVar) {
        Long lE = bVar.e();
        sentryAndroidOptions.getLogger().c(SentryLevel.DEBUG, "Writing last reported ANR marker with timestamp %d", lE);
        V(lE);
    }

    public static Long U(SentryOptions sentryOptions) {
        File file = new File((String) tl2.c(sentryOptions.getCacheDirPath(), "Cache dir path should be set for getting ANRs reported"), "last_anr_report");
        try {
        } catch (Throwable th) {
            sentryOptions.getLogger().b(SentryLevel.ERROR, "Error reading last ANR marker", th);
        }
        if (!file.exists() || !file.canRead()) {
            sentryOptions.getLogger().c(SentryLevel.DEBUG, "Last ANR marker does not exist. %s.", file.getAbsolutePath());
            return null;
        }
        String strC = mw0.c(file);
        if (strC.equals("null")) {
            return null;
        }
        return Long.valueOf(Long.parseLong(strC.trim()));
    }

    private void V(Long l) {
        String cacheDirPath = this.f22843a.getCacheDirPath();
        if (cacheDirPath == null) {
            this.f22843a.getLogger().c(SentryLevel.DEBUG, "Cache dir path is null, the ANR marker will not be written", new Object[0]);
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(cacheDirPath, "last_anr_report"));
            try {
                fileOutputStream.write(String.valueOf(l).getBytes(e));
                fileOutputStream.flush();
                fileOutputStream.close();
            } finally {
            }
        } catch (Throwable th) {
            this.f22843a.getLogger().b(SentryLevel.ERROR, "Error writing the ANR marker to the disk", th);
        }
    }

    private void W() {
        String outboxPath = this.f22843a.getOutboxPath();
        if (outboxPath == null) {
            this.f22843a.getLogger().c(SentryLevel.DEBUG, "Outbox path is null, the startup crash marker file will not be written", new Object[0]);
            return;
        }
        try {
            new File(outboxPath, "startup_crash").createNewFile();
        } catch (Throwable th) {
            this.f22843a.getLogger().b(SentryLevel.ERROR, "Error writing the startup crash marker file to the disk", th);
        }
    }

    @Override // defpackage.ap0, defpackage.ef1
    public void r(if3 if3Var, jd1 jd1Var) {
        super.r(if3Var, jd1Var);
        final SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f22843a;
        qx3 qx3VarQ = AppStartMetrics.p().q();
        if (od1.h(jd1Var, UncaughtExceptionHandlerIntegration.a.class) && qx3VarQ.n()) {
            long jA = this.h.a() - qx3VarQ.k();
            if (jA <= sentryAndroidOptions.getStartupCrashDurationThresholdMillis()) {
                sentryAndroidOptions.getLogger().c(SentryLevel.DEBUG, "Startup Crash detected %d milliseconds after SDK init. Writing a startup crash marker file to disk.", Long.valueOf(jA));
                W();
            }
        }
        od1.o(jd1Var, AnrV2Integration.b.class, new od1.a() { // from class: c8
            @Override // od1.a
            public final void accept(Object obj) {
                this.f2427a.T(sentryAndroidOptions, (AnrV2Integration.b) obj);
            }
        });
    }

    d8(SentryAndroidOptions sentryAndroidOptions, af1 af1Var) {
        super(sentryAndroidOptions, (String) tl2.c(sentryAndroidOptions.getCacheDirPath(), "cacheDirPath must not be null"), sentryAndroidOptions.getMaxCacheItems());
        this.h = af1Var;
    }
}
