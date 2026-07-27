package com.taobao.accs.messenger;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;

/* JADX INFO: loaded from: classes5.dex */
public class d implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f17971a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Messenger f17973c;
    private final String d;
    private final a e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17972b = 1;
    private final long f = System.currentTimeMillis();

    public d(Context context, String str, a aVar) {
        this.f17971a = context;
        this.d = str;
        this.e = aVar;
    }

    public void a(Intent intent) throws RemoteException {
        Message message = new Message();
        message.getData().putParcelable("intent", intent);
        this.f17973c.send(message);
    }

    public boolean b() {
        int i = this.f17972b;
        return i == 1 || i == 2;
    }

    public boolean c() {
        return this.f17972b == 1 && System.currentTimeMillis() - this.f > PushUIConfig.dismissTime;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f17971a.unbindService(this);
            this.f17972b = 0;
        } else {
            this.f17973c = new Messenger(iBinder);
            this.f17972b = 2;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.e.a(this.d, this);
        this.f17972b = 0;
        this.f17973c = null;
    }

    public boolean a() {
        return this.f17972b == 2;
    }
}
