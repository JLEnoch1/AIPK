package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import defpackage.mz2;
import defpackage.on6;
import defpackage.wk6;

/* JADX INFO: loaded from: classes3.dex */
final class z implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a0 f10522a;

    /* synthetic */ z(a0 a0Var, on6 on6Var) {
        this.f10522a = a0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.f10522a.f) {
                wk6 wk6Var = (wk6) message.obj;
                y yVar = (y) this.f10522a.f.get(wk6Var);
                if (yVar != null && yVar.i()) {
                    if (yVar.j()) {
                        yVar.g("GmsClientSupervisor");
                    }
                    this.f10522a.f.remove(wk6Var);
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        synchronized (this.f10522a.f) {
            wk6 wk6Var2 = (wk6) message.obj;
            y yVar2 = (y) this.f10522a.f.get(wk6Var2);
            if (yVar2 != null && yVar2.a() == 3) {
                Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback " + String.valueOf(wk6Var2), new Exception());
                ComponentName componentNameB = yVar2.b();
                if (componentNameB == null) {
                    componentNameB = wk6Var2.a();
                }
                if (componentNameB == null) {
                    String strC = wk6Var2.c();
                    mz2.k(strC);
                    componentNameB = new ComponentName(strC, "unknown");
                }
                yVar2.onServiceDisconnected(componentNameB);
            }
        }
        return true;
    }
}
