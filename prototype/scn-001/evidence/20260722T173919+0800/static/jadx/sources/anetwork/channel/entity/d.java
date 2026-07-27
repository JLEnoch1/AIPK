package anetwork.channel.entity;

import android.os.RemoteException;
import anetwork.channel.aidl.ParcelableHeader;
import anetwork.channel.aidl.ParcelableNetworkListener;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ParcelableNetworkListener f1829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f1830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Map f1831c;
    final /* synthetic */ c d;

    d(c cVar, ParcelableNetworkListener parcelableNetworkListener, int i, Map map) {
        this.d = cVar;
        this.f1829a = parcelableNetworkListener;
        this.f1830b = i;
        this.f1831c = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f1829a.onResponseCode(this.f1830b, new ParcelableHeader(this.f1830b, this.f1831c));
        } catch (RemoteException unused) {
        }
    }
}
