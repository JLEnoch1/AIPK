package anet.channel.strategy;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
class k implements Comparator<IPConnStrategy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ StrategyList f1716a;

    k(StrategyList strategyList) {
        this.f1716a = strategyList;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(IPConnStrategy iPConnStrategy, IPConnStrategy iPConnStrategy2) {
        int i;
        int i2;
        ConnHistoryItem connHistoryItem = (ConnHistoryItem) this.f1716a.f1677b.get(Integer.valueOf(iPConnStrategy.getUniqueId()));
        ConnHistoryItem connHistoryItem2 = (ConnHistoryItem) this.f1716a.f1677b.get(Integer.valueOf(iPConnStrategy2.getUniqueId()));
        int iA = connHistoryItem.a();
        int iA2 = connHistoryItem2.a();
        if (iA != iA2) {
            return iA - iA2;
        }
        if (iPConnStrategy.f1664a != iPConnStrategy2.f1664a) {
            i = iPConnStrategy.f1664a;
            i2 = iPConnStrategy2.f1664a;
        } else {
            i = iPConnStrategy.protocol.isHttp;
            i2 = iPConnStrategy2.protocol.isHttp;
        }
        return i - i2;
    }
}
