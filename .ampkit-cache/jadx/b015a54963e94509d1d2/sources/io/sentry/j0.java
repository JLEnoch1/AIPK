package io.sentry;

import defpackage.af2;
import defpackage.ap0;
import defpackage.bo1;
import defpackage.cf2;
import defpackage.gg1;
import defpackage.gm1;
import defpackage.i90;
import defpackage.jd1;
import defpackage.k10;
import defpackage.lf1;
import defpackage.lg1;
import defpackage.mf1;
import defpackage.mg3;
import defpackage.mw0;
import defpackage.ob3;
import defpackage.oy3;
import defpackage.pe1;
import defpackage.qw2;
import defpackage.qz3;
import defpackage.ro2;
import defpackage.sf1;
import defpackage.sf3;
import defpackage.te2;
import defpackage.tj;
import defpackage.uz3;
import defpackage.ve2;
import defpackage.x02;
import defpackage.xc3;
import defpackage.xe2;
import defpackage.xf1;
import defpackage.y02;
import defpackage.y44;
import defpackage.y73;
import defpackage.z13;
import defpackage.z73;
import defpackage.ze2;
import defpackage.zr3;
import io.sentry.j0;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<lf1> f22678a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile lf1 f22679b = xe2.f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f22680c = false;
    private static final Charset d = Charset.forName("UTF-8");
    private static final long e = System.currentTimeMillis();

    public interface a<T extends SentryOptions> {
        void a(T t);
    }

    public static void A(String str) {
        o().a(str);
    }

    public static void B(String str) {
        o().b(str);
    }

    private static oy3 C(SentryOptions sentryOptions) {
        qz3 qz3Var = new qz3("app.launch", "profile");
        qz3Var.w(true);
        return new u1(sentryOptions).b(new ob3(qz3Var, null));
    }

    public static void D(String str, String str2) {
        o().d(str, str2);
    }

    public static void E(String str, String str2) {
        o().c(str, str2);
    }

    public static void F(y44 y44Var) {
        o().e(y44Var);
    }

    public static void G() {
        o().v();
    }

    public static lg1 H(qz3 qz3Var, uz3 uz3Var) {
        return o().y(qz3Var, uz3Var);
    }

    public static void e(c cVar) {
        o().r(cVar);
    }

    public static void f(c cVar, jd1 jd1Var) {
        o().t(cVar, jd1Var);
    }

    private static <T extends SentryOptions> void g(a<T> aVar, T t) {
        try {
            aVar.a(t);
        } catch (Throwable th) {
            t.getLogger().b(SentryLevel.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th);
        }
    }

    public static mg3 h(g1 g1Var, jd1 jd1Var) {
        return o().B(g1Var, jd1Var);
    }

    public static void i() {
        o().p();
    }

    public static synchronized void j() {
        lf1 lf1VarO = o();
        f22679b = xe2.f();
        f22678a.remove();
        lf1VarO.l(false);
    }

    public static void k(xc3 xc3Var) {
        o().x(xc3Var);
    }

    public static void l() {
        o().s();
    }

    private static void m(SentryOptions sentryOptions, lf1 lf1Var) {
        try {
            sentryOptions.getExecutorService().submit(new z(sentryOptions, lf1Var));
        } catch (Throwable th) {
            sentryOptions.getLogger().b(SentryLevel.DEBUG, "Failed to finalize previous session.", th);
        }
    }

    public static void n(long j) {
        o().o(j);
    }

    @ApiStatus.Internal
    public static lf1 o() {
        if (f22680c) {
            return f22679b;
        }
        ThreadLocal<lf1> threadLocal = f22678a;
        lf1 lf1Var = threadLocal.get();
        if (lf1Var != null && !(lf1Var instanceof xe2)) {
            return lf1Var;
        }
        lf1 lf1VarMo786clone = f22679b.clone();
        threadLocal.set(lf1VarMo786clone);
        return lf1VarMo786clone;
    }

    private static void p(final SentryOptions sentryOptions, gg1 gg1Var) {
        try {
            gg1Var.submit(new Runnable() { // from class: we3
                @Override // java.lang.Runnable
                public final void run() {
                    j0.v(sentryOptions);
                }
            });
        } catch (Throwable th) {
            sentryOptions.getLogger().b(SentryLevel.ERROR, "Failed to call the executor. App start profiling config will not be changed. Did you call Sentry.close()?", th);
        }
    }

    public static <T extends SentryOptions> void q(ro2<T> ro2Var, a<T> aVar, boolean z) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        T tB = ro2Var.b();
        g(aVar, tB);
        r(tB, z);
    }

    private static synchronized void r(final SentryOptions sentryOptions, boolean z) {
        if (t()) {
            sentryOptions.getLogger().c(SentryLevel.WARNING, "Sentry has been already initialized. Previous configuration will be overwritten.", new Object[0]);
        }
        if (s(sentryOptions)) {
            try {
                sentryOptions.getExecutorService().submit(new Runnable() { // from class: ve3
                    @Override // java.lang.Runnable
                    public final void run() {
                        sentryOptions.loadLazyFields();
                    }
                });
            } catch (RejectedExecutionException e2) {
                sentryOptions.getLogger().b(SentryLevel.DEBUG, "Failed to call the executor. Lazy fields will not be loaded. Did you call Sentry.close()?", e2);
            }
            sentryOptions.getLogger().c(SentryLevel.INFO, "GlobalHubMode: '%s'", String.valueOf(z));
            f22680c = z;
            lf1 lf1VarO = o();
            f22679b = new n(sentryOptions);
            f22678a.set(f22679b);
            lf1VarO.l(true);
            if (sentryOptions.getExecutorService().isClosed()) {
                sentryOptions.setExecutorService(new sf3());
            }
            Iterator<gm1> it = sentryOptions.getIntegrations().iterator();
            while (it.hasNext()) {
                it.next().m(pe1.g(), sentryOptions);
            }
            z(sentryOptions);
            m(sentryOptions, pe1.g());
            p(sentryOptions, sentryOptions.getExecutorService());
        }
    }

    private static boolean s(SentryOptions sentryOptions) {
        if (sentryOptions.isEnableExternalConfiguration()) {
            sentryOptions.merge(j.g(z13.a(), sentryOptions.getLogger()));
        }
        String dsn = sentryOptions.getDsn();
        if (!sentryOptions.isEnabled() || (dsn != null && dsn.isEmpty())) {
            j();
            return false;
        }
        if (dsn == null) {
            throw new IllegalArgumentException("DSN is required. Use empty string or set enabled to false in SentryOptions to disable SDK.");
        }
        sentryOptions.retrieveParsedDsn();
        mf1 logger = sentryOptions.getLogger();
        if (sentryOptions.isDebug() && (logger instanceof ze2)) {
            sentryOptions.setLogger(new zr3());
            logger = sentryOptions.getLogger();
        }
        SentryLevel sentryLevel = SentryLevel.INFO;
        logger.c(sentryLevel, "Initializing SDK with DSN: '%s'", sentryOptions.getDsn());
        String outboxPath = sentryOptions.getOutboxPath();
        if (outboxPath != null) {
            new File(outboxPath).mkdirs();
        } else {
            logger.c(sentryLevel, "No outbox dir path is defined in options.", new Object[0]);
        }
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath != null) {
            new File(cacheDirPath).mkdirs();
            if (sentryOptions.getEnvelopeDiskCache() instanceof ve2) {
                sentryOptions.setEnvelopeDiskCache(ap0.z(sentryOptions));
            }
        }
        String profilingTracesDirPath = sentryOptions.getProfilingTracesDirPath();
        if (sentryOptions.isProfilingEnabled() && profilingTracesDirPath != null) {
            final File file = new File(profilingTracesDirPath);
            file.mkdirs();
            try {
                sentryOptions.getExecutorService().submit(new Runnable() { // from class: xe3
                    @Override // java.lang.Runnable
                    public final void run() {
                        j0.x(file);
                    }
                });
            } catch (RejectedExecutionException e2) {
                sentryOptions.getLogger().b(SentryLevel.ERROR, "Failed to call the executor. Old profiles will not be deleted. Did you call Sentry.close()?", e2);
            }
        }
        sf1 modulesLoader = sentryOptions.getModulesLoader();
        if (!sentryOptions.isSendModules()) {
            sentryOptions.setModulesLoader(cf2.b());
        } else if (modulesLoader instanceof cf2) {
            sentryOptions.setModulesLoader(new k10(Arrays.asList(new y02(sentryOptions.getLogger()), new z73(sentryOptions.getLogger())), sentryOptions.getLogger()));
        }
        if (sentryOptions.getDebugMetaLoader() instanceof te2) {
            sentryOptions.setDebugMetaLoader(new y73(sentryOptions.getLogger()));
        }
        i90.c(sentryOptions, sentryOptions.getDebugMetaLoader().a());
        if (sentryOptions.getMainThreadChecker() instanceof af2) {
            sentryOptions.setMainThreadChecker(x02.b());
        }
        if (sentryOptions.getPerformanceCollectors().isEmpty()) {
            sentryOptions.addPerformanceCollector(new bo1());
        }
        if (sentryOptions.isEnableBackpressureHandling() && qw2.c()) {
            sentryOptions.setBackpressureMonitor(new tj(sentryOptions, pe1.g()));
            sentryOptions.getBackpressureMonitor().start();
        }
        return true;
    }

    public static boolean t() {
        return o().isEnabled();
    }

    public static boolean u() {
        return o().k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v(SentryOptions sentryOptions) {
        String cacheDirPathWithoutDsn = sentryOptions.getCacheDirPathWithoutDsn();
        if (cacheDirPathWithoutDsn != null) {
            File file = new File(cacheDirPathWithoutDsn, "app_start_profiling_config");
            try {
                mw0.a(file);
                if (sentryOptions.isEnableAppStartProfiling()) {
                    if (!sentryOptions.isTracingEnabled()) {
                        sentryOptions.getLogger().c(SentryLevel.INFO, "Tracing is disabled and app start profiling will not start.", new Object[0]);
                        return;
                    }
                    if (file.createNewFile()) {
                        k0 k0Var = new k0(sentryOptions, C(sentryOptions));
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, d));
                            try {
                                sentryOptions.getSerializer().b(k0Var, bufferedWriter);
                                bufferedWriter.close();
                                fileOutputStream.close();
                            } finally {
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable th) {
                sentryOptions.getLogger().b(SentryLevel.ERROR, "Unable to create app start profiling config file. ", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.lastModified() < e - TimeUnit.MINUTES.toMillis(5L)) {
                mw0.a(file2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y(SentryOptions sentryOptions) {
        for (xf1 xf1Var : sentryOptions.getOptionsObservers()) {
            xf1Var.m(sentryOptions.getRelease());
            xf1Var.l(sentryOptions.getProguardUuid());
            xf1Var.i(sentryOptions.getSdkVersion());
            xf1Var.h(sentryOptions.getDist());
            xf1Var.k(sentryOptions.getEnvironment());
            xf1Var.g(sentryOptions.getTags());
            xf1Var.j(sentryOptions.getSessionReplay().g());
        }
        io.sentry.cache.c cVarFindPersistingScopeObserver = sentryOptions.findPersistingScopeObserver();
        if (cVarFindPersistingScopeObserver != null) {
            cVarFindPersistingScopeObserver.M();
        }
    }

    private static void z(final SentryOptions sentryOptions) {
        try {
            sentryOptions.getExecutorService().submit(new Runnable() { // from class: ye3
                @Override // java.lang.Runnable
                public final void run() {
                    j0.y(sentryOptions);
                }
            });
        } catch (Throwable th) {
            sentryOptions.getLogger().b(SentryLevel.DEBUG, "Failed to notify options observers.", th);
        }
    }
}
