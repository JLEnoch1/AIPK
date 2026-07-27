package anetwork.channel.unified;

import android.support.v4.media.session.PlaybackStateCompat;
import anet.channel.RequestCb;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.flow.FlowStat;
import anet.channel.flow.NetworkAnalysis;
import anet.channel.request.Request;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpHelper;
import anet.channel.util.HttpUrl;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.Cache;
import anetwork.channel.config.NetworkConfigCenter;
import anetwork.channel.cookie.CookieManager;
import anetwork.channel.interceptor.Callback;
import anetwork.channel.unified.e;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
class i implements RequestCb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Request f1864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ RequestStatistic f1865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ e f1866c;

    i(e eVar, Request request, RequestStatistic requestStatistic) {
        this.f1866c = eVar;
        this.f1864a = request;
        this.f1865b = requestStatistic;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z) {
        if (this.f1866c.h.get()) {
            return;
        }
        e eVar = this.f1866c;
        if (eVar.j == 0) {
            ALog.i(e.TAG, "[onDataReceive] receive first data chunk!", eVar.f1851a.f1869c, new Object[0]);
        }
        if (z) {
            ALog.i(e.TAG, "[onDataReceive] receive last data chunk!", this.f1866c.f1851a.f1869c, new Object[0]);
        }
        e eVar2 = this.f1866c;
        int i = eVar2.j + 1;
        eVar2.j = i;
        try {
            e.a aVar = eVar2.m;
            if (aVar != null) {
                aVar.f1856c.add(byteArray);
                if (this.f1865b.recDataSize > PlaybackStateCompat.ACTION_PREPARE_FROM_URI || z) {
                    e eVar3 = this.f1866c;
                    eVar3.j = eVar3.m.a(eVar3.f1851a.f1868b, eVar3.i);
                    e eVar4 = this.f1866c;
                    eVar4.k = true;
                    eVar4.l = eVar4.j > 1;
                    eVar4.m = null;
                }
            } else {
                eVar2.f1851a.f1868b.onDataReceiveSize(i, eVar2.i, byteArray);
                this.f1866c.l = true;
            }
            ByteArrayOutputStream byteArrayOutputStream = this.f1866c.d;
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.write(byteArray.getBuffer(), 0, byteArray.getDataLength());
                if (z) {
                    String strG = this.f1866c.f1851a.f1867a.g();
                    e eVar5 = this.f1866c;
                    eVar5.f1853c.data = eVar5.d.toByteArray();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    e eVar6 = this.f1866c;
                    eVar6.f1852b.put(strG, eVar6.f1853c);
                    ALog.i(e.TAG, "write cache", this.f1866c.f1851a.f1869c, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "size", Integer.valueOf(this.f1866c.f1853c.data.length), "key", strG);
                }
            }
        } catch (Exception e) {
            ALog.w(e.TAG, "[onDataReceive] error.", this.f1866c.f1851a.f1869c, e, new Object[0]);
        }
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i, String str, RequestStatistic requestStatistic) {
        String strValueOf;
        DefaultFinishEvent defaultFinishEvent;
        if (this.f1866c.h.getAndSet(true)) {
            return;
        }
        int i2 = 3;
        if (ALog.isPrintLog(2)) {
            ALog.i(e.TAG, "[onFinish]", this.f1866c.f1851a.f1869c, "code", Integer.valueOf(i), "msg", str);
        }
        if (i < 0) {
            try {
                if (this.f1866c.f1851a.f1867a.d()) {
                    e eVar = this.f1866c;
                    if (!eVar.k && !eVar.l) {
                        ALog.e(e.TAG, "clear response buffer and retry", eVar.f1851a.f1869c, new Object[0]);
                        e.a aVar = this.f1866c.m;
                        if (aVar != null) {
                            if (!aVar.f1856c.isEmpty()) {
                                i2 = 4;
                            }
                            requestStatistic.roaming = i2;
                            this.f1866c.m.a();
                            this.f1866c.m = null;
                        }
                        if (this.f1866c.f1851a.f1867a.f1838a == 0) {
                            requestStatistic.firstProtocol = requestStatistic.protocolType;
                            requestStatistic.firstErrorCode = requestStatistic.tnetErrorCode != 0 ? requestStatistic.tnetErrorCode : i;
                        }
                        this.f1866c.f1851a.f1867a.k();
                        this.f1866c.f1851a.d = new AtomicBoolean();
                        e eVar2 = this.f1866c;
                        j jVar = eVar2.f1851a;
                        jVar.e = new e(jVar, eVar2.f1852b, eVar2.f1853c);
                        if (requestStatistic.tnetErrorCode != 0) {
                            strValueOf = i + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + requestStatistic.protocolType + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + requestStatistic.tnetErrorCode;
                            requestStatistic.tnetErrorCode = 0;
                        } else {
                            strValueOf = String.valueOf(i);
                        }
                        requestStatistic.appendErrorTrace(strValueOf);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        requestStatistic.retryCostTime += jCurrentTimeMillis - requestStatistic.start;
                        requestStatistic.start = jCurrentTimeMillis;
                        ThreadPoolExecutorFactory.submitPriorityTask(this.f1866c.f1851a.e, ThreadPoolExecutorFactory.Priority.HIGH);
                        return;
                    }
                    requestStatistic.msg += ":回调后触发重试";
                    e eVar3 = this.f1866c;
                    if (eVar3.l) {
                        requestStatistic.roaming = 2;
                    } else if (eVar3.k) {
                        requestStatistic.roaming = 1;
                    }
                    ALog.e(e.TAG, "Cannot retry request after onHeader/onDataReceived callback!", eVar3.f1851a.f1869c, new Object[0]);
                }
            } catch (Exception unused) {
                return;
            }
        }
        e eVar4 = this.f1866c;
        e.a aVar2 = eVar4.m;
        if (aVar2 != null) {
            aVar2.a(eVar4.f1851a.f1868b, eVar4.i);
        }
        this.f1866c.f1851a.a();
        requestStatistic.isDone.set(true);
        if (this.f1866c.f1851a.f1867a.j() && requestStatistic.contentLength != 0 && requestStatistic.contentLength != requestStatistic.rspBodyDeflateSize) {
            requestStatistic.ret = 0;
            i = ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH;
            requestStatistic.statusCode = ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH;
            str = ErrorConstant.getErrMsg(ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH);
            requestStatistic.msg = str;
            e eVar5 = this.f1866c;
            ALog.e(e.TAG, "received data length not match with content-length", eVar5.f1851a.f1869c, "content-length", Integer.valueOf(eVar5.i), "recDataLength", Long.valueOf(requestStatistic.rspBodyDeflateSize));
            ExceptionStatistic exceptionStatistic = new ExceptionStatistic(ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH, str, "rt");
            exceptionStatistic.url = this.f1866c.f1851a.f1867a.g();
            AppMonitor.getInstance().commitStat(exceptionStatistic);
        }
        if (i != 304 || this.f1866c.f1853c == null) {
            defaultFinishEvent = new DefaultFinishEvent(i, str, this.f1864a);
        } else {
            requestStatistic.protocolType = "cache";
            defaultFinishEvent = new DefaultFinishEvent(200, str, this.f1864a);
        }
        this.f1866c.f1851a.f1868b.onFinish(defaultFinishEvent);
        if (i >= 0) {
            anet.channel.monitor.b.a().a(requestStatistic.sendStart, requestStatistic.rspEnd, requestStatistic.rspHeadDeflateSize + requestStatistic.rspBodyDeflateSize);
        } else {
            requestStatistic.netType = NetworkStatusHelper.getNetworkSubType();
        }
        NetworkAnalysis.getInstance().commitFlow(new FlowStat(this.f1866c.e, requestStatistic));
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i, Map<String, List<String>> map) {
        String singleHeaderFieldByKey;
        if (this.f1866c.h.get()) {
            return;
        }
        if (ALog.isPrintLog(2)) {
            ALog.i(e.TAG, "onResponseCode", this.f1864a.getSeq(), "code", Integer.valueOf(i));
            ALog.i(e.TAG, "onResponseCode", this.f1864a.getSeq(), "headers", map);
        }
        if (HttpHelper.checkRedirect(this.f1864a, i) && (singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(map, "Location")) != null) {
            HttpUrl httpUrl = HttpUrl.parse(singleHeaderFieldByKey);
            if (httpUrl != null) {
                if (this.f1866c.h.compareAndSet(false, true)) {
                    httpUrl.lockScheme();
                    this.f1866c.f1851a.f1867a.a(httpUrl);
                    this.f1866c.f1851a.d = new AtomicBoolean();
                    j jVar = this.f1866c.f1851a;
                    jVar.e = new e(jVar, null, null);
                    this.f1865b.recordRedirect(i, httpUrl.simpleUrlString());
                    this.f1865b.locationUrl = singleHeaderFieldByKey;
                    ThreadPoolExecutorFactory.submitPriorityTask(this.f1866c.f1851a.e, ThreadPoolExecutorFactory.Priority.HIGH);
                    return;
                }
                return;
            }
            ALog.e(e.TAG, "redirect url is invalid!", this.f1864a.getSeq(), "redirect url", singleHeaderFieldByKey);
        }
        try {
            this.f1866c.f1851a.a();
            CookieManager.setCookie(this.f1866c.f1851a.f1867a.g(), map);
            this.f1866c.i = HttpHelper.parseContentLength(map);
            String strG = this.f1866c.f1851a.f1867a.g();
            e eVar = this.f1866c;
            Cache.Entry entry = eVar.f1853c;
            if (entry != null && i == 304) {
                entry.responseHeaders.putAll(map);
                Cache.Entry entryA = anetwork.channel.cache.a.a(map);
                if (entryA != null) {
                    long j = entryA.ttl;
                    Cache.Entry entry2 = this.f1866c.f1853c;
                    if (j > entry2.ttl) {
                        entry2.ttl = j;
                    }
                }
                e eVar2 = this.f1866c;
                eVar2.f1851a.f1868b.onResponseCode(200, eVar2.f1853c.responseHeaders);
                e eVar3 = this.f1866c;
                Callback callback = eVar3.f1851a.f1868b;
                byte[] bArr = eVar3.f1853c.data;
                callback.onDataReceiveSize(1, bArr.length, ByteArray.wrap(bArr));
                long jCurrentTimeMillis = System.currentTimeMillis();
                e eVar4 = this.f1866c;
                eVar4.f1852b.put(strG, eVar4.f1853c);
                ALog.i(e.TAG, "update cache", this.f1866c.f1851a.f1869c, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "key", strG);
                return;
            }
            if (eVar.f1852b != null) {
                if ("no-store".equals(HttpHelper.getSingleHeaderFieldByKey(map, "Cache-Control"))) {
                    this.f1866c.f1852b.remove(strG);
                } else {
                    e eVar5 = this.f1866c;
                    Cache.Entry entryA2 = anetwork.channel.cache.a.a(map);
                    eVar5.f1853c = entryA2;
                    if (entryA2 != null) {
                        HttpHelper.removeHeaderFiledByKey(map, "Cache-Control");
                        map.put("Cache-Control", Arrays.asList("no-store"));
                        e eVar6 = this.f1866c;
                        int i2 = this.f1866c.i;
                        if (i2 == 0) {
                            i2 = BmLocated.HALF_LEFT_TOP;
                        }
                        eVar6.d = new ByteArrayOutputStream(i2);
                    }
                }
            }
            map.put(HttpConstant.X_PROTOCOL, Arrays.asList(this.f1865b.protocolType));
            if (!"open".equalsIgnoreCase(HttpHelper.getSingleHeaderFieldByKey(map, HttpConstant.STREAMING_PARSER)) && NetworkConfigCenter.isResponseBufferEnable()) {
                e eVar7 = this.f1866c;
                if (eVar7.i <= 131072) {
                    eVar7.m = new e.a(i, map);
                    return;
                }
            }
            this.f1866c.f1851a.f1868b.onResponseCode(i, map);
            this.f1866c.k = true;
        } catch (Exception e) {
            ALog.w(e.TAG, "[onResponseCode] error.", this.f1866c.f1851a.f1869c, e, new Object[0]);
        }
    }
}
