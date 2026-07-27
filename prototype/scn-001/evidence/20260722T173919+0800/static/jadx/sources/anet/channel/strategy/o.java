package anet.channel.strategy;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
final class o implements Comparator<StrategyCollection> {
    o() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(StrategyCollection strategyCollection, StrategyCollection strategyCollection2) {
        return strategyCollection.f1668b != strategyCollection2.f1668b ? (int) (strategyCollection.f1668b - strategyCollection2.f1668b) : strategyCollection.f1667a.compareTo(strategyCollection2.f1667a);
    }
}
