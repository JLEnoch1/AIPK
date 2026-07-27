package com.taobao.accs.client;

import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: loaded from: classes5.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ GlobalClientInfo f17920a;

    d(GlobalClientInfo globalClientInfo) {
        this.f17920a = globalClientInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        GlobalClientInfo.f17914b = UtilityImpl.j(GlobalClientInfo.f17913a);
    }
}
