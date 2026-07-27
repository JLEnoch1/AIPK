package com.baidu.liantian.k;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.baidu.liantian.k.c;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.baidu.liantian.j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f3995a;

    @Override // com.baidu.liantian.j.b
    public final void a(Context context, com.baidu.liantian.j.c cVar) {
        a aVar = new a(context, cVar);
        this.f3995a = aVar;
        aVar.f3993c = new ServiceConnection() { // from class: com.baidu.liantian.k.a.1
            AnonymousClass1() {
            }

            @Override // android.content.ServiceConnection
            public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                a.this.f3992b = c.a.a(iBinder);
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                a.this.f3992b = null;
            }
        };
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        aVar.f3991a.bindService(intent, aVar.f3993c, 1);
    }

    @Override // com.baidu.liantian.j.b
    public final String b() {
        return this.f3995a.a();
    }
}
