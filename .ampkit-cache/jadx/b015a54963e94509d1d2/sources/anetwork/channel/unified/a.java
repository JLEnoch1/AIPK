package anetwork.channel.unified;

import anet.channel.bytes.ByteArray;
import anet.channel.request.Request;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anet.channel.util.HttpConstant;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.Cache;
import anetwork.channel.interceptor.Callback;
import xyz.adscope.common.network.cookie.db.Field;

/* JADX INFO: loaded from: classes.dex */
public class a implements IUnifiedTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j f1842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Cache f1843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f1844c = false;

    public a(j jVar, Cache cache) {
        this.f1842a = null;
        this.f1843b = null;
        this.f1842a = jVar;
        this.f1843b = cache;
    }

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        this.f1844c = true;
        this.f1842a.f1867a.f1839b.ret = 2;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zEquals;
        Cache.Entry entry;
        if (this.f1844c) {
            return;
        }
        anetwork.channel.entity.g gVar = this.f1842a.f1867a;
        RequestStatistic requestStatistic = gVar.f1839b;
        if (this.f1843b != null) {
            String strG = gVar.g();
            Request requestA = this.f1842a.f1867a.a();
            String str = requestA.getHeaders().get("Cache-Control");
            boolean zEquals2 = "no-store".equals(str);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (zEquals2) {
                this.f1843b.remove(strG);
                zEquals = false;
                entry = null;
            } else {
                zEquals = "no-cache".equals(str);
                entry = this.f1843b.get(strG);
                if (ALog.isPrintLog(2)) {
                    String str2 = this.f1842a.f1869c;
                    Object[] objArr = new Object[8];
                    objArr[0] = "hit";
                    objArr[1] = Boolean.valueOf(entry != null);
                    objArr[2] = "cost";
                    objArr[3] = Long.valueOf(requestStatistic.cacheTime);
                    objArr[4] = "length";
                    objArr[5] = Integer.valueOf(entry != null ? entry.data.length : 0);
                    objArr[6] = "key";
                    objArr[7] = strG;
                    ALog.i("anet.CacheTask", "read cache", str2, objArr);
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            requestStatistic.cacheTime = jCurrentTimeMillis2 - jCurrentTimeMillis;
            if (entry == null || zEquals || !entry.isFresh()) {
                if (this.f1844c) {
                    return;
                }
                e eVar = new e(this.f1842a, zEquals2 ? null : this.f1843b, entry);
                this.f1842a.e = eVar;
                eVar.run();
                return;
            }
            if (this.f1842a.d.compareAndSet(false, true)) {
                this.f1842a.a();
                requestStatistic.ret = 1;
                requestStatistic.statusCode = 200;
                requestStatistic.msg = HttpConstant.SUCCESS;
                requestStatistic.protocolType = "cache";
                requestStatistic.rspEnd = jCurrentTimeMillis2;
                requestStatistic.processTime = jCurrentTimeMillis2 - requestStatistic.start;
                if (ALog.isPrintLog(2)) {
                    j jVar = this.f1842a;
                    ALog.i("anet.CacheTask", "hit fresh cache", jVar.f1869c, Field.URL, jVar.f1867a.f().urlString());
                }
                this.f1842a.f1868b.onResponseCode(200, entry.responseHeaders);
                Callback callback = this.f1842a.f1868b;
                byte[] bArr = entry.data;
                callback.onDataReceiveSize(1, bArr.length, ByteArray.wrap(bArr));
                this.f1842a.f1868b.onFinish(new DefaultFinishEvent(200, HttpConstant.SUCCESS, requestA));
            }
        }
    }
}
