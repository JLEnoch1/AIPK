package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.m20;
import defpackage.mz2;
import defpackage.n86;
import defpackage.wk6;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class a0 extends d {

    @GuardedBy("connectionStatus")
    private final HashMap f = new HashMap();
    private final Context g;
    private volatile Handler h;
    private final z i;
    private final m20 j;
    private final long k;
    private final long l;

    @Nullable
    private volatile Executor m;

    a0(Context context, Looper looper, @Nullable Executor executor) {
        z zVar = new z(this, null);
        this.i = zVar;
        this.g = context.getApplicationContext();
        this.h = new n86(looper, zVar);
        this.j = m20.a();
        this.k = PushUIConfig.dismissTime;
        this.l = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.m = executor;
    }

    @Override // com.google.android.gms.common.internal.d
    protected final void d(wk6 wk6Var, ServiceConnection serviceConnection, String str) {
        mz2.l(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f) {
            y yVar = (y) this.f.get(wk6Var);
            if (yVar == null) {
                throw new IllegalStateException("Nonexistent connection status for service config: " + wk6Var.toString());
            }
            if (!yVar.h(serviceConnection)) {
                throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + wk6Var.toString());
            }
            yVar.f(serviceConnection, str);
            if (yVar.i()) {
                this.h.sendMessageDelayed(this.h.obtainMessage(0, wk6Var), this.k);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.d
    protected final boolean f(wk6 wk6Var, ServiceConnection serviceConnection, String str, @Nullable Executor executor) {
        boolean zJ;
        mz2.l(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f) {
            y yVar = (y) this.f.get(wk6Var);
            if (executor == null) {
                executor = this.m;
            }
            if (yVar == null) {
                yVar = new y(this, wk6Var);
                yVar.d(serviceConnection, serviceConnection, str);
                yVar.e(str, executor);
                this.f.put(wk6Var, yVar);
            } else {
                this.h.removeMessages(0, wk6Var);
                if (yVar.h(serviceConnection)) {
                    throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + wk6Var.toString());
                }
                yVar.d(serviceConnection, serviceConnection, str);
                int iA = yVar.a();
                if (iA == 1) {
                    serviceConnection.onServiceConnected(yVar.b(), yVar.c());
                } else if (iA == 2) {
                    yVar.e(str, executor);
                }
            }
            zJ = yVar.j();
        }
        return zJ;
    }
}
