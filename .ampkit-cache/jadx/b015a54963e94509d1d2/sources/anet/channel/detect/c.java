package anet.channel.detect;

import android.text.TextUtils;
import android.util.Pair;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;

/* JADX INFO: loaded from: classes.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ RequestStatistic f1537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ExceptionDetector f1538b;

    c(ExceptionDetector exceptionDetector, RequestStatistic requestStatistic) {
        this.f1538b = exceptionDetector;
        this.f1537a = requestStatistic;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            RequestStatistic requestStatistic = this.f1537a;
            if (requestStatistic == null) {
                return;
            }
            if (!TextUtils.isEmpty(requestStatistic.ip) && this.f1537a.ret == 0) {
                if ("guide-acs.m.taobao.com".equalsIgnoreCase(this.f1537a.host)) {
                    this.f1538b.f1528b = this.f1537a.ip;
                } else if ("msgacs.m.taobao.com".equalsIgnoreCase(this.f1537a.host)) {
                    this.f1538b.f1529c = this.f1537a.ip;
                } else if ("gw.alicdn.com".equalsIgnoreCase(this.f1537a.host)) {
                    this.f1538b.d = this.f1537a.ip;
                }
            }
            if (!TextUtils.isEmpty(this.f1537a.url)) {
                this.f1538b.e.add(Pair.create(this.f1537a.url, Integer.valueOf(this.f1537a.statusCode)));
            }
            if (this.f1538b.c()) {
                this.f1538b.b();
            }
        } catch (Throwable th) {
            ALog.e("anet.ExceptionDetector", "network detect fail.", null, th, new Object[0]);
        }
    }
}
