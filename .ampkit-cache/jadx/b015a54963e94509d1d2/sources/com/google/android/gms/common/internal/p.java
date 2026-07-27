package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import defpackage.n86;

/* JADX INFO: loaded from: classes3.dex */
final class p extends n86 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ b f10511b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(b bVar, Looper looper) {
        super(looper);
        this.f10511b = bVar;
    }

    private static final void a(Message message) {
        q qVar = (q) message.obj;
        qVar.b();
        qVar.e();
    }

    private static final boolean b(Message message) {
        int i = message.what;
        return i == 2 || i == 1 || i == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f10511b.C.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i = message.what;
        if ((i == 1 || i == 7 || ((i == 4 && !this.f10511b.p()) || message.what == 5)) && !this.f10511b.isConnecting()) {
            a(message);
            return;
        }
        int i2 = message.what;
        if (i2 == 4) {
            this.f10511b.z = new ConnectionResult(message.arg2);
            if (b.b0(this.f10511b)) {
                b bVar = this.f10511b;
                if (!bVar.A) {
                    bVar.c0(3, null);
                    return;
                }
            }
            b bVar2 = this.f10511b;
            ConnectionResult connectionResult = bVar2.z != null ? bVar2.z : new ConnectionResult(8);
            this.f10511b.p.a(connectionResult);
            this.f10511b.G(connectionResult);
            return;
        }
        if (i2 == 5) {
            b bVar3 = this.f10511b;
            ConnectionResult connectionResult2 = bVar3.z != null ? bVar3.z : new ConnectionResult(8);
            this.f10511b.p.a(connectionResult2);
            this.f10511b.G(connectionResult2);
            return;
        }
        if (i2 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult3 = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.f10511b.p.a(connectionResult3);
            this.f10511b.G(connectionResult3);
            return;
        }
        if (i2 == 6) {
            this.f10511b.c0(5, null);
            b bVar4 = this.f10511b;
            if (bVar4.u != null) {
                bVar4.u.onConnectionSuspended(message.arg2);
            }
            this.f10511b.H(message.arg2);
            b.a0(this.f10511b, 5, 1, null);
            return;
        }
        if (i2 == 2 && !this.f10511b.isConnected()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((q) message.obj).c();
            return;
        }
        Log.wtf("GmsClient", "Don't know how to handle message: " + message.what, new Exception());
    }
}
