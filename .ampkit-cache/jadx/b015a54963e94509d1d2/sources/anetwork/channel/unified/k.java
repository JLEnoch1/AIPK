package anetwork.channel.unified;

import android.os.Looper;
import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.request.Request;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.Cache;
import anetwork.channel.cache.CacheManager;
import anetwork.channel.config.NetworkConfigCenter;
import anetwork.channel.interceptor.Callback;
import anetwork.channel.interceptor.Interceptor;
import anetwork.channel.interceptor.InterceptorManager;
import anetwork.channel.util.RequestConstant;
import com.umeng.analytics.pro.cj;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import xyz.adscope.common.network.cookie.db.Field;

/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected j f1870a;

    class a implements Interceptor.Chain {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Request f1873c;
        private Callback d;

        a(int i, Request request, Callback callback) {
            this.f1872b = i;
            this.f1873c = request;
            this.d = callback;
        }

        @Override // anetwork.channel.interceptor.Interceptor.Chain
        public Callback callback() {
            return this.d;
        }

        @Override // anetwork.channel.interceptor.Interceptor.Chain
        public Future proceed(Request request, Callback callback) {
            if (k.this.f1870a.d.get()) {
                ALog.i("anet.UnifiedRequestTask", "request canneled or timeout in processing interceptor", request.getSeq(), new Object[0]);
                return null;
            }
            if (this.f1872b < InterceptorManager.getSize()) {
                return InterceptorManager.getInterceptor(this.f1872b).intercept(k.this.new a(this.f1872b + 1, request, callback));
            }
            k.this.f1870a.f1867a.a(request);
            k.this.f1870a.f1868b = callback;
            Cache cache = NetworkConfigCenter.isHttpCacheEnable() ? CacheManager.getCache(k.this.f1870a.f1867a.g(), k.this.f1870a.f1867a.h()) : null;
            j jVar = k.this.f1870a;
            jVar.e = cache != null ? new anetwork.channel.unified.a(jVar, cache) : new e(jVar, null, null);
            k.this.f1870a.e.run();
            k.this.c();
            return null;
        }

        @Override // anetwork.channel.interceptor.Interceptor.Chain
        public Request request() {
            return this.f1873c;
        }
    }

    public k(anetwork.channel.entity.g gVar, anetwork.channel.entity.c cVar) {
        cVar.a(gVar.e);
        this.f1870a = new j(gVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.f1870a.f = ThreadPoolExecutorFactory.submitScheduledTask(new n(this), this.f1870a.f1867a.b(), TimeUnit.MILLISECONDS);
    }

    void b() {
        if (this.f1870a.d.compareAndSet(false, true)) {
            ALog.e("anet.UnifiedRequestTask", "task cancelled", this.f1870a.f1869c, Field.URL, this.f1870a.f1867a.f().simpleUrlString());
            RequestStatistic requestStatistic = this.f1870a.f1867a.f1839b;
            if (requestStatistic.isDone.compareAndSet(false, true)) {
                requestStatistic.ret = 2;
                requestStatistic.statusCode = -204;
                requestStatistic.msg = ErrorConstant.getErrMsg(-204);
                requestStatistic.rspEnd = System.currentTimeMillis();
                AppMonitor.getInstance().commitStat(new ExceptionStatistic(-204, null, requestStatistic, null));
                if (requestStatistic.recDataSize > 102400) {
                    anet.channel.monitor.b.a().a(requestStatistic.sendStart, requestStatistic.rspEnd, requestStatistic.recDataSize);
                }
            }
            this.f1870a.b();
            this.f1870a.a();
            this.f1870a.f1868b.onFinish(new DefaultFinishEvent(-204, (String) null, this.f1870a.f1867a.a()));
        }
    }

    public Future a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f1870a.f1867a.f1839b.reqServiceTransmissionEnd = jCurrentTimeMillis;
        this.f1870a.f1867a.f1839b.start = jCurrentTimeMillis;
        anetwork.channel.entity.g gVar = this.f1870a.f1867a;
        gVar.f1839b.isReqSync = gVar.c();
        this.f1870a.f1867a.f1839b.isReqMain = Looper.myLooper() == Looper.getMainLooper();
        try {
            anetwork.channel.entity.g gVar2 = this.f1870a.f1867a;
            gVar2.f1839b.netReqStart = Long.valueOf(gVar2.a(RequestConstant.KEY_REQ_START)).longValue();
        } catch (Exception unused) {
        }
        String strA = this.f1870a.f1867a.a(RequestConstant.KEY_TRACE_ID);
        if (!TextUtils.isEmpty(strA)) {
            this.f1870a.f1867a.f1839b.traceId = strA;
        }
        String strA2 = this.f1870a.f1867a.a(RequestConstant.KEY_REQ_PROCESS);
        anetwork.channel.entity.g gVar3 = this.f1870a.f1867a;
        RequestStatistic requestStatistic = gVar3.f1839b;
        requestStatistic.process = strA2;
        requestStatistic.pTraceId = gVar3.a(RequestConstant.KEY_PARENT_TRACE_ID);
        String str = "[traceId:" + strA + "]" + cj.r;
        j jVar = this.f1870a;
        ALog.e("anet.UnifiedRequestTask", str, jVar.f1869c, "bizId", jVar.f1867a.a().getBizId(), "processFrom", strA2, "url", this.f1870a.f1867a.g());
        if (!NetworkConfigCenter.isUrlInDegradeList(this.f1870a.f1867a.f())) {
            ThreadPoolExecutorFactory.submitPriorityTask(new m(this), ThreadPoolExecutorFactory.Priority.HIGH);
            return new d(this);
        }
        b bVar = new b(this.f1870a);
        this.f1870a.e = bVar;
        bVar.f1845a = new anet.channel.request.b(ThreadPoolExecutorFactory.submitBackupTask(new l(this)), this.f1870a.f1867a.a().getSeq());
        c();
        return new d(this);
    }
}
