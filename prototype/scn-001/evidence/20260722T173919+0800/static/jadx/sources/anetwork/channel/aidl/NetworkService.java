package anetwork.channel.aidl;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import anet.channel.util.ALog;
import anetwork.channel.aidl.IRemoteNetworkGetter;
import anetwork.channel.aidl.RemoteNetwork;
import anetwork.channel.degrade.DegradableNetworkDelegate;
import anetwork.channel.http.HttpNetworkDelegate;

/* JADX INFO: loaded from: classes.dex */
public class NetworkService extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RemoteNetwork.Stub f1780c = null;
    private RemoteNetwork.Stub d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    IRemoteNetworkGetter.Stub f1778a = new IRemoteNetworkGetter.Stub() { // from class: anetwork.channel.aidl.NetworkService.1
        @Override // anetwork.channel.aidl.IRemoteNetworkGetter
        public RemoteNetwork get(int i) throws RemoteException {
            return i == 1 ? NetworkService.this.f1780c : NetworkService.this.d;
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        this.f1779b = getApplicationContext();
        if (ALog.isPrintLog(2)) {
            ALog.i("anet.NetworkService", "onBind:" + intent.getAction(), null, new Object[0]);
        }
        this.f1780c = new DegradableNetworkDelegate(this.f1779b);
        this.d = new HttpNetworkDelegate(this.f1779b);
        if (IRemoteNetworkGetter.class.getName().equals(intent.getAction())) {
            return this.f1778a;
        }
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return 2;
    }
}
