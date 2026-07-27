package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
class ar implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ an f19227a;

    ar(an anVar) {
        this.f19227a = anVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f19227a) {
            this.f19227a.f213a = new Messenger(iBinder);
            this.f19227a.f19222c = false;
            Iterator it = this.f19227a.f216a.iterator();
            while (it.hasNext()) {
                try {
                    this.f19227a.f213a.send((Message) it.next());
                } catch (RemoteException e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                }
            }
            this.f19227a.f216a.clear();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f19227a.f213a = null;
        this.f19227a.f19222c = false;
    }
}
