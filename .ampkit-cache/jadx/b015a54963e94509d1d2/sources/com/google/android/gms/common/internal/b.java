package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.huawei.hms.api.HuaweiApiClientImpl;
import defpackage.h93;
import defpackage.jf1;
import defpackage.mz2;
import defpackage.wk6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b<T extends IInterface> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f10498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10499c;
    private int d;
    private long e;

    @VisibleForTesting
    b0 g;
    private final Context h;
    private final Looper i;
    private final com.google.android.gms.common.internal.d j;
    private final com.google.android.gms.common.b k;
    final Handler l;

    @Nullable
    @GuardedBy("serviceBrokerLock")
    private jf1 o;

    @NonNull
    @VisibleForTesting
    protected c p;

    @Nullable
    @GuardedBy("lock")
    private IInterface q;

    @Nullable
    @GuardedBy("lock")
    private s s;

    @Nullable
    private final a u;

    @Nullable
    private final InterfaceC0446b v;
    private final int w;

    @Nullable
    private final String x;

    @Nullable
    private volatile String y;
    private static final Feature[] E = new Feature[0];

    @NonNull
    public static final String[] D = {"service_esmobile", "service_googleme"};

    @Nullable
    private volatile String f = null;
    private final Object m = new Object();
    private final Object n = new Object();
    private final ArrayList r = new ArrayList();

    @GuardedBy("lock")
    private int t = 1;

    @Nullable
    private ConnectionResult z = null;
    private boolean A = false;

    @Nullable
    private volatile zzk B = null;

    @NonNull
    @VisibleForTesting
    protected AtomicInteger C = new AtomicInteger(0);

    public interface a {
        void a(@Nullable Bundle bundle);

        void onConnectionSuspended(int i);
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.b$b, reason: collision with other inner class name */
    public interface InterfaceC0446b {
        void b(@NonNull ConnectionResult connectionResult);
    }

    public interface c {
        void a(@NonNull ConnectionResult connectionResult);
    }

    protected class d implements c {
        public d() {
        }

        @Override // com.google.android.gms.common.internal.b.c
        public final void a(@NonNull ConnectionResult connectionResult) {
            if (connectionResult.E()) {
                b bVar = b.this;
                bVar.i(null, bVar.x());
            } else if (b.this.v != null) {
                b.this.v.b(connectionResult);
            }
        }
    }

    public interface e {
        void a();
    }

    @VisibleForTesting
    protected b(@NonNull Context context, @NonNull Looper looper, @NonNull com.google.android.gms.common.internal.d dVar, @NonNull com.google.android.gms.common.b bVar, int i, @Nullable a aVar, @Nullable InterfaceC0446b interfaceC0446b, @Nullable String str) {
        mz2.l(context, "Context must not be null");
        this.h = context;
        mz2.l(looper, "Looper must not be null");
        this.i = looper;
        mz2.l(dVar, "Supervisor must not be null");
        this.j = dVar;
        mz2.l(bVar, "API availability must not be null");
        this.k = bVar;
        this.l = new p(this, looper);
        this.w = i;
        this.u = aVar;
        this.v = interfaceC0446b;
        this.x = str;
    }

    static /* bridge */ /* synthetic */ void W(b bVar, zzk zzkVar) {
        bVar.B = zzkVar;
        if (bVar.M()) {
            ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzkVar.d;
            h93.b().c(connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.F());
        }
    }

    static /* bridge */ /* synthetic */ void X(b bVar, int i) {
        int i2;
        int i3;
        synchronized (bVar.m) {
            i2 = bVar.t;
        }
        if (i2 == 3) {
            bVar.A = true;
            i3 = 5;
        } else {
            i3 = 4;
        }
        Handler handler = bVar.l;
        handler.sendMessage(handler.obtainMessage(i3, bVar.C.get(), 16));
    }

    static /* bridge */ /* synthetic */ boolean a0(b bVar, int i, int i2, IInterface iInterface) {
        synchronized (bVar.m) {
            if (bVar.t != i) {
                return false;
            }
            bVar.c0(i2, iInterface);
            return true;
        }
    }

    static /* bridge */ /* synthetic */ boolean b0(b bVar) {
        if (bVar.A || TextUtils.isEmpty(bVar.z()) || TextUtils.isEmpty(bVar.w())) {
            return false;
        }
        try {
            Class.forName(bVar.z());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0(int i, @Nullable IInterface iInterface) {
        b0 b0Var;
        mz2.a((i == 4) == (iInterface != null));
        synchronized (this.m) {
            this.t = i;
            this.q = iInterface;
            if (i == 1) {
                s sVar = this.s;
                if (sVar != null) {
                    com.google.android.gms.common.internal.d dVar = this.j;
                    String strB = this.g.b();
                    mz2.k(strB);
                    dVar.e(strB, this.g.a(), 4225, sVar, R(), this.g.c());
                    this.s = null;
                }
            } else if (i == 2 || i == 3) {
                s sVar2 = this.s;
                if (sVar2 != null && (b0Var = this.g) != null) {
                    Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + b0Var.b() + " on " + b0Var.a());
                    com.google.android.gms.common.internal.d dVar2 = this.j;
                    String strB2 = this.g.b();
                    mz2.k(strB2);
                    dVar2.e(strB2, this.g.a(), 4225, sVar2, R(), this.g.c());
                    this.C.incrementAndGet();
                }
                s sVar3 = new s(this, this.C.get());
                this.s = sVar3;
                b0 b0Var2 = (this.t != 3 || w() == null) ? new b0(B(), A(), false, 4225, D()) : new b0(getContext().getPackageName(), w(), true, 4225, false);
                this.g = b0Var2;
                if (b0Var2.c() && k() < 17895000) {
                    throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.g.b())));
                }
                com.google.android.gms.common.internal.d dVar3 = this.j;
                String strB3 = this.g.b();
                mz2.k(strB3);
                if (!dVar3.f(new wk6(strB3, this.g.a(), 4225, this.g.c()), sVar3, R(), s())) {
                    Log.w("GmsClient", "unable to connect to service: " + this.g.b() + " on " + this.g.a());
                    Y(16, null, this.C.get());
                }
            } else if (i == 4) {
                mz2.k(iInterface);
                F(iInterface);
            }
        }
    }

    @NonNull
    protected abstract String A();

    @NonNull
    protected String B() {
        return "com.google.android.gms";
    }

    @Nullable
    public ConnectionTelemetryConfiguration C() {
        zzk zzkVar = this.B;
        if (zzkVar == null) {
            return null;
        }
        return zzkVar.d;
    }

    protected boolean D() {
        return k() >= 211700000;
    }

    public boolean E() {
        return this.B != null;
    }

    @CallSuper
    protected void F(@NonNull T t) {
        this.f10499c = System.currentTimeMillis();
    }

    @CallSuper
    protected void G(@NonNull ConnectionResult connectionResult) {
        this.d = connectionResult.q();
        this.e = System.currentTimeMillis();
    }

    @CallSuper
    protected void H(int i) {
        this.f10497a = i;
        this.f10498b = System.currentTimeMillis();
    }

    protected void I(int i, @Nullable IBinder iBinder, @Nullable Bundle bundle, int i2) {
        this.l.sendMessage(this.l.obtainMessage(1, i2, -1, new t(this, i, iBinder, bundle)));
    }

    public boolean J() {
        return false;
    }

    public void K(@NonNull String str) {
        this.y = str;
    }

    public void L(int i) {
        this.l.sendMessage(this.l.obtainMessage(6, this.C.get(), i));
    }

    public boolean M() {
        return false;
    }

    @NonNull
    protected final String R() {
        String str = this.x;
        return str == null ? this.h.getClass().getName() : str;
    }

    protected final void Y(int i, @Nullable Bundle bundle, int i2) {
        this.l.sendMessage(this.l.obtainMessage(7, i2, -1, new u(this, i, null)));
    }

    public void a(@NonNull String str) {
        this.f = str;
        disconnect();
    }

    @NonNull
    public String c() {
        b0 b0Var;
        if (!isConnected() || (b0Var = this.g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return b0Var.a();
    }

    public void d(@NonNull c cVar) {
        mz2.l(cVar, "Connection progress callbacks cannot be null.");
        this.p = cVar;
        c0(2, null);
    }

    public void disconnect() {
        this.C.incrementAndGet();
        synchronized (this.r) {
            int size = this.r.size();
            for (int i = 0; i < size; i++) {
                ((q) this.r.get(i)).d();
            }
            this.r.clear();
        }
        synchronized (this.n) {
            this.o = null;
        }
        c0(1, null);
    }

    public boolean e() {
        return true;
    }

    public boolean f() {
        return false;
    }

    @NonNull
    public final Context getContext() {
        return this.h;
    }

    @WorkerThread
    public void i(@Nullable com.google.android.gms.common.internal.e eVar, @NonNull Set<Scope> set) {
        Bundle bundleV = v();
        String str = this.y;
        int i = com.google.android.gms.common.b.f10447a;
        Scope[] scopeArr = GetServiceRequest.o;
        Bundle bundle = new Bundle();
        int i2 = this.w;
        Feature[] featureArr = GetServiceRequest.p;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i2, i, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.d = this.h.getPackageName();
        getServiceRequest.g = bundleV;
        if (set != null) {
            getServiceRequest.f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (f()) {
            Account accountQ = q();
            if (accountQ == null) {
                accountQ = new Account(HuaweiApiClientImpl.DEFAULT_ACCOUNT, "com.google");
            }
            getServiceRequest.h = accountQ;
            if (eVar != null) {
                getServiceRequest.e = eVar.asBinder();
            }
        } else if (J()) {
            getServiceRequest.h = q();
        }
        getServiceRequest.i = E;
        getServiceRequest.j = r();
        if (M()) {
            getServiceRequest.m = true;
        }
        try {
            synchronized (this.n) {
                jf1 jf1Var = this.o;
                if (jf1Var != null) {
                    jf1Var.k0(new r(this, this.C.get()), getServiceRequest);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            L(3);
        } catch (RemoteException e3) {
            e = e3;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            I(8, null, null, this.C.get());
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            I(8, null, null, this.C.get());
        }
    }

    public boolean isConnected() {
        boolean z;
        synchronized (this.m) {
            z = this.t == 4;
        }
        return z;
    }

    public boolean isConnecting() {
        boolean z;
        synchronized (this.m) {
            int i = this.t;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    public void j(@NonNull e eVar) {
        eVar.a();
    }

    public int k() {
        return com.google.android.gms.common.b.f10447a;
    }

    @Nullable
    public final Feature[] l() {
        zzk zzkVar = this.B;
        if (zzkVar == null) {
            return null;
        }
        return zzkVar.f10534b;
    }

    @Nullable
    public String m() {
        return this.f;
    }

    protected final void n() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    @Nullable
    protected abstract T o(@NonNull IBinder iBinder);

    protected boolean p() {
        return false;
    }

    @Nullable
    public Account q() {
        return null;
    }

    @NonNull
    public Feature[] r() {
        return E;
    }

    @Nullable
    protected Executor s() {
        return null;
    }

    @Nullable
    public Bundle t() {
        return null;
    }

    public int u() {
        return this.w;
    }

    @NonNull
    protected Bundle v() {
        return new Bundle();
    }

    @Nullable
    protected String w() {
        return null;
    }

    @NonNull
    protected Set<Scope> x() {
        return Collections.emptySet();
    }

    @NonNull
    public final T y() throws DeadObjectException {
        T t;
        synchronized (this.m) {
            if (this.t == 5) {
                throw new DeadObjectException();
            }
            n();
            t = (T) this.q;
            mz2.l(t, "Client is connected but service is null");
        }
        return t;
    }

    @NonNull
    protected abstract String z();
}
