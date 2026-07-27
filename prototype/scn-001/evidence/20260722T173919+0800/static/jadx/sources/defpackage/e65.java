package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class e65 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Messenger f20392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f20393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f20394c;

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.i("MessengerSrvConnection", "onServiceConnected");
        this.f20392a = new Messenger(iBinder);
        Message messageObtain = Message.obtain();
        messageObtain.setData(this.f20393b);
        try {
            this.f20392a.send(messageObtain);
        } catch (Exception e) {
            Log.e("MessengerSrvConnection", "message sending failed. " + e.getMessage());
        }
        Log.i("MessengerSrvConnection", "start unbind service.");
        try {
            this.f20394c.unbindService(this);
            Log.i("MessengerSrvConnection", "unbind service end.");
        } catch (Exception unused) {
            Log.e("MessengerSrvConnection", "unbind service failed.");
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Log.i("MessengerSrvConnection", "onServiceDisconnected");
        this.f20392a = null;
        this.f20393b = null;
        this.f20394c = null;
    }
}
