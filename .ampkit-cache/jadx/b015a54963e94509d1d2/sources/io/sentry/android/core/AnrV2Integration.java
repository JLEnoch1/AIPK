package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import defpackage.af1;
import defpackage.ap0;
import defpackage.b90;
import defpackage.d8;
import defpackage.ef1;
import defpackage.gm1;
import defpackage.hh3;
import defpackage.hm1;
import defpackage.jd1;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.mg3;
import defpackage.n60;
import defpackage.np;
import defpackage.od1;
import defpackage.ow3;
import defpackage.rj;
import defpackage.tl2;
import defpackage.tu1;
import defpackage.y72;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.g1;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"NewApi"})
public class AnrV2Integration implements gm1, Closeable {
    static final long d = TimeUnit.DAYS.toMillis(91);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final af1 f22386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SentryAndroidOptions f22387c;

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f22391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final lf1 f22392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SentryAndroidOptions f22393c;
        private final long d;

        a(Context context, lf1 lf1Var, SentryAndroidOptions sentryAndroidOptions, af1 af1Var) {
            this.f22391a = context;
            this.f22392b = lf1Var;
            this.f22393c = sentryAndroidOptions;
            this.d = af1Var.a() - AnrV2Integration.d;
        }

        private byte[] a(InputStream inputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr, 0, 1024);
                    if (i == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        private ParseResult b(ApplicationExitInfo applicationExitInfo, boolean z) {
            try {
                InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
                try {
                    if (traceInputStream == null) {
                        ParseResult parseResult = new ParseResult(ParseResult.Type.NO_DUMP);
                        if (traceInputStream != null) {
                            traceInputStream.close();
                        }
                        return parseResult;
                    }
                    byte[] bArrA = a(traceInputStream);
                    traceInputStream.close();
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArrA)));
                        try {
                            List<hh3> listF = new ow3(this.f22393c, z).f(tu1.c(bufferedReader));
                            if (listF.isEmpty()) {
                                ParseResult parseResult2 = new ParseResult(ParseResult.Type.NO_DUMP);
                                bufferedReader.close();
                                return parseResult2;
                            }
                            ParseResult parseResult3 = new ParseResult(ParseResult.Type.DUMP, bArrA, listF);
                            bufferedReader.close();
                            return parseResult3;
                        } finally {
                        }
                    } catch (Throwable th) {
                        this.f22393c.getLogger().b(SentryLevel.WARNING, "Failed to parse ANR thread dump", th);
                        return new ParseResult(ParseResult.Type.ERROR, bArrA);
                    }
                } finally {
                }
            } catch (Throwable th2) {
                this.f22393c.getLogger().b(SentryLevel.WARNING, "Failed to read ANR thread dump", th2);
                return new ParseResult(ParseResult.Type.NO_DUMP);
            }
        }

        private void c(ApplicationExitInfo applicationExitInfo, boolean z) {
            byte[] bArr;
            long timestamp = applicationExitInfo.getTimestamp();
            boolean z2 = applicationExitInfo.getImportance() != 100;
            ParseResult parseResultB = b(applicationExitInfo, z2);
            if (parseResultB.f22388a == ParseResult.Type.NO_DUMP) {
                this.f22393c.getLogger().c(SentryLevel.WARNING, "Not reporting ANR event as there was no thread dump for the ANR %s", applicationExitInfo.toString());
                return;
            }
            b bVar = new b(this.f22393c.getFlushTimeoutMillis(), this.f22393c.getLogger(), timestamp, z, z2);
            jd1 jd1VarE = od1.e(bVar);
            g1 g1Var = new g1();
            ParseResult.Type type = parseResultB.f22388a;
            if (type == ParseResult.Type.ERROR) {
                y72 y72Var = new y72();
                y72Var.d("Sentry Android SDK failed to parse system thread dump for this ANR. We recommend enabling [SentryOptions.isAttachAnrThreadDump] option to attach the thread dump as plain text and report this issue on GitHub.");
                g1Var.C0(y72Var);
            } else if (type == ParseResult.Type.DUMP) {
                g1Var.E0(parseResultB.f22390c);
            }
            g1Var.B0(SentryLevel.FATAL);
            g1Var.F0(b90.d(timestamp));
            if (this.f22393c.isAttachAnrThreadDump() && (bArr = parseResultB.f22389b) != null) {
                jd1VarE.n(io.sentry.a.b(bArr));
            }
            if (this.f22392b.B(g1Var, jd1VarE).equals(mg3.f24224b) || bVar.g()) {
                return;
            }
            this.f22393c.getLogger().c(SentryLevel.WARNING, "Timed out waiting to flush ANR event to disk. Event: %s", g1Var.G());
        }

        private void d(List<ApplicationExitInfo> list, Long l) {
            Collections.reverse(list);
            for (ApplicationExitInfo applicationExitInfo : list) {
                if (applicationExitInfo.getReason() == 6) {
                    if (applicationExitInfo.getTimestamp() < this.d) {
                        this.f22393c.getLogger().c(SentryLevel.DEBUG, "ANR happened too long ago %s.", applicationExitInfo);
                    } else if (l == null || applicationExitInfo.getTimestamp() > l.longValue()) {
                        c(applicationExitInfo, false);
                    } else {
                        this.f22393c.getLogger().c(SentryLevel.DEBUG, "ANR has already been reported %s.", applicationExitInfo);
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        @SuppressLint({"NewApi"})
        public void run() {
            ApplicationExitInfo applicationExitInfo = null;
            List historicalProcessExitReasons = ((ActivityManager) this.f22391a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
            if (historicalProcessExitReasons.size() == 0) {
                this.f22393c.getLogger().c(SentryLevel.DEBUG, "No records in historical exit reasons.", new Object[0]);
                return;
            }
            ef1 envelopeDiskCache = this.f22393c.getEnvelopeDiskCache();
            if ((envelopeDiskCache instanceof ap0) && this.f22393c.isEnableAutoSessionTracking()) {
                ap0 ap0Var = (ap0) envelopeDiskCache;
                if (!ap0Var.M()) {
                    this.f22393c.getLogger().c(SentryLevel.WARNING, "Timed out waiting to flush previous session to its own file.", new Object[0]);
                    ap0Var.A();
                }
            }
            ArrayList arrayList = new ArrayList(historicalProcessExitReasons);
            Long lU = d8.U(this.f22393c);
            Iterator<ApplicationExitInfo> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ApplicationExitInfo next = it.next();
                if (next.getReason() == 6) {
                    arrayList.remove(next);
                    applicationExitInfo = next;
                    break;
                }
            }
            if (applicationExitInfo == null) {
                this.f22393c.getLogger().c(SentryLevel.DEBUG, "No ANRs have been found in the historical exit reasons list.", new Object[0]);
                return;
            }
            if (applicationExitInfo.getTimestamp() < this.d) {
                this.f22393c.getLogger().c(SentryLevel.DEBUG, "Latest ANR happened too long ago, returning early.", new Object[0]);
                return;
            }
            if (lU != null && applicationExitInfo.getTimestamp() <= lU.longValue()) {
                this.f22393c.getLogger().c(SentryLevel.DEBUG, "Latest ANR has already been reported, returning early.", new Object[0]);
                return;
            }
            if (this.f22393c.isReportHistoricalAnrs()) {
                d(arrayList, lU);
            }
            c(applicationExitInfo, true);
        }
    }

    @ApiStatus.Internal
    public static final class b extends np implements rj, defpackage.o {
        private final long d;
        private final boolean e;
        private final boolean f;

        public b(long j, mf1 mf1Var, long j2, boolean z, boolean z2) {
            super(j, mf1Var);
            this.d = j2;
            this.e = z;
            this.f = z2;
        }

        @Override // defpackage.rj
        public boolean a() {
            return this.e;
        }

        @Override // defpackage.ti0
        public boolean b(mg3 mg3Var) {
            return true;
        }

        @Override // defpackage.ti0
        public void c(mg3 mg3Var) {
        }

        @Override // defpackage.o
        public Long e() {
            return Long.valueOf(this.d);
        }

        @Override // defpackage.o
        public boolean f() {
            return false;
        }

        @Override // defpackage.o
        public String h() {
            return this.f ? "anr_background" : "anr_foreground";
        }
    }

    public AnrV2Integration(Context context) {
        this(context, n60.b());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        SentryAndroidOptions sentryAndroidOptions = this.f22387c;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().c(SentryLevel.DEBUG, "AnrV2Integration removed.", new Object[0]);
        }
    }

    @Override // defpackage.gm1
    @SuppressLint({"NewApi"})
    public void m(lf1 lf1Var, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) tl2.c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f22387c = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().c(SentryLevel.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(this.f22387c.isAnrEnabled()));
        if (this.f22387c.getCacheDirPath() == null) {
            this.f22387c.getLogger().c(SentryLevel.INFO, "Cache dir is not set, unable to process ANRs", new Object[0]);
            return;
        }
        if (this.f22387c.isAnrEnabled()) {
            try {
                sentryOptions.getExecutorService().submit(new a(this.f22385a, lf1Var, this.f22387c, this.f22386b));
            } catch (Throwable th) {
                sentryOptions.getLogger().b(SentryLevel.DEBUG, "Failed to start AnrProcessor.", th);
            }
            sentryOptions.getLogger().c(SentryLevel.DEBUG, "AnrV2Integration installed.", new Object[0]);
            hm1.a("AnrV2");
        }
    }

    AnrV2Integration(Context context, af1 af1Var) {
        this.f22385a = p.h(context);
        this.f22386b = af1Var;
    }

    static final class ParseResult {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Type f22388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final byte[] f22389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final List<hh3> f22390c;

        enum Type {
            DUMP,
            NO_DUMP,
            ERROR
        }

        ParseResult(Type type) {
            this.f22388a = type;
            this.f22389b = null;
            this.f22390c = null;
        }

        ParseResult(Type type, byte[] bArr) {
            this.f22388a = type;
            this.f22389b = bArr;
            this.f22390c = null;
        }

        ParseResult(Type type, byte[] bArr, List<hh3> list) {
            this.f22388a = type;
            this.f22389b = bArr;
            this.f22390c = list;
        }
    }
}
