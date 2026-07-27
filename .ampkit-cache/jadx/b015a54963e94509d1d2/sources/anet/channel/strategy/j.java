package anet.channel.strategy;

import anet.channel.strategy.StrategyList;
import anet.channel.strategy.l;

/* JADX INFO: loaded from: classes.dex */
class j implements StrategyList.Predicate<IPConnStrategy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ l.a f1713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ConnProtocol f1715c;
    final /* synthetic */ StrategyList d;

    j(StrategyList strategyList, l.a aVar, String str, ConnProtocol connProtocol) {
        this.d = strategyList;
        this.f1713a = aVar;
        this.f1714b = str;
        this.f1715c = connProtocol;
    }

    @Override // anet.channel.strategy.StrategyList.Predicate
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean apply(IPConnStrategy iPConnStrategy) {
        return iPConnStrategy.getPort() == this.f1713a.f1717a && iPConnStrategy.getIp().equals(this.f1714b) && iPConnStrategy.protocol.equals(this.f1715c);
    }
}
