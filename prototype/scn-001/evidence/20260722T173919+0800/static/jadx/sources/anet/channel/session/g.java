package anet.channel.session;

import anet.channel.RequestCb;
import anet.channel.bytes.ByteArray;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anet.channel.util.HttpHelper;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class g implements RequestCb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f1652a;

    g(f fVar) {
        this.f1652a = fVar;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z) {
        this.f1652a.f1650b.onDataReceive(byteArray, z);
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i, String str, RequestStatistic requestStatistic) {
        if (i <= 0 && i != -204) {
            this.f1652a.d.handleCallbacks(2, new anet.channel.entity.b(2, 0, "Http connect fail"));
        }
        this.f1652a.f1650b.onFinish(i, str, requestStatistic);
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i, Map<String, List<String>> map) {
        ALog.i("awcn.HttpSession", "", this.f1652a.f1649a.getSeq(), "httpStatusCode", Integer.valueOf(i));
        ALog.i("awcn.HttpSession", "", this.f1652a.f1649a.getSeq(), "response headers", map);
        this.f1652a.f1650b.onResponseCode(i, map);
        this.f1652a.f1651c.serverRT = HttpHelper.parseServerRT(map);
        f fVar = this.f1652a;
        fVar.d.handleResponseCode(fVar.f1649a, i);
        f fVar2 = this.f1652a;
        fVar2.d.handleResponseHeaders(fVar2.f1649a, map);
    }
}
