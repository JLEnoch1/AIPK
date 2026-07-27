package anetwork.channel.unified;

import android.text.TextUtils;
import anet.channel.Config;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.NoAvailStrategyException;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.entity.ENV;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.Cache;
import anetwork.channel.config.NetworkConfigCenter;
import anetwork.channel.cookie.CookieManager;
import anetwork.channel.http.NetworkSdkSetting;
import anetwork.channel.interceptor.Callback;
import anetwork.channel.util.RequestConstant;
import com.netease.nimlib.sdk.SDKOptions;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
class e implements IUnifiedTask {
    public static final int MAX_RSP_BUFFER_LENGTH = 131072;
    public static final String TAG = "anet.NetworkTask";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    j f1851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Cache f1852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Cache.Entry f1853c;
    String e;
    volatile AtomicBoolean h;
    ByteArrayOutputStream d = null;
    volatile Cancelable f = null;
    volatile boolean g = false;
    int i = 0;
    int j = 0;
    boolean k = false;
    boolean l = false;
    a m = null;

    e(j jVar, Cache cache, Cache.Entry entry) {
        this.f1852b = null;
        this.f1853c = null;
        this.e = "other";
        this.h = null;
        this.f1851a = jVar;
        this.h = jVar.d;
        this.f1852b = cache;
        this.f1853c = entry;
        this.e = jVar.f1867a.h().get(HttpConstant.F_REFER);
    }

    private Session b() {
        Session throwsException;
        SessionCenter sessionCenterA = a();
        HttpUrl httpUrlF = this.f1851a.f1867a.f();
        boolean zContainsNonDefaultPort = httpUrlF.containsNonDefaultPort();
        anetwork.channel.entity.g gVar = this.f1851a.f1867a;
        RequestStatistic requestStatistic = gVar.f1839b;
        if (gVar.f != 1 || !NetworkConfigCenter.isSpdyEnabled() || this.f1851a.f1867a.f1838a != 0 || zContainsNonDefaultPort) {
            return a(null, sessionCenterA, httpUrlF, zContainsNonDefaultPort);
        }
        HttpUrl httpUrlA = a(httpUrlF);
        try {
            throwsException = sessionCenterA.getThrowsException(httpUrlA, anet.channel.entity.c.f1577a, 0L);
        } catch (NoAvailStrategyException unused) {
            return a(null, sessionCenterA, httpUrlF, zContainsNonDefaultPort);
        } catch (Exception unused2) {
            throwsException = null;
        }
        if (throwsException == null) {
            ThreadPoolExecutorFactory.submitPriorityTask(new g(this, sessionCenterA, httpUrlA, requestStatistic, httpUrlF, zContainsNonDefaultPort), ThreadPoolExecutorFactory.Priority.NORMAL);
            return null;
        }
        ALog.i(TAG, "tryGetSession", this.f1851a.f1869c, "Session", throwsException);
        requestStatistic.spdyRequestSend = true;
        return throwsException;
    }

    private void c() {
        SessionCenter sessionCenterA = a();
        HttpUrl httpUrlF = this.f1851a.f1867a.f();
        boolean zContainsNonDefaultPort = httpUrlF.containsNonDefaultPort();
        anetwork.channel.entity.g gVar = this.f1851a.f1867a;
        RequestStatistic requestStatistic = gVar.f1839b;
        Request requestA = gVar.a();
        if (this.f1851a.f1867a.f != 1 || !NetworkConfigCenter.isSpdyEnabled() || this.f1851a.f1867a.f1838a != 0 || zContainsNonDefaultPort) {
            a(a(null, sessionCenterA, httpUrlF, zContainsNonDefaultPort), requestA);
            return;
        }
        sessionCenterA.asyncGet(a(httpUrlF), anet.channel.entity.c.f1577a, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL, new h(this, requestStatistic, System.currentTimeMillis(), requestA, sessionCenterA, httpUrlF, zContainsNonDefaultPort));
    }

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        this.g = true;
        if (this.f != null) {
            this.f.cancel();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.g) {
            return;
        }
        RequestStatistic requestStatistic = this.f1851a.f1867a.f1839b;
        requestStatistic.f_refer = this.e;
        if (!NetworkStatusHelper.isConnected()) {
            if (NetworkConfigCenter.isRequestDelayRetryForNoNetwork() && requestStatistic.statusCode != -200) {
                requestStatistic.statusCode = -200;
                ThreadPoolExecutorFactory.submitScheduledTask(new f(this), 1000L, TimeUnit.MILLISECONDS);
                return;
            }
            if (ALog.isPrintLog(2)) {
                ALog.i(TAG, "network unavailable", this.f1851a.f1869c, "NetworkStatus", NetworkStatusHelper.getStatus());
            }
            this.h.set(true);
            this.f1851a.a();
            requestStatistic.isDone.set(true);
            requestStatistic.statusCode = -200;
            requestStatistic.msg = ErrorConstant.getErrMsg(-200);
            requestStatistic.rspEnd = System.currentTimeMillis();
            this.f1851a.f1868b.onFinish(new DefaultFinishEvent(-200, (String) null, this.f1851a.f1867a.a()));
            return;
        }
        if (!NetworkConfigCenter.isBgRequestForbidden() || !GlobalAppRuntimeInfo.isAppBackground() || AppLifecycle.lastEnterBackgroundTime <= 0 || AppLifecycle.isGoingForeground || System.currentTimeMillis() - AppLifecycle.lastEnterBackgroundTime <= NetworkConfigCenter.getBgForbidRequestThreshold() || NetworkConfigCenter.isUrlInWhiteList(this.f1851a.f1867a.f()) || NetworkConfigCenter.isBizInWhiteList(this.f1851a.f1867a.a().getBizId()) || this.f1851a.f1867a.a().isAllowRequestInBg()) {
            if (ALog.isPrintLog(2)) {
                j jVar = this.f1851a;
                ALog.i(TAG, "exec request", jVar.f1869c, "retryTimes", Integer.valueOf(jVar.f1867a.f1838a));
            }
            if (NetworkConfigCenter.isGetSessionAsyncEnable()) {
                c();
                return;
            }
            try {
                Session sessionB = b();
                if (sessionB == null) {
                    return;
                }
                a(sessionB, this.f1851a.f1867a.a());
                return;
            } catch (Exception e) {
                ALog.e(TAG, "send request failed.", this.f1851a.f1869c, e, new Object[0]);
                return;
            }
        }
        this.h.set(true);
        this.f1851a.a();
        if (ALog.isPrintLog(2)) {
            j jVar2 = this.f1851a;
            ALog.i(TAG, "request forbidden in background", jVar2.f1869c, "url", jVar2.f1867a.f());
        }
        requestStatistic.isDone.set(true);
        requestStatistic.statusCode = -205;
        requestStatistic.msg = ErrorConstant.getErrMsg(-205);
        requestStatistic.rspEnd = System.currentTimeMillis();
        this.f1851a.f1868b.onFinish(new DefaultFinishEvent(-205, (String) null, this.f1851a.f1867a.a()));
        ExceptionStatistic exceptionStatistic = new ExceptionStatistic(-205, null, "rt");
        exceptionStatistic.host = this.f1851a.f1867a.f().host();
        exceptionStatistic.url = this.f1851a.f1867a.g();
        AppMonitor.getInstance().commitStat(exceptionStatistic);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map<String, List<String>> f1855b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List<ByteArray> f1856c = new ArrayList();

        a(int i, Map<String, List<String>> map) {
            this.f1854a = i;
            this.f1855b = map;
        }

        void a() {
            Iterator<ByteArray> it = this.f1856c.iterator();
            while (it.hasNext()) {
                it.next().recycle();
            }
        }

        int a(Callback callback, int i) {
            callback.onResponseCode(this.f1854a, this.f1855b);
            Iterator<ByteArray> it = this.f1856c.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                callback.onDataReceiveSize(i2, i, it.next());
                i2++;
            }
            return i2;
        }
    }

    private HttpUrl a(HttpUrl httpUrl) {
        HttpUrl httpUrl2;
        String str = this.f1851a.f1867a.h().get(HttpConstant.X_HOST_CNAME);
        return (TextUtils.isEmpty(str) || (httpUrl2 = HttpUrl.parse(httpUrl.urlString().replaceFirst(httpUrl.host(), str))) == null) ? httpUrl : httpUrl2;
    }

    private SessionCenter a() {
        String strA = this.f1851a.f1867a.a(RequestConstant.APPKEY);
        if (TextUtils.isEmpty(strA)) {
            return SessionCenter.getInstance();
        }
        ENV env = ENV.ONLINE;
        String strA2 = this.f1851a.f1867a.a(RequestConstant.ENVIRONMENT);
        if (RequestConstant.ENV_PRE.equalsIgnoreCase(strA2)) {
            env = ENV.PREPARE;
        } else if (RequestConstant.ENV_TEST.equalsIgnoreCase(strA2)) {
            env = ENV.TEST;
        }
        if (env != NetworkSdkSetting.CURRENT_ENV) {
            NetworkSdkSetting.CURRENT_ENV = env;
            SessionCenter.switchEnvironment(env);
        }
        Config config = Config.getConfig(strA, env);
        if (config == null) {
            config = new Config.Builder().setAppkey(strA).setEnv(env).setAuthCode(this.f1851a.f1867a.a(RequestConstant.AUTH_CODE)).build();
        }
        return SessionCenter.getInstance(config);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Session a(Session session, SessionCenter sessionCenter, HttpUrl httpUrl, boolean z) {
        anetwork.channel.entity.g gVar = this.f1851a.f1867a;
        RequestStatistic requestStatistic = gVar.f1839b;
        if (session == null && gVar.e() && !z && !NetworkStatusHelper.isProxy()) {
            session = sessionCenter.get(httpUrl, anet.channel.entity.c.f1578b, 0L);
        }
        if (session == null) {
            ALog.i(TAG, "create HttpSession with local DNS", this.f1851a.f1869c, new Object[0]);
            session = new anet.channel.session.d(GlobalAppRuntimeInfo.getContext(), new anet.channel.entity.a(StringUtils.concatString(httpUrl.scheme(), HttpConstant.SCHEME_SPLIT, httpUrl.host()), this.f1851a.f1869c, null));
        }
        if (requestStatistic.spdyRequestSend) {
            requestStatistic.degraded = 1;
        }
        ALog.i(TAG, "tryGetHttpSession", this.f1851a.f1869c, "Session", session);
        return session;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Request a(Request request) {
        Request.Builder builderNewBuilder;
        if (this.f1851a.f1867a.i()) {
            String cookie = CookieManager.getCookie(this.f1851a.f1867a.g());
            if (TextUtils.isEmpty(cookie)) {
                builderNewBuilder = null;
            } else {
                builderNewBuilder = request.newBuilder();
                String str = request.getHeaders().get("Cookie");
                if (!TextUtils.isEmpty(str)) {
                    cookie = StringUtils.concatString(str, "; ", cookie);
                }
                builderNewBuilder.addHeader("Cookie", cookie);
            }
        }
        if (this.f1853c != null) {
            if (builderNewBuilder == null) {
                builderNewBuilder = request.newBuilder();
            }
            String str2 = this.f1853c.etag;
            if (str2 != null) {
                builderNewBuilder.addHeader("If-None-Match", str2);
            }
            long j = this.f1853c.lastModified;
            if (j > 0) {
                builderNewBuilder.addHeader("If-Modified-Since", anetwork.channel.cache.a.a(j));
            }
        }
        if (this.f1851a.f1867a.f1838a == 0 && "weex".equalsIgnoreCase(this.e)) {
            if (builderNewBuilder == null) {
                builderNewBuilder = request.newBuilder();
            }
            builderNewBuilder.setReadTimeout(3000);
        }
        return builderNewBuilder == null ? request : builderNewBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Session session, Request request) {
        if (session == null || this.g) {
            return;
        }
        Request requestA = a(request);
        RequestStatistic requestStatistic = this.f1851a.f1867a.f1839b;
        requestStatistic.reqStart = System.currentTimeMillis();
        this.f = session.request(requestA, new i(this, requestA, requestStatistic));
    }
}
