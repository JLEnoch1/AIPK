package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.b;
import com.google.android.gms.common.internal.d;
import com.google.android.gms.common.internal.e;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class rf2 implements a.f, ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f25905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f25906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final ComponentName f25907c;
    private final Context d;
    private final j20 e;
    private final Handler f;
    private final jm2 g;

    @Nullable
    private IBinder h;
    private boolean i;

    @Nullable
    private String j;

    @Nullable
    private String k;

    @WorkerThread
    private final void p() {
        if (Thread.currentThread() != this.f.getLooper().getThread()) {
            throw new IllegalStateException("This method should only run on the NonGmsServiceBrokerClient's handler thread.");
        }
    }

    @Override // com.google.android.gms.common.api.a.f
    @WorkerThread
    public final void a(@NonNull String str) {
        p();
        this.j = str;
        disconnect();
    }

    @Override // com.google.android.gms.common.api.a.f
    @NonNull
    public final String c() {
        String str = this.f25905a;
        if (str != null) {
            return str;
        }
        mz2.k(this.f25907c);
        return this.f25907c.getPackageName();
    }

    @Override // com.google.android.gms.common.api.a.f
    @WorkerThread
    public final void d(@NonNull b.c cVar) {
        p();
        String.valueOf(this.h);
        if (isConnected()) {
            try {
                a("connect() called when already connected");
            } catch (Exception unused) {
            }
        }
        try {
            Intent intent = new Intent();
            ComponentName componentName = this.f25907c;
            if (componentName != null) {
                intent.setComponent(componentName);
            } else {
                intent.setPackage(this.f25905a).setAction(this.f25906b);
            }
            boolean zBindService = this.d.bindService(intent, this, d.a());
            this.i = zBindService;
            if (!zBindService) {
                this.h = null;
                this.g.b(new ConnectionResult(16));
            }
            String.valueOf(this.h);
        } catch (SecurityException e) {
            this.i = false;
            this.h = null;
            throw e;
        }
    }

    @Override // com.google.android.gms.common.api.a.f
    @WorkerThread
    public final void disconnect() {
        p();
        String.valueOf(this.h);
        try {
            this.d.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        this.i = false;
        this.h = null;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final boolean e() {
        return false;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final boolean f() {
        return false;
    }

    final /* synthetic */ void g() {
        this.i = false;
        this.h = null;
        this.e.onConnectionSuspended(1);
    }

    @Override // com.google.android.gms.common.api.a.f
    @NonNull
    public final Set<Scope> h() {
        return Collections.emptySet();
    }

    @Override // com.google.android.gms.common.api.a.f
    public final void i(@Nullable e eVar, @Nullable Set<Scope> set) {
    }

    @Override // com.google.android.gms.common.api.a.f
    @WorkerThread
    public final boolean isConnected() {
        p();
        return this.h != null;
    }

    @Override // com.google.android.gms.common.api.a.f
    @WorkerThread
    public final boolean isConnecting() {
        p();
        return this.i;
    }

    @Override // com.google.android.gms.common.api.a.f
    public final void j(@NonNull b.e eVar) {
    }

    @Override // com.google.android.gms.common.api.a.f
    public final int k() {
        return 0;
    }

    @Override // com.google.android.gms.common.api.a.f
    @NonNull
    public final Feature[] l() {
        return new Feature[0];
    }

    @Override // com.google.android.gms.common.api.a.f
    @Nullable
    public final String m() {
        return this.j;
    }

    final /* synthetic */ void n(IBinder iBinder) {
        this.i = false;
        this.h = iBinder;
        String.valueOf(iBinder);
        this.e.a(new Bundle());
    }

    public final void o(@Nullable String str) {
        this.k = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName componentName, @NonNull final IBinder iBinder) {
        this.f.post(new Runnable() { // from class: in5
            @Override // java.lang.Runnable
            public final void run() {
                this.f22286a.n(iBinder);
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NonNull ComponentName componentName) {
        this.f.post(new Runnable() { // from class: hn5
            @Override // java.lang.Runnable
            public final void run() {
                this.f21955a.g();
            }
        });
    }
}
