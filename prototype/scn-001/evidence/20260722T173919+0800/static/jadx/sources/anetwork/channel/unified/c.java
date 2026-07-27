package anetwork.channel.unified;

import anet.channel.RequestCb;
import anet.channel.bytes.ByteArray;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anet.channel.util.HttpHelper;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cookie.CookieManager;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class c implements RequestCb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f1848a;

    c(b bVar) {
        this.f1848a = bVar;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z) {
        if (this.f1848a.f1847c.d.get()) {
            return;
        }
        b.b(this.f1848a);
        if (this.f1848a.f1847c.f1868b != null) {
            this.f1848a.f1847c.f1868b.onDataReceiveSize(this.f1848a.e, this.f1848a.d, byteArray);
        }
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i, String str, RequestStatistic requestStatistic) {
        if (this.f1848a.f1847c.d.getAndSet(true)) {
            return;
        }
        if (ALog.isPrintLog(2)) {
            ALog.i("anet.DegradeTask", "[onFinish]", this.f1848a.f1847c.f1869c, "code", Integer.valueOf(i), "msg", str);
        }
        this.f1848a.f1847c.a();
        requestStatistic.isDone.set(true);
        if (this.f1848a.f1847c.f1868b != null) {
            this.f1848a.f1847c.f1868b.onFinish(new DefaultFinishEvent(i, str, this.f1848a.f));
        }
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i, Map<String, List<String>> map) {
        if (this.f1848a.f1847c.d.get()) {
            return;
        }
        this.f1848a.f1847c.a();
        CookieManager.setCookie(this.f1848a.f1847c.f1867a.g(), map);
        this.f1848a.d = HttpHelper.parseContentLength(map);
        if (this.f1848a.f1847c.f1868b != null) {
            this.f1848a.f1847c.f1868b.onResponseCode(i, map);
        }
    }
}
