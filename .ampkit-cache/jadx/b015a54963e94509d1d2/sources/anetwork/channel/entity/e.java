package anetwork.channel.entity;

import android.os.RemoteException;
import anet.channel.bytes.ByteArray;
import anetwork.channel.aidl.DefaultProgressEvent;
import anetwork.channel.aidl.ParcelableNetworkListener;
import anetwork.channel.aidl.adapter.ParcelableInputStreamImpl;

/* JADX INFO: loaded from: classes.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f1832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ByteArray f1833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f1834c;
    final /* synthetic */ ParcelableNetworkListener d;
    final /* synthetic */ c e;

    e(c cVar, int i, ByteArray byteArray, int i2, ParcelableNetworkListener parcelableNetworkListener) {
        this.e = cVar;
        this.f1832a = i;
        this.f1833b = byteArray;
        this.f1834c = i2;
        this.d = parcelableNetworkListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.e.d) {
                try {
                    if (this.e.f1828c == null) {
                        this.e.f1828c = new ParcelableInputStreamImpl();
                        this.e.f1828c.init(this.e.e, this.f1834c);
                        this.e.f1828c.write(this.f1833b);
                        this.d.onInputStreamGet(this.e.f1828c);
                    } else {
                        this.e.f1828c.write(this.f1833b);
                    }
                } catch (Exception unused) {
                    if (this.e.f1828c == null) {
                    } else {
                        this.e.f1828c.close();
                    }
                }
            } else {
                this.d.onDataReceived(new DefaultProgressEvent(this.f1832a, this.f1833b.getDataLength(), this.f1834c, this.f1833b.getBuffer()));
            }
        } catch (RemoteException unused2) {
        }
    }
}
