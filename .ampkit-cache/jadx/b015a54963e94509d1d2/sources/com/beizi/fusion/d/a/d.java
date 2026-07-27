package com.beizi.fusion.d.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.beizi.fusion.d.a.b;
import com.beizi.fusion.d.b.c;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.beizi.fusion.d.b.c f7234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ServiceConnection f7235b = new ServiceConnection() { // from class: com.beizi.fusion.d.a.d.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            d.this.f7234a = new c.a.C0154a(iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f7236c;

    public d(Context context) {
        this.f7236c = context;
    }

    public void a(b.a aVar) {
        com.beizi.fusion.d.b.c cVar;
        this.f7236c.getPackageName();
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        if (!this.f7236c.bindService(intent, this.f7235b, 1) || (cVar = this.f7234a) == null) {
            return;
        }
        String strA = cVar.a();
        if (aVar != null) {
            aVar.a(strA);
        }
    }
}
