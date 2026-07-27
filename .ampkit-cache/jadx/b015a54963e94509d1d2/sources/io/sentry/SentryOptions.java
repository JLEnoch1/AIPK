package io.sentry;

import com.netease.nimlib.sdk.SDKOptions;
import defpackage.a31;
import defpackage.af2;
import defpackage.ca4;
import defpackage.cf2;
import defpackage.df1;
import defpackage.dg1;
import defpackage.ef1;
import defpackage.ef3;
import defpackage.f63;
import defpackage.ff1;
import defpackage.ff2;
import defpackage.fs0;
import defpackage.gg1;
import defpackage.gi0;
import defpackage.gm1;
import defpackage.hf2;
import defpackage.hf3;
import defpackage.hg1;
import defpackage.if2;
import defpackage.if3;
import defpackage.jd1;
import defpackage.kf2;
import defpackage.kq3;
import defpackage.ld3;
import defpackage.lf2;
import defpackage.lx;
import defpackage.mb3;
import defpackage.mf1;
import defpackage.mg1;
import defpackage.of1;
import defpackage.pg1;
import defpackage.qe2;
import defpackage.qg1;
import defpackage.qm0;
import defpackage.qw2;
import defpackage.se1;
import defpackage.se2;
import defpackage.sf1;
import defpackage.sf3;
import defpackage.sg3;
import defpackage.te2;
import defpackage.ve2;
import defpackage.vz3;
import defpackage.we2;
import defpackage.xf1;
import defpackage.xt1;
import defpackage.ye1;
import defpackage.yf1;
import defpackage.yp0;
import defpackage.ze2;
import io.sentry.SentryOptions;
import java.io.File;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.net.ssl.SSLSocketFactory;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public class SentryOptions {
    static final SentryLevel DEFAULT_DIAGNOSTIC_LEVEL = SentryLevel.DEBUG;
    private static final String DEFAULT_ENVIRONMENT = "production";

    @ApiStatus.Internal
    public static final String DEFAULT_PROPAGATION_TARGETS = ".*";
    private boolean attachServerName;
    private boolean attachStacktrace;
    private boolean attachThreads;
    private se1 backpressureMonitor;
    private a beforeBreadcrumb;
    private b beforeEmitMetricCallback;
    private c beforeEnvelopeCallback;
    private d beforeSend;
    private e beforeSendReplay;
    private f beforeSendTransaction;
    private final Set<String> bundleIds;
    private String cacheDirPath;
    ye1 clientReportRecorder;
    private IConnectionStatusProvider connectionStatusProvider;
    private int connectionTimeoutMillis;
    private final List<String> contextTags;

    @ApiStatus.Experimental
    private g cron;

    @ApiStatus.Internal
    private final xt1<hf3> dateProvider;
    private boolean debug;
    private df1 debugMetaLoader;
    private final List<String> defaultTracePropagationTargets;
    private SentryLevel diagnosticLevel;
    private String dist;
    private String distinctId;
    private String dsn;
    private String dsnHash;
    private boolean enableAppStartProfiling;
    private boolean enableAutoSessionTracking;
    private boolean enableBackpressureHandling;
    private boolean enableDeduplication;
    private boolean enableDefaultTagsForMetrics;
    private boolean enableExternalConfiguration;
    private boolean enableMetrics;
    private boolean enablePrettySerializationOutput;
    private boolean enableScopePersistence;

    @ApiStatus.Experimental
    private boolean enableScreenTracking;
    private boolean enableShutdownHook;
    private boolean enableSpanLocalMetricAggregation;
    private boolean enableSpotlight;
    private boolean enableTimeToFullDisplayTracing;
    private Boolean enableTracing;
    private boolean enableUncaughtExceptionHandler;
    private boolean enableUserInteractionBreadcrumbs;
    private boolean enableUserInteractionTracing;
    private boolean enabled;
    private ef1 envelopeDiskCache;
    private final xt1<ff1> envelopeReader;
    private String environment;
    private final List<yp0> eventProcessors;
    private gg1 executorService;
    private final fs0 experimental;
    private long flushTimeoutMillis;
    private a31 fullyDisplayedReporter;
    private final List<io.sentry.internal.gestures.a> gestureTargetLocators;
    private Long idleTimeout;

    @ApiStatus.Experimental
    private List<String> ignoredCheckIns;
    private final Set<Class<? extends Throwable>> ignoredExceptionsForType;
    private final List<String> inAppExcludes;
    private final List<String> inAppIncludes;
    private Instrumenter instrumenter;
    private final List<gm1> integrations;
    private mf1 logger;
    private of1 mainThreadChecker;
    private long maxAttachmentSize;
    private int maxBreadcrumbs;
    private int maxCacheItems;
    private int maxDepth;
    private int maxQueueSize;
    private RequestSize maxRequestBodySize;
    private int maxSpans;
    private long maxTraceFileSize;
    private sf1 modulesLoader;
    private final List<dg1> observers;
    private final List<xf1> optionsObservers;
    private final xt1<io.sentry.g> parsedDsn;
    private final List<yf1> performanceCollectors;
    private boolean printUncaughtStackTrace;
    private Double profilesSampleRate;
    private h profilesSampler;
    private int profilingTracesHz;
    private String proguardUuid;
    private i proxy;
    private int readTimeoutMillis;
    private String release;
    private f63 replayController;
    private Double sampleRate;
    private ld3 sdkVersion;
    private boolean sendClientReports;
    private boolean sendDefaultPii;
    private boolean sendModules;
    private String sentryClientName;
    private final xt1<hg1> serializer;
    private String serverName;
    private long sessionFlushTimeoutMillis;
    private SentryReplayOptions sessionReplay;
    private long sessionTrackingIntervalMillis;
    private long shutdownTimeoutMillis;
    private String spotlightConnectionUrl;
    private SSLSocketFactory sslSocketFactory;
    private final Map<String, String> tags;
    private boolean traceOptionsRequests;
    private List<String> tracePropagationTargets;
    private boolean traceSampling;
    private Double tracesSampleRate;
    private j tracesSampler;
    private vz3 transactionPerformanceCollector;
    private mg1 transactionProfiler;
    private pg1 transportFactory;
    private qg1 transportGate;
    private final List<ca4> viewHierarchyExporters;

    public enum RequestSize {
        NONE,
        SMALL,
        MEDIUM,
        ALWAYS
    }

    public interface a {
    }

    @ApiStatus.Experimental
    public interface b {
    }

    @ApiStatus.Internal
    public interface c {
        void b(if3 if3Var, jd1 jd1Var);
    }

    public interface d {
        g1 execute(g1 g1Var, jd1 jd1Var);
    }

    public interface e {
        SentryReplayEvent a(SentryReplayEvent sentryReplayEvent, jd1 jd1Var);
    }

    public interface f {
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f22348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f22349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f22350c;
        private Long d;
        private Long e;

        public Long a() {
            return this.f22348a;
        }

        public Long b() {
            return this.d;
        }

        public Long c() {
            return this.f22349b;
        }

        public Long d() {
            return this.e;
        }

        public String e() {
            return this.f22350c;
        }

        public void f(Long l) {
            this.f22348a = l;
        }

        public void g(Long l) {
            this.d = l;
        }

        public void h(Long l) {
            this.f22349b = l;
        }

        public void i(Long l) {
            this.e = l;
        }

        public void j(String str) {
            this.f22350c = str;
        }
    }

    public interface h {
    }

    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f22351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f22352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f22353c;
        private String d;
        private Proxy.Type e;

        public i() {
            this(null, null, null, null, null);
        }

        public String a() {
            return this.f22351a;
        }

        public String b() {
            return this.d;
        }

        public String c() {
            return this.f22352b;
        }

        public String d() {
            return this.f22353c;
        }

        public void e(String str) {
            this.f22351a = str;
        }

        public void f(String str) {
            this.d = str;
        }

        public void g(String str) {
            this.f22352b = str;
        }

        public Proxy.Type getType() {
            return this.e;
        }

        public void h(Proxy.Type type) {
            this.e = type;
        }

        public void i(String str) {
            this.f22353c = str;
        }

        public i(String str, String str2, String str3, String str4) {
            this(str, str2, null, str3, str4);
        }

        public i(String str, String str2, Proxy.Type type, String str3, String str4) {
            this.f22351a = str;
            this.f22352b = str2;
            this.e = type;
            this.f22353c = str3;
            this.d = str4;
        }
    }

    public interface j {
    }

    public SentryOptions() {
        this(false);
    }

    private void addPackageInfo() {
        sg3.c().b("maven:io.sentry:sentry", "7.22.4");
    }

    private ld3 createSdkVersion() {
        ld3 ld3Var = new ld3("sentry.java", "7.22.4");
        ld3Var.k("7.22.4");
        return ld3Var;
    }

    @ApiStatus.Internal
    public static SentryOptions empty() {
        return new SentryOptions(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ io.sentry.g lambda$new$0() {
        return new io.sentry.g(this.dsn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ hg1 lambda$new$1() {
        return new p(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ff1 lambda$new$2() {
        return new io.sentry.h(this.serializer.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ hf3 lambda$new$3() {
        return new ef3();
    }

    public void addBundleId(String str) {
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            this.bundleIds.add(strTrim);
        }
    }

    public void addContextTag(String str) {
        this.contextTags.add(str);
    }

    public void addEventProcessor(yp0 yp0Var) {
        this.eventProcessors.add(yp0Var);
    }

    public void addIgnoredExceptionForType(Class<? extends Throwable> cls) {
        this.ignoredExceptionsForType.add(cls);
    }

    public void addInAppExclude(String str) {
        this.inAppExcludes.add(str);
    }

    public void addInAppInclude(String str) {
        this.inAppIncludes.add(str);
    }

    public void addIntegration(gm1 gm1Var) {
        this.integrations.add(gm1Var);
    }

    public void addOptionsObserver(xf1 xf1Var) {
        this.optionsObservers.add(xf1Var);
    }

    @ApiStatus.Internal
    public void addPerformanceCollector(yf1 yf1Var) {
        this.performanceCollectors.add(yf1Var);
    }

    public void addScopeObserver(dg1 dg1Var) {
        this.observers.add(dg1Var);
    }

    @Deprecated
    public void addTracingOrigin(String str) {
        if (this.tracePropagationTargets == null) {
            this.tracePropagationTargets = new CopyOnWriteArrayList();
        }
        if (str.isEmpty()) {
            return;
        }
        this.tracePropagationTargets.add(str);
    }

    boolean containsIgnoredExceptionForType(Throwable th) {
        return this.ignoredExceptionsForType.contains(th.getClass());
    }

    @ApiStatus.Internal
    public io.sentry.cache.c findPersistingScopeObserver() {
        for (dg1 dg1Var : this.observers) {
            if (dg1Var instanceof io.sentry.cache.c) {
                return (io.sentry.cache.c) dg1Var;
            }
        }
        return null;
    }

    @ApiStatus.Internal
    public se1 getBackpressureMonitor() {
        return this.backpressureMonitor;
    }

    public a getBeforeBreadcrumb() {
        return null;
    }

    @ApiStatus.Experimental
    public b getBeforeEmitMetricCallback() {
        return null;
    }

    @ApiStatus.Internal
    public c getBeforeEnvelopeCallback() {
        return this.beforeEnvelopeCallback;
    }

    public d getBeforeSend() {
        return this.beforeSend;
    }

    public e getBeforeSendReplay() {
        return this.beforeSendReplay;
    }

    public f getBeforeSendTransaction() {
        return null;
    }

    public Set<String> getBundleIds() {
        return this.bundleIds;
    }

    public String getCacheDirPath() {
        String str = this.cacheDirPath;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return this.dsnHash != null ? new File(this.cacheDirPath, this.dsnHash).getAbsolutePath() : this.cacheDirPath;
    }

    String getCacheDirPathWithoutDsn() {
        String str = this.cacheDirPath;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return this.cacheDirPath;
    }

    @ApiStatus.Internal
    public ye1 getClientReportRecorder() {
        return this.clientReportRecorder;
    }

    public IConnectionStatusProvider getConnectionStatusProvider() {
        return this.connectionStatusProvider;
    }

    public int getConnectionTimeoutMillis() {
        return this.connectionTimeoutMillis;
    }

    public List<String> getContextTags() {
        return this.contextTags;
    }

    public g getCron() {
        return this.cron;
    }

    @ApiStatus.Internal
    public hf3 getDateProvider() {
        return this.dateProvider.a();
    }

    @ApiStatus.Internal
    public df1 getDebugMetaLoader() {
        return this.debugMetaLoader;
    }

    public SentryLevel getDiagnosticLevel() {
        return this.diagnosticLevel;
    }

    public String getDist() {
        return this.dist;
    }

    @ApiStatus.Internal
    public String getDistinctId() {
        return this.distinctId;
    }

    public String getDsn() {
        return this.dsn;
    }

    @Deprecated
    public Boolean getEnableTracing() {
        return this.enableTracing;
    }

    public ef1 getEnvelopeDiskCache() {
        return this.envelopeDiskCache;
    }

    public ff1 getEnvelopeReader() {
        return this.envelopeReader.a();
    }

    public String getEnvironment() {
        String str = this.environment;
        return str != null ? str : DEFAULT_ENVIRONMENT;
    }

    public List<yp0> getEventProcessors() {
        return this.eventProcessors;
    }

    @ApiStatus.Internal
    public gg1 getExecutorService() {
        return this.executorService;
    }

    public fs0 getExperimental() {
        return this.experimental;
    }

    public long getFlushTimeoutMillis() {
        return this.flushTimeoutMillis;
    }

    @ApiStatus.Internal
    public a31 getFullyDisplayedReporter() {
        return this.fullyDisplayedReporter;
    }

    public List<io.sentry.internal.gestures.a> getGestureTargetLocators() {
        return this.gestureTargetLocators;
    }

    public Long getIdleTimeout() {
        return this.idleTimeout;
    }

    @ApiStatus.Experimental
    public List<String> getIgnoredCheckIns() {
        return this.ignoredCheckIns;
    }

    public Set<Class<? extends Throwable>> getIgnoredExceptionsForType() {
        return this.ignoredExceptionsForType;
    }

    public List<String> getInAppExcludes() {
        return this.inAppExcludes;
    }

    public List<String> getInAppIncludes() {
        return this.inAppIncludes;
    }

    public Instrumenter getInstrumenter() {
        return this.instrumenter;
    }

    public List<gm1> getIntegrations() {
        return this.integrations;
    }

    public mf1 getLogger() {
        return this.logger;
    }

    public of1 getMainThreadChecker() {
        return this.mainThreadChecker;
    }

    public long getMaxAttachmentSize() {
        return this.maxAttachmentSize;
    }

    public int getMaxBreadcrumbs() {
        return this.maxBreadcrumbs;
    }

    public int getMaxCacheItems() {
        return this.maxCacheItems;
    }

    public int getMaxDepth() {
        return this.maxDepth;
    }

    public int getMaxQueueSize() {
        return this.maxQueueSize;
    }

    public RequestSize getMaxRequestBodySize() {
        return this.maxRequestBodySize;
    }

    @ApiStatus.Experimental
    public int getMaxSpans() {
        return this.maxSpans;
    }

    public long getMaxTraceFileSize() {
        return this.maxTraceFileSize;
    }

    @ApiStatus.Internal
    public sf1 getModulesLoader() {
        return this.modulesLoader;
    }

    public List<xf1> getOptionsObservers() {
        return this.optionsObservers;
    }

    public String getOutboxPath() {
        String cacheDirPath = getCacheDirPath();
        if (cacheDirPath == null) {
            return null;
        }
        return new File(cacheDirPath, "outbox").getAbsolutePath();
    }

    @ApiStatus.Internal
    public List<yf1> getPerformanceCollectors() {
        return this.performanceCollectors;
    }

    public Double getProfilesSampleRate() {
        return this.profilesSampleRate;
    }

    public h getProfilesSampler() {
        return null;
    }

    public String getProfilingTracesDirPath() {
        String cacheDirPath = getCacheDirPath();
        if (cacheDirPath == null) {
            return null;
        }
        return new File(cacheDirPath, "profiling_traces").getAbsolutePath();
    }

    @ApiStatus.Internal
    public int getProfilingTracesHz() {
        return this.profilingTracesHz;
    }

    public String getProguardUuid() {
        return this.proguardUuid;
    }

    public i getProxy() {
        return this.proxy;
    }

    public int getReadTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    public String getRelease() {
        return this.release;
    }

    public f63 getReplayController() {
        return this.replayController;
    }

    public Double getSampleRate() {
        return this.sampleRate;
    }

    public List<dg1> getScopeObservers() {
        return this.observers;
    }

    public ld3 getSdkVersion() {
        return this.sdkVersion;
    }

    public String getSentryClientName() {
        return this.sentryClientName;
    }

    public hg1 getSerializer() {
        return this.serializer.a();
    }

    public String getServerName() {
        return this.serverName;
    }

    @ApiStatus.Internal
    public long getSessionFlushTimeoutMillis() {
        return this.sessionFlushTimeoutMillis;
    }

    public SentryReplayOptions getSessionReplay() {
        return this.sessionReplay;
    }

    public long getSessionTrackingIntervalMillis() {
        return this.sessionTrackingIntervalMillis;
    }

    @ApiStatus.ScheduledForRemoval
    @Deprecated
    public long getShutdownTimeout() {
        return this.shutdownTimeoutMillis;
    }

    public long getShutdownTimeoutMillis() {
        return this.shutdownTimeoutMillis;
    }

    @ApiStatus.Experimental
    public String getSpotlightConnectionUrl() {
        return this.spotlightConnectionUrl;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.sslSocketFactory;
    }

    public Map<String, String> getTags() {
        return this.tags;
    }

    public List<String> getTracePropagationTargets() {
        List<String> list = this.tracePropagationTargets;
        return list == null ? this.defaultTracePropagationTargets : list;
    }

    public Double getTracesSampleRate() {
        return this.tracesSampleRate;
    }

    public j getTracesSampler() {
        return null;
    }

    @Deprecated
    public List<String> getTracingOrigins() {
        return getTracePropagationTargets();
    }

    @ApiStatus.Internal
    public vz3 getTransactionPerformanceCollector() {
        return this.transactionPerformanceCollector;
    }

    public mg1 getTransactionProfiler() {
        return this.transactionProfiler;
    }

    public pg1 getTransportFactory() {
        return this.transportFactory;
    }

    public qg1 getTransportGate() {
        return this.transportGate;
    }

    public final List<ca4> getViewHierarchyExporters() {
        return this.viewHierarchyExporters;
    }

    public boolean isAttachServerName() {
        return this.attachServerName;
    }

    public boolean isAttachStacktrace() {
        return this.attachStacktrace;
    }

    public boolean isAttachThreads() {
        return this.attachThreads;
    }

    public boolean isDebug() {
        return this.debug;
    }

    public boolean isEnableAppStartProfiling() {
        return isProfilingEnabled() && this.enableAppStartProfiling;
    }

    public boolean isEnableAutoSessionTracking() {
        return this.enableAutoSessionTracking;
    }

    @ApiStatus.Experimental
    public boolean isEnableBackpressureHandling() {
        return this.enableBackpressureHandling;
    }

    public boolean isEnableDeduplication() {
        return this.enableDeduplication;
    }

    @ApiStatus.Experimental
    public boolean isEnableDefaultTagsForMetrics() {
        return isEnableMetrics() && this.enableDefaultTagsForMetrics;
    }

    public boolean isEnableExternalConfiguration() {
        return this.enableExternalConfiguration;
    }

    @ApiStatus.Experimental
    public boolean isEnableMetrics() {
        return this.enableMetrics;
    }

    public boolean isEnablePrettySerializationOutput() {
        return this.enablePrettySerializationOutput;
    }

    public boolean isEnableScopePersistence() {
        return this.enableScopePersistence;
    }

    @ApiStatus.Experimental
    public boolean isEnableScreenTracking() {
        return this.enableScreenTracking;
    }

    public boolean isEnableShutdownHook() {
        return this.enableShutdownHook;
    }

    @ApiStatus.Experimental
    public boolean isEnableSpanLocalMetricAggregation() {
        return isEnableMetrics() && this.enableSpanLocalMetricAggregation;
    }

    @ApiStatus.Experimental
    public boolean isEnableSpotlight() {
        return this.enableSpotlight;
    }

    public boolean isEnableTimeToFullDisplayTracing() {
        return this.enableTimeToFullDisplayTracing;
    }

    public boolean isEnableUncaughtExceptionHandler() {
        return this.enableUncaughtExceptionHandler;
    }

    public boolean isEnableUserInteractionBreadcrumbs() {
        return this.enableUserInteractionBreadcrumbs;
    }

    public boolean isEnableUserInteractionTracing() {
        return this.enableUserInteractionTracing;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isPrintUncaughtStackTrace() {
        return this.printUncaughtStackTrace;
    }

    public boolean isProfilingEnabled() {
        if (getProfilesSampleRate() != null && getProfilesSampleRate().doubleValue() > 0.0d) {
            return true;
        }
        getProfilesSampler();
        return false;
    }

    public boolean isSendClientReports() {
        return this.sendClientReports;
    }

    public boolean isSendDefaultPii() {
        return this.sendDefaultPii;
    }

    public boolean isSendModules() {
        return this.sendModules;
    }

    public boolean isTraceOptionsRequests() {
        return this.traceOptionsRequests;
    }

    @ApiStatus.Experimental
    public boolean isTraceSampling() {
        return this.traceSampling;
    }

    public boolean isTracingEnabled() {
        Boolean bool = this.enableTracing;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (getTracesSampleRate() != null) {
            return true;
        }
        getTracesSampler();
        return false;
    }

    void loadLazyFields() {
        getSerializer();
        retrieveParsedDsn();
        getEnvelopeReader();
        getDateProvider();
    }

    public void merge(io.sentry.j jVar) {
        if (jVar.m() != null) {
            setDsn(jVar.m());
        }
        if (jVar.q() != null) {
            setEnvironment(jVar.q());
        }
        if (jVar.A() != null) {
            setRelease(jVar.A());
        }
        if (jVar.l() != null) {
            setDist(jVar.l());
        }
        if (jVar.C() != null) {
            setServerName(jVar.C());
        }
        if (jVar.z() != null) {
            setProxy(jVar.z());
        }
        if (jVar.p() != null) {
            setEnableUncaughtExceptionHandler(jVar.p().booleanValue());
        }
        if (jVar.w() != null) {
            setPrintUncaughtStackTrace(jVar.w().booleanValue());
        }
        if (jVar.o() != null) {
            setEnableTracing(jVar.o());
        }
        if (jVar.F() != null) {
            setTracesSampleRate(jVar.F());
        }
        if (jVar.x() != null) {
            setProfilesSampleRate(jVar.x());
        }
        if (jVar.k() != null) {
            setDebug(jVar.k().booleanValue());
        }
        if (jVar.n() != null) {
            setEnableDeduplication(jVar.n().booleanValue());
        }
        if (jVar.B() != null) {
            setSendClientReports(jVar.B().booleanValue());
        }
        for (Map.Entry entry : new HashMap(jVar.D()).entrySet()) {
            this.tags.put((String) entry.getKey(), (String) entry.getValue());
        }
        Iterator it = new ArrayList(jVar.v()).iterator();
        while (it.hasNext()) {
            addInAppInclude((String) it.next());
        }
        Iterator it2 = new ArrayList(jVar.u()).iterator();
        while (it2.hasNext()) {
            addInAppExclude((String) it2.next());
        }
        Iterator it3 = new HashSet(jVar.t()).iterator();
        while (it3.hasNext()) {
            addIgnoredExceptionForType((Class) it3.next());
        }
        if (jVar.E() != null) {
            setTracePropagationTargets(new ArrayList(jVar.E()));
        }
        Iterator it4 = new ArrayList(jVar.i()).iterator();
        while (it4.hasNext()) {
            addContextTag((String) it4.next());
        }
        if (jVar.y() != null) {
            setProguardUuid(jVar.y());
        }
        if (jVar.r() != null) {
            setIdleTimeout(jVar.r());
        }
        Iterator<String> it5 = jVar.h().iterator();
        while (it5.hasNext()) {
            addBundleId(it5.next());
        }
        if (jVar.I() != null) {
            setEnabled(jVar.I().booleanValue());
        }
        if (jVar.H() != null) {
            setEnablePrettySerializationOutput(jVar.H().booleanValue());
        }
        if (jVar.J() != null) {
            setSendModules(jVar.J().booleanValue());
        }
        if (jVar.s() != null) {
            setIgnoredCheckIns(new ArrayList(jVar.s()));
        }
        if (jVar.G() != null) {
            setEnableBackpressureHandling(jVar.G().booleanValue());
        }
        if (jVar.j() != null) {
            if (getCron() == null) {
                setCron(jVar.j());
                return;
            }
            if (jVar.j().a() != null) {
                getCron().f(jVar.j().a());
            }
            if (jVar.j().c() != null) {
                getCron().h(jVar.j().c());
            }
            if (jVar.j().e() != null) {
                getCron().j(jVar.j().e());
            }
            if (jVar.j().b() != null) {
                getCron().g(jVar.j().b());
            }
            if (jVar.j().d() != null) {
                getCron().i(jVar.j().d());
            }
        }
    }

    @ApiStatus.Internal
    io.sentry.g retrieveParsedDsn() throws IllegalArgumentException {
        return this.parsedDsn.a();
    }

    public void setAttachServerName(boolean z) {
        this.attachServerName = z;
    }

    public void setAttachStacktrace(boolean z) {
        this.attachStacktrace = z;
    }

    public void setAttachThreads(boolean z) {
        this.attachThreads = z;
    }

    @ApiStatus.Internal
    public void setBackpressureMonitor(se1 se1Var) {
        this.backpressureMonitor = se1Var;
    }

    public void setBeforeBreadcrumb(a aVar) {
    }

    @ApiStatus.Experimental
    public void setBeforeEmitMetricCallback(b bVar) {
    }

    @ApiStatus.Internal
    public void setBeforeEnvelopeCallback(c cVar) {
        this.beforeEnvelopeCallback = cVar;
    }

    public void setBeforeSend(d dVar) {
        this.beforeSend = dVar;
    }

    public void setBeforeSendReplay(e eVar) {
        this.beforeSendReplay = eVar;
    }

    public void setBeforeSendTransaction(f fVar) {
    }

    public void setCacheDirPath(String str) {
        this.cacheDirPath = str;
    }

    public void setConnectionStatusProvider(IConnectionStatusProvider iConnectionStatusProvider) {
        this.connectionStatusProvider = iConnectionStatusProvider;
    }

    public void setConnectionTimeoutMillis(int i2) {
        this.connectionTimeoutMillis = i2;
    }

    @ApiStatus.Experimental
    public void setCron(g gVar) {
        this.cron = gVar;
    }

    @ApiStatus.Internal
    public void setDateProvider(hf3 hf3Var) {
        this.dateProvider.c(hf3Var);
    }

    public void setDebug(boolean z) {
        this.debug = z;
    }

    @ApiStatus.Internal
    public void setDebugMetaLoader(df1 df1Var) {
        if (df1Var == null) {
            df1Var = te2.b();
        }
        this.debugMetaLoader = df1Var;
    }

    public void setDiagnosticLevel(SentryLevel sentryLevel) {
        if (sentryLevel == null) {
            sentryLevel = DEFAULT_DIAGNOSTIC_LEVEL;
        }
        this.diagnosticLevel = sentryLevel;
    }

    public void setDist(String str) {
        this.dist = str;
    }

    @ApiStatus.Internal
    public void setDistinctId(String str) {
        this.distinctId = str;
    }

    public void setDsn(String str) {
        this.dsn = str;
        this.parsedDsn.b();
        this.dsnHash = kq3.a(this.dsn, this.logger);
    }

    public void setEnableAppStartProfiling(boolean z) {
        this.enableAppStartProfiling = z;
    }

    public void setEnableAutoSessionTracking(boolean z) {
        this.enableAutoSessionTracking = z;
    }

    @ApiStatus.Experimental
    public void setEnableBackpressureHandling(boolean z) {
        this.enableBackpressureHandling = z;
    }

    public void setEnableDeduplication(boolean z) {
        this.enableDeduplication = z;
    }

    @ApiStatus.Experimental
    public void setEnableDefaultTagsForMetrics(boolean z) {
        this.enableDefaultTagsForMetrics = z;
    }

    public void setEnableExternalConfiguration(boolean z) {
        this.enableExternalConfiguration = z;
    }

    @ApiStatus.Experimental
    public void setEnableMetrics(boolean z) {
        this.enableMetrics = z;
    }

    public void setEnablePrettySerializationOutput(boolean z) {
        this.enablePrettySerializationOutput = z;
    }

    public void setEnableScopePersistence(boolean z) {
        this.enableScopePersistence = z;
    }

    @ApiStatus.Experimental
    public void setEnableScreenTracking(boolean z) {
        this.enableScreenTracking = z;
    }

    public void setEnableShutdownHook(boolean z) {
        this.enableShutdownHook = z;
    }

    @ApiStatus.Experimental
    public void setEnableSpanLocalMetricAggregation(boolean z) {
        this.enableSpanLocalMetricAggregation = z;
    }

    @ApiStatus.Experimental
    public void setEnableSpotlight(boolean z) {
        this.enableSpotlight = z;
    }

    public void setEnableTimeToFullDisplayTracing(boolean z) {
        this.enableTimeToFullDisplayTracing = z;
    }

    @Deprecated
    public void setEnableTracing(Boolean bool) {
        this.enableTracing = bool;
    }

    public void setEnableUncaughtExceptionHandler(boolean z) {
        this.enableUncaughtExceptionHandler = z;
    }

    public void setEnableUserInteractionBreadcrumbs(boolean z) {
        this.enableUserInteractionBreadcrumbs = z;
    }

    public void setEnableUserInteractionTracing(boolean z) {
        this.enableUserInteractionTracing = z;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setEnvelopeDiskCache(ef1 ef1Var) {
        if (ef1Var == null) {
            ef1Var = ve2.a();
        }
        this.envelopeDiskCache = ef1Var;
    }

    public void setEnvelopeReader(ff1 ff1Var) {
        xt1<ff1> xt1Var = this.envelopeReader;
        if (ff1Var == null) {
            ff1Var = we2.b();
        }
        xt1Var.c(ff1Var);
    }

    public void setEnvironment(String str) {
        this.environment = str;
    }

    @ApiStatus.Internal
    public void setExecutorService(gg1 gg1Var) {
        if (gg1Var != null) {
            this.executorService = gg1Var;
        }
    }

    public void setFlushTimeoutMillis(long j2) {
        this.flushTimeoutMillis = j2;
    }

    @ApiStatus.Internal
    public void setFullyDisplayedReporter(a31 a31Var) {
        this.fullyDisplayedReporter = a31Var;
    }

    public void setGestureTargetLocators(List<io.sentry.internal.gestures.a> list) {
        this.gestureTargetLocators.clear();
        this.gestureTargetLocators.addAll(list);
    }

    public void setIdleTimeout(Long l) {
        this.idleTimeout = l;
    }

    @ApiStatus.Experimental
    public void setIgnoredCheckIns(List<String> list) {
        if (list == null) {
            this.ignoredCheckIns = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!str.isEmpty()) {
                arrayList.add(str);
            }
        }
        this.ignoredCheckIns = arrayList;
    }

    public void setInstrumenter(Instrumenter instrumenter) {
        this.instrumenter = instrumenter;
    }

    public void setLogger(mf1 mf1Var) {
        this.logger = mf1Var == null ? ze2.e() : new gi0(this, mf1Var);
    }

    public void setMainThreadChecker(of1 of1Var) {
        this.mainThreadChecker = of1Var;
    }

    public void setMaxAttachmentSize(long j2) {
        this.maxAttachmentSize = j2;
    }

    public void setMaxBreadcrumbs(int i2) {
        this.maxBreadcrumbs = i2;
    }

    public void setMaxCacheItems(int i2) {
        this.maxCacheItems = i2;
    }

    public void setMaxDepth(int i2) {
        this.maxDepth = i2;
    }

    public void setMaxQueueSize(int i2) {
        if (i2 > 0) {
            this.maxQueueSize = i2;
        }
    }

    public void setMaxRequestBodySize(RequestSize requestSize) {
        this.maxRequestBodySize = requestSize;
    }

    @ApiStatus.Experimental
    public void setMaxSpans(int i2) {
        this.maxSpans = i2;
    }

    public void setMaxTraceFileSize(long j2) {
        this.maxTraceFileSize = j2;
    }

    @ApiStatus.Internal
    public void setModulesLoader(sf1 sf1Var) {
        if (sf1Var == null) {
            sf1Var = cf2.b();
        }
        this.modulesLoader = sf1Var;
    }

    public void setPrintUncaughtStackTrace(boolean z) {
        this.printUncaughtStackTrace = z;
    }

    public void setProfilesSampleRate(Double d2) {
        if (mb3.a(d2)) {
            this.profilesSampleRate = d2;
            return;
        }
        throw new IllegalArgumentException("The value " + d2 + " is not valid. Use null to disable or values between 0.0 and 1.0.");
    }

    public void setProfilesSampler(h hVar) {
    }

    @Deprecated
    public void setProfilingEnabled(boolean z) {
        if (getProfilesSampleRate() == null) {
            setProfilesSampleRate(z ? Double.valueOf(1.0d) : null);
        }
    }

    @ApiStatus.Internal
    public void setProfilingTracesHz(int i2) {
        this.profilingTracesHz = i2;
    }

    public void setProguardUuid(String str) {
        this.proguardUuid = str;
    }

    public void setProxy(i iVar) {
        this.proxy = iVar;
    }

    public void setReadTimeoutMillis(int i2) {
        this.readTimeoutMillis = i2;
    }

    public void setRelease(String str) {
        this.release = str;
    }

    public void setReplayController(f63 f63Var) {
        if (f63Var == null) {
            f63Var = ff2.a();
        }
        this.replayController = f63Var;
    }

    public void setSampleRate(Double d2) {
        if (mb3.c(d2)) {
            this.sampleRate = d2;
            return;
        }
        throw new IllegalArgumentException("The value " + d2 + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    @ApiStatus.Internal
    public void setSdkVersion(ld3 ld3Var) {
        ld3 ld3VarI = getSessionReplay().i();
        ld3 ld3Var2 = this.sdkVersion;
        if (ld3Var2 != null && ld3VarI != null && ld3Var2.equals(ld3VarI)) {
            getSessionReplay().v(ld3Var);
        }
        this.sdkVersion = ld3Var;
    }

    public void setSendClientReports(boolean z) {
        this.sendClientReports = z;
        if (z) {
            this.clientReportRecorder = new lx(this);
        } else {
            this.clientReportRecorder = new se2();
        }
    }

    public void setSendDefaultPii(boolean z) {
        this.sendDefaultPii = z;
    }

    public void setSendModules(boolean z) {
        this.sendModules = z;
    }

    public void setSentryClientName(String str) {
        this.sentryClientName = str;
    }

    public void setSerializer(hg1 hg1Var) {
        xt1<hg1> xt1Var = this.serializer;
        if (hg1Var == null) {
            hg1Var = w.g();
        }
        xt1Var.c(hg1Var);
    }

    public void setServerName(String str) {
        this.serverName = str;
    }

    @ApiStatus.Internal
    public void setSessionFlushTimeoutMillis(long j2) {
        this.sessionFlushTimeoutMillis = j2;
    }

    public void setSessionReplay(SentryReplayOptions sentryReplayOptions) {
        this.sessionReplay = sentryReplayOptions;
    }

    public void setSessionTrackingIntervalMillis(long j2) {
        this.sessionTrackingIntervalMillis = j2;
    }

    @ApiStatus.ScheduledForRemoval
    @Deprecated
    public void setShutdownTimeout(long j2) {
        this.shutdownTimeoutMillis = j2;
    }

    public void setShutdownTimeoutMillis(long j2) {
        this.shutdownTimeoutMillis = j2;
    }

    @ApiStatus.Experimental
    public void setSpotlightConnectionUrl(String str) {
        this.spotlightConnectionUrl = str;
    }

    public void setSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.sslSocketFactory = sSLSocketFactory;
    }

    public void setTag(String str, String str2) {
        this.tags.put(str, str2);
    }

    public void setTraceOptionsRequests(boolean z) {
        this.traceOptionsRequests = z;
    }

    @ApiStatus.Internal
    public void setTracePropagationTargets(List<String> list) {
        if (list == null) {
            this.tracePropagationTargets = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!str.isEmpty()) {
                arrayList.add(str);
            }
        }
        this.tracePropagationTargets = arrayList;
    }

    @Deprecated
    public void setTraceSampling(boolean z) {
        this.traceSampling = z;
    }

    public void setTracesSampleRate(Double d2) {
        if (mb3.d(d2)) {
            this.tracesSampleRate = d2;
            return;
        }
        throw new IllegalArgumentException("The value " + d2 + " is not valid. Use null to disable or values between 0.0 and 1.0.");
    }

    public void setTracesSampler(j jVar) {
    }

    @ApiStatus.Internal
    @Deprecated
    public void setTracingOrigins(List<String> list) {
        setTracePropagationTargets(list);
    }

    @ApiStatus.Internal
    public void setTransactionPerformanceCollector(vz3 vz3Var) {
        this.transactionPerformanceCollector = vz3Var;
    }

    public void setTransactionProfiler(mg1 mg1Var) {
        if (this.transactionProfiler != if2.c() || mg1Var == null) {
            return;
        }
        this.transactionProfiler = mg1Var;
    }

    public void setTransportFactory(pg1 pg1Var) {
        if (pg1Var == null) {
            pg1Var = kf2.b();
        }
        this.transportFactory = pg1Var;
    }

    public void setTransportGate(qg1 qg1Var) {
        if (qg1Var == null) {
            qg1Var = lf2.a();
        }
        this.transportGate = qg1Var;
    }

    public void setViewHierarchyExporters(List<ca4> list) {
        this.viewHierarchyExporters.clear();
        this.viewHierarchyExporters.addAll(list);
    }

    private SentryOptions(boolean z) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.eventProcessors = copyOnWriteArrayList;
        this.ignoredExceptionsForType = new CopyOnWriteArraySet();
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        this.integrations = copyOnWriteArrayList2;
        this.bundleIds = new CopyOnWriteArraySet();
        this.parsedDsn = new xt1<>(new xt1.a() { // from class: xg3
            @Override // xt1.a
            public final Object a() {
                return this.f27755a.lambda$new$0();
            }
        });
        this.shutdownTimeoutMillis = 2000L;
        this.flushTimeoutMillis = 15000L;
        this.sessionFlushTimeoutMillis = 15000L;
        this.logger = ze2.e();
        this.diagnosticLevel = DEFAULT_DIAGNOSTIC_LEVEL;
        this.serializer = new xt1<>(new xt1.a() { // from class: yg3
            @Override // xt1.a
            public final Object a() {
                return this.f28406a.lambda$new$1();
            }
        });
        this.envelopeReader = new xt1<>(new xt1.a() { // from class: zg3
            @Override // xt1.a
            public final Object a() {
                return this.f28705a.lambda$new$2();
            }
        });
        this.maxDepth = 100;
        this.maxCacheItems = 30;
        this.maxQueueSize = 30;
        this.maxBreadcrumbs = 100;
        this.inAppExcludes = new CopyOnWriteArrayList();
        this.inAppIncludes = new CopyOnWriteArrayList();
        this.transportFactory = kf2.b();
        this.transportGate = lf2.a();
        this.attachStacktrace = true;
        this.enableAutoSessionTracking = true;
        this.sessionTrackingIntervalMillis = 30000L;
        this.attachServerName = true;
        this.enableUncaughtExceptionHandler = true;
        this.printUncaughtStackTrace = false;
        this.executorService = v.e();
        this.connectionTimeoutMillis = 5000;
        this.readTimeoutMillis = 5000;
        this.envelopeDiskCache = ve2.a();
        this.sendDefaultPii = false;
        this.observers = new CopyOnWriteArrayList();
        this.optionsObservers = new CopyOnWriteArrayList();
        this.tags = new ConcurrentHashMap();
        this.maxAttachmentSize = 20971520L;
        this.enableDeduplication = true;
        this.maxSpans = 1000;
        this.enableShutdownHook = true;
        this.maxRequestBodySize = RequestSize.NONE;
        this.traceSampling = true;
        this.maxTraceFileSize = 5242880L;
        this.transactionProfiler = if2.c();
        this.tracePropagationTargets = null;
        this.defaultTracePropagationTargets = Collections.singletonList(DEFAULT_PROPAGATION_TARGETS);
        this.idleTimeout = Long.valueOf(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
        this.contextTags = new CopyOnWriteArrayList();
        this.sendClientReports = true;
        this.clientReportRecorder = new lx(this);
        this.modulesLoader = cf2.b();
        this.debugMetaLoader = te2.b();
        this.enableUserInteractionTracing = false;
        this.enableUserInteractionBreadcrumbs = true;
        this.instrumenter = Instrumenter.SENTRY;
        this.gestureTargetLocators = new ArrayList();
        this.viewHierarchyExporters = new ArrayList();
        this.mainThreadChecker = af2.b();
        this.traceOptionsRequests = true;
        this.dateProvider = new xt1<>(new xt1.a() { // from class: ah3
            @Override // xt1.a
            public final Object a() {
                return SentryOptions.lambda$new$3();
            }
        });
        this.performanceCollectors = new ArrayList();
        this.transactionPerformanceCollector = hf2.e();
        this.enableTimeToFullDisplayTracing = false;
        this.fullyDisplayedReporter = a31.a();
        this.connectionStatusProvider = new s();
        this.enabled = true;
        this.enablePrettySerializationOutput = true;
        this.sendModules = true;
        this.enableSpotlight = false;
        this.enableScopePersistence = true;
        this.ignoredCheckIns = null;
        this.backpressureMonitor = qe2.b();
        this.enableBackpressureHandling = true;
        this.enableAppStartProfiling = false;
        this.enableMetrics = false;
        this.enableDefaultTagsForMetrics = true;
        this.enableSpanLocalMetricAggregation = true;
        this.profilingTracesHz = 101;
        this.cron = null;
        this.replayController = ff2.a();
        this.enableScreenTracking = true;
        ld3 ld3VarCreateSdkVersion = createSdkVersion();
        this.experimental = new fs0(z, ld3VarCreateSdkVersion);
        this.sessionReplay = new SentryReplayOptions(z, ld3VarCreateSdkVersion);
        if (z) {
            return;
        }
        this.executorService = new sf3();
        copyOnWriteArrayList2.add(new UncaughtExceptionHandlerIntegration());
        copyOnWriteArrayList2.add(new ShutdownHookIntegration());
        copyOnWriteArrayList2.add(new SpotlightIntegration());
        copyOnWriteArrayList.add(new q(this));
        copyOnWriteArrayList.add(new qm0(this));
        if (qw2.c()) {
            copyOnWriteArrayList.add(new i1());
        }
        setSentryClientName("sentry.java/7.22.4");
        setSdkVersion(ld3VarCreateSdkVersion);
        addPackageInfo();
    }
}
