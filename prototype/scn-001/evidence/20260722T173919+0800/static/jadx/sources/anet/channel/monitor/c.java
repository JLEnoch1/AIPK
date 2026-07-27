package anet.channel.monitor;

import anet.channel.status.NetworkStatusHelper;

/* JADX INFO: loaded from: classes.dex */
class c implements NetworkStatusHelper.INetworkStatusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f1614a;

    c(b bVar) {
        this.f1614a = bVar;
    }

    @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
    public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
        this.f1614a.n.a();
        b.f = 0L;
        this.f1614a.d();
    }
}
