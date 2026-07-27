package com.huawei.hms.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class g implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f12465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f12466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f12467c;

    public g(h hVar, Bundle bundle, Context context) {
        this.f12467c = hVar;
        this.f12465a = bundle;
        this.f12466b = context;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HMSLog.i("RemoteService", "remote service onConnected");
        this.f12467c.f12469b = new Messenger(iBinder);
        Message messageObtain = Message.obtain();
        messageObtain.setData(this.f12465a);
        try {
            this.f12467c.f12469b.send(messageObtain);
        } catch (RemoteException unused) {
            HMSLog.i("RemoteService", "remote service message send failed");
        }
        HMSLog.i("RemoteService", "remote service unbindservice");
        this.f12466b.unbindService(this.f12467c.f12468a);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        HMSLog.i("RemoteService", "remote service onDisconnected");
        this.f12467c.f12469b = null;
    }
}
