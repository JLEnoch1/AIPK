package com.taobao.accs.net;

import anet.channel.strategy.StrategyCenter;

/* JADX INFO: loaded from: classes5.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f17998a;

    i(h hVar) {
        this.f17998a = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        StrategyCenter.getInstance().saveData();
    }
}
