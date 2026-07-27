package anet.channel.detect;

import anet.channel.RequestCb;
import anet.channel.bytes.ByteArray;
import anet.channel.statist.HorseRaceStat;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class i implements RequestCb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f1547a;

    i(h hVar) {
        this.f1547a = hVar;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z) {
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i, String str, RequestStatistic requestStatistic) {
        ALog.i("anet.HorseRaceDetector", "LongLinkTask request finish", this.f1547a.f1546c, HiAnalyticsConstant.HaKey.BI_KEY_RESULT, Integer.valueOf(i), "msg", str);
        if (this.f1547a.f1544a.reqErrorCode == 0) {
            this.f1547a.f1544a.reqErrorCode = i;
        } else {
            HorseRaceStat horseRaceStat = this.f1547a.f1544a;
            horseRaceStat.reqRet = horseRaceStat.reqErrorCode == 200 ? 1 : 0;
        }
        HorseRaceStat horseRaceStat2 = this.f1547a.f1544a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        h hVar = this.f1547a;
        horseRaceStat2.reqTime = (jCurrentTimeMillis - hVar.f1545b) + hVar.f1544a.connTime;
        synchronized (this.f1547a.f1544a) {
            this.f1547a.f1544a.notify();
        }
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i, Map<String, List<String>> map) {
        this.f1547a.f1544a.reqErrorCode = i;
    }
}
