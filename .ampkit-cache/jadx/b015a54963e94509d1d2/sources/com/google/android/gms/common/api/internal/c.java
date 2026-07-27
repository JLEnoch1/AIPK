package com.google.android.gms.common.api.internal;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.collection.ArraySet;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.Task1;
import defpackage.ct3;
import defpackage.dt3;
import defpackage.fi0;
import defpackage.h93;
import defpackage.ip5;
import defpackage.jn5;
import defpackage.kn5;
import defpackage.np3;
import defpackage.ns3;
import defpackage.pb;
import defpackage.ro5;
import defpackage.to5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes3.dex */
public class c implements Handler.Callback {

    @NonNull
    public static final Status p = new Status(4, "Sign-out occurred while this API call was in progress.");
    private static final Status q = new Status(4, "The user must be signed in to make this API call.");
    private static final Object r = new Object();

    @Nullable
    @GuardedBy("lock")
    private static c s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private TelemetryData f10366c;

    @Nullable
    private dt3 d;
    private final Context e;
    private final com.google.android.gms.common.a f;
    private final ro5 g;

    @NotOnlyInitialized
    private final Handler n;
    private volatile boolean o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f10364a = ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10365b = false;
    private final AtomicInteger h = new AtomicInteger(1);
    private final AtomicInteger i = new AtomicInteger(0);
    private final Map j = new ConcurrentHashMap(5, 0.75f, 1);

    @Nullable
    @GuardedBy("lock")
    private m k = null;

    @GuardedBy("lock")
    private final Set l = new ArraySet();
    private final Set m = new ArraySet();

    private c(Context context, Looper looper, com.google.android.gms.common.a aVar) {
        this.o = true;
        this.e = context;
        ip5 ip5Var = new ip5(looper, this);
        this.n = ip5Var;
        this.f = aVar;
        this.g = new ro5(aVar);
        if (fi0.a(context)) {
            this.o = false;
        }
        ip5Var.sendMessage(ip5Var.obtainMessage(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status f(pb pbVar, ConnectionResult connectionResult) {
        return new Status(connectionResult, "API: " + pbVar.b() + " is not available on this device. Connection failed with: " + String.valueOf(connectionResult));
    }

    @ResultIgnorabilityUnspecified
    @WorkerThread
    private final t g(com.google.android.gms.common.api.b bVar) {
        Map map = this.j;
        pb pbVarD = bVar.d();
        t tVar = (t) map.get(pbVarD);
        if (tVar == null) {
            tVar = new t(this, bVar);
            this.j.put(pbVarD, tVar);
        }
        if (tVar.c()) {
            this.m.add(pbVarD);
        }
        tVar.E();
        return tVar;
    }

    @WorkerThread
    private final dt3 h() {
        if (this.d == null) {
            this.d = ct3.a(this.e);
        }
        return this.d;
    }

    @WorkerThread
    private final void i() {
        TelemetryData telemetryData = this.f10366c;
        if (telemetryData != null) {
            if (telemetryData.q() > 0 || d()) {
                h().a(telemetryData);
            }
            this.f10366c = null;
        }
    }

    private final void j(ns3 ns3Var, int i, com.google.android.gms.common.api.b bVar) {
        y yVarA;
        if (i == 0 || (yVarA = y.a(this, i, bVar.d())) == null) {
            return;
        }
        Task1 task1A = ns3Var.a();
        final Handler handler = this.n;
        handler.getClass();
        task1A.c(new Executor() { // from class: vm5
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, yVarA);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public static c t(@NonNull Context context) {
        c cVar;
        synchronized (r) {
            if (s == null) {
                s = new c(context.getApplicationContext(), com.google.android.gms.common.internal.d.c().getLooper(), com.google.android.gms.common.a.m());
            }
            cVar = s;
        }
        return cVar;
    }

    public final void B(@NonNull com.google.android.gms.common.api.b bVar, int i, @NonNull b bVar2) {
        this.n.sendMessage(this.n.obtainMessage(4, new jn5(new f0(i, bVar2), this.i.get(), bVar)));
    }

    public final void C(@NonNull com.google.android.gms.common.api.b bVar, int i, @NonNull h hVar, @NonNull ns3 ns3Var, @NonNull np3 np3Var) {
        j(ns3Var, hVar.d(), bVar);
        this.n.sendMessage(this.n.obtainMessage(4, new jn5(new h0(i, hVar, ns3Var, np3Var), this.i.get(), bVar)));
    }

    final void D(MethodInvocation methodInvocation, int i, long j, int i2) {
        this.n.sendMessage(this.n.obtainMessage(18, new z(methodInvocation, i, j, i2)));
    }

    public final void E(@NonNull ConnectionResult connectionResult, int i) {
        if (e(connectionResult, i)) {
            return;
        }
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(5, i, 0, connectionResult));
    }

    public final void F() {
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void G(@NonNull com.google.android.gms.common.api.b bVar) {
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(7, bVar));
    }

    public final void a(@NonNull m mVar) {
        synchronized (r) {
            if (this.k != mVar) {
                this.k = mVar;
                this.l.clear();
            }
            this.l.addAll(mVar.s());
        }
    }

    final void b(@NonNull m mVar) {
        synchronized (r) {
            if (this.k == mVar) {
                this.k = null;
                this.l.clear();
            }
        }
    }

    @WorkerThread
    final boolean d() {
        if (this.f10365b) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationA = h93.b().a();
        if (rootTelemetryConfigurationA != null && !rootTelemetryConfigurationA.A()) {
            return false;
        }
        int iA = this.g.a(this.e, 203400000);
        return iA == -1 || iA == 0;
    }

    @ResultIgnorabilityUnspecified
    final boolean e(ConnectionResult connectionResult, int i) {
        return this.f.w(this.e, connectionResult, i);
    }

    @Override // android.os.Handler.Callback
    @WorkerThread
    public final boolean handleMessage(@NonNull Message message) {
        int i = message.what;
        long j = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        t tVar = null;
        switch (i) {
            case 1:
                if (true == ((Boolean) message.obj).booleanValue()) {
                    j = ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
                }
                this.f10364a = j;
                this.n.removeMessages(12);
                for (pb pbVar : this.j.keySet()) {
                    Handler handler = this.n;
                    handler.sendMessageDelayed(handler.obtainMessage(12, pbVar), this.f10364a);
                }
                return true;
            case 2:
                to5 to5Var = (to5) message.obj;
                Iterator it = to5Var.a().iterator();
                while (true) {
                    if (it.hasNext()) {
                        pb pbVar2 = (pb) it.next();
                        t tVar2 = (t) this.j.get(pbVar2);
                        if (tVar2 == null) {
                            to5Var.b(pbVar2, new ConnectionResult(13), null);
                        } else if (tVar2.P()) {
                            to5Var.b(pbVar2, ConnectionResult.e, tVar2.v().c());
                        } else {
                            ConnectionResult connectionResultT = tVar2.t();
                            if (connectionResultT != null) {
                                to5Var.b(pbVar2, connectionResultT, null);
                            } else {
                                tVar2.J(to5Var);
                                tVar2.E();
                            }
                        }
                    }
                }
                return true;
            case 3:
                for (t tVar3 : this.j.values()) {
                    tVar3.D();
                    tVar3.E();
                }
                return true;
            case 4:
            case 8:
            case 13:
                jn5 jn5Var = (jn5) message.obj;
                t tVarG = (t) this.j.get(jn5Var.f23133c.d());
                if (tVarG == null) {
                    tVarG = g(jn5Var.f23133c);
                }
                if (!tVarG.c() || this.i.get() == jn5Var.f23132b) {
                    tVarG.F(jn5Var.f23131a);
                } else {
                    jn5Var.f23131a.a(p);
                    tVarG.L();
                }
                return true;
            case 5:
                int i2 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator it2 = this.j.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        t tVar4 = (t) it2.next();
                        if (tVar4.r() == i2) {
                            tVar = tVar4;
                        }
                    }
                }
                if (tVar == null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i2 + " while trying to fail enqueued calls.", new Exception());
                } else if (connectionResult.q() == 13) {
                    tVar.g(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f.e(connectionResult.q()) + ": " + connectionResult.w()));
                } else {
                    tVar.g(f(tVar.f10426c, connectionResult));
                }
                return true;
            case 6:
                if (this.e.getApplicationContext() instanceof Application) {
                    a.c((Application) this.e.getApplicationContext());
                    a.b().a(new o(this));
                    if (!a.b().e(true)) {
                        this.f10364a = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
                    }
                }
                return true;
            case 7:
                g((com.google.android.gms.common.api.b) message.obj);
                return true;
            case 9:
                if (this.j.containsKey(message.obj)) {
                    ((t) this.j.get(message.obj)).K();
                }
                return true;
            case 10:
                Iterator it3 = this.m.iterator();
                while (it3.hasNext()) {
                    t tVar5 = (t) this.j.remove((pb) it3.next());
                    if (tVar5 != null) {
                        tVar5.L();
                    }
                }
                this.m.clear();
                return true;
            case 11:
                if (this.j.containsKey(message.obj)) {
                    ((t) this.j.get(message.obj)).M();
                }
                return true;
            case 12:
                if (this.j.containsKey(message.obj)) {
                    ((t) this.j.get(message.obj)).d();
                }
                return true;
            case 14:
                n nVar = (n) message.obj;
                pb pbVarA = nVar.a();
                if (this.j.containsKey(pbVarA)) {
                    nVar.b().setResult(Boolean.valueOf(((t) this.j.get(pbVarA)).q(false)));
                } else {
                    nVar.b().setResult(Boolean.FALSE);
                }
                return true;
            case 15:
                u uVar = (u) message.obj;
                if (this.j.containsKey(uVar.f10427a)) {
                    t.B((t) this.j.get(uVar.f10427a), uVar);
                }
                return true;
            case 16:
                u uVar2 = (u) message.obj;
                if (this.j.containsKey(uVar2.f10427a)) {
                    t.C((t) this.j.get(uVar2.f10427a), uVar2);
                }
                return true;
            case 17:
                i();
                return true;
            case 18:
                z zVar = (z) message.obj;
                if (zVar.f10441c == 0) {
                    h().a(new TelemetryData(zVar.f10440b, Arrays.asList(zVar.f10439a)));
                } else {
                    TelemetryData telemetryData = this.f10366c;
                    if (telemetryData != null) {
                        List listW = telemetryData.w();
                        if (telemetryData.q() != zVar.f10440b || (listW != null && listW.size() >= zVar.d)) {
                            this.n.removeMessages(17);
                            i();
                        } else {
                            this.f10366c.A(zVar.f10439a);
                        }
                    }
                    if (this.f10366c == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(zVar.f10439a);
                        this.f10366c = new TelemetryData(zVar.f10440b, arrayList);
                        Handler handler2 = this.n;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), zVar.f10441c);
                    }
                }
                return true;
            case 19:
                this.f10365b = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i);
                return false;
        }
    }

    public final int k() {
        return this.h.getAndIncrement();
    }

    @Nullable
    final t s(pb pbVar) {
        return (t) this.j.get(pbVar);
    }

    @NonNull
    public final Task1 v(@NonNull com.google.android.gms.common.api.b bVar, @NonNull f fVar, @NonNull i iVar, @NonNull Runnable runnable) {
        ns3 ns3Var = new ns3();
        j(ns3Var, fVar.e(), bVar);
        this.n.sendMessage(this.n.obtainMessage(8, new jn5(new g0(new kn5(fVar, iVar, runnable), ns3Var), this.i.get(), bVar)));
        return ns3Var.a();
    }

    @NonNull
    public final Task1 w(@NonNull com.google.android.gms.common.api.b bVar, @NonNull d.a aVar, int i) {
        ns3 ns3Var = new ns3();
        j(ns3Var, i, bVar);
        this.n.sendMessage(this.n.obtainMessage(13, new jn5(new i0(aVar, ns3Var), this.i.get(), bVar)));
        return ns3Var.a();
    }
}
