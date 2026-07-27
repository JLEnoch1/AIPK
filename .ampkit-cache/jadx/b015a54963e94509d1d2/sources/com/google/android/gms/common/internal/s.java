package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.VisibleForTesting;
import defpackage.jf1;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class s implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ b f10518b;

    public s(b bVar, int i) {
        this.f10518b = bVar;
        this.f10517a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        b bVar = this.f10518b;
        if (iBinder == null) {
            b.X(bVar, 16);
            return;
        }
        synchronized (bVar.n) {
            b bVar2 = this.f10518b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            bVar2.o = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof jf1)) ? new n(iBinder) : (jf1) iInterfaceQueryLocalInterface;
        }
        this.f10518b.Y(0, null, this.f10517a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f10518b.n) {
            this.f10518b.o = null;
        }
        b bVar = this.f10518b;
        int i = this.f10517a;
        Handler handler = bVar.l;
        handler.sendMessage(handler.obtainMessage(6, i, 1));
    }
}
