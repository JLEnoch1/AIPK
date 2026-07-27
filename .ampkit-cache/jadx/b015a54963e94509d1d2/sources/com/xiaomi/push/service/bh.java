package com.xiaomi.push.service;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
class bh implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ServiceClient f19785a;

    bh(ServiceClient serviceClient) {
        this.f19785a = serviceClient;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f19785a) {
            this.f19785a.f978b = new Messenger(iBinder);
            this.f19785a.f979b = false;
            Iterator it = this.f19785a.f976a.iterator();
            while (it.hasNext()) {
                try {
                    this.f19785a.f978b.send((Message) it.next());
                } catch (RemoteException e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                }
            }
            this.f19785a.f976a.clear();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f19785a.f978b = null;
        this.f19785a.f979b = false;
    }
}
