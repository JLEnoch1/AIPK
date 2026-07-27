package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.api.internal.d;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.Cif;
import defpackage.ap5;
import defpackage.gn5;
import defpackage.kn5;
import defpackage.mz2;
import defpackage.ns3;
import defpackage.pb;
import defpackage.rl2;
import defpackage.rn5;
import defpackage.to5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements c.a, c.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotOnlyInitialized
    private final a.f f10425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pb f10426c;
    private final l d;
    private final int g;

    @Nullable
    private final rn5 h;
    private boolean i;
    final /* synthetic */ c m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f10424a = new LinkedList();
    private final Set e = new HashSet();
    private final Map f = new HashMap();
    private final List j = new ArrayList();

    @Nullable
    private ConnectionResult k = null;
    private int l = 0;

    @WorkerThread
    public t(c cVar, com.google.android.gms.common.api.b bVar) {
        this.m = cVar;
        a.f fVarT = bVar.t(cVar.n.getLooper(), this);
        this.f10425b = fVarT;
        this.f10426c = bVar.d();
        this.d = new l();
        this.g = bVar.s();
        if (fVarT.f()) {
            this.h = bVar.u(cVar.e, cVar.n);
        } else {
            this.h = null;
        }
    }

    static /* bridge */ /* synthetic */ void B(t tVar, u uVar) {
        if (tVar.j.contains(uVar) && !tVar.i) {
            if (tVar.f10425b.isConnected()) {
                tVar.i();
            } else {
                tVar.E();
            }
        }
    }

    static /* bridge */ /* synthetic */ void C(t tVar, u uVar) {
        Feature[] featureArrG;
        if (tVar.j.remove(uVar)) {
            tVar.m.n.removeMessages(15, uVar);
            tVar.m.n.removeMessages(16, uVar);
            Feature feature = uVar.f10428b;
            ArrayList arrayList = new ArrayList(tVar.f10424a.size());
            for (j0 j0Var : tVar.f10424a) {
                if ((j0Var instanceof gn5) && (featureArrG = ((gn5) j0Var).g(tVar)) != null && Cif.b(featureArrG, feature)) {
                    arrayList.add(j0Var);
                }
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                j0 j0Var2 = (j0) arrayList.get(i);
                tVar.f10424a.remove(j0Var2);
                j0Var2.b(new UnsupportedApiCallException(feature));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    @WorkerThread
    private final Feature e(@Nullable Feature[] featureArr) {
        if (featureArr != null && featureArr.length != 0) {
            Feature[] featureArrL = this.f10425b.l();
            if (featureArrL == null) {
                featureArrL = new Feature[0];
            }
            ArrayMap arrayMap = new ArrayMap(featureArrL.length);
            for (Feature feature : featureArrL) {
                arrayMap.put(feature.q(), Long.valueOf(feature.w()));
            }
            for (Feature feature2 : featureArr) {
                Long l = (Long) arrayMap.get(feature2.q());
                if (l == null || l.longValue() < feature2.w()) {
                    return feature2;
                }
            }
        }
        return null;
    }

    @WorkerThread
    private final void f(ConnectionResult connectionResult) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((to5) it.next()).b(this.f10426c, connectionResult, rl2.a(connectionResult, ConnectionResult.e) ? this.f10425b.c() : null);
        }
        this.e.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void g(Status status) {
        mz2.d(this.m.n);
        h(status, null, false);
    }

    @WorkerThread
    private final void h(@Nullable Status status, @Nullable Exception exc, boolean z) {
        mz2.d(this.m.n);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f10424a.iterator();
        while (it.hasNext()) {
            j0 j0Var = (j0) it.next();
            if (!z || j0Var.f10396a == 2) {
                if (status != null) {
                    j0Var.a(status);
                } else {
                    j0Var.b(exc);
                }
                it.remove();
            }
        }
    }

    @WorkerThread
    private final void i() {
        ArrayList arrayList = new ArrayList(this.f10424a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            j0 j0Var = (j0) arrayList.get(i);
            if (!this.f10425b.isConnected()) {
                return;
            }
            if (o(j0Var)) {
                this.f10424a.remove(j0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void j() {
        D();
        f(ConnectionResult.e);
        n();
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            kn5 kn5Var = (kn5) it.next();
            if (e(kn5Var.f23415a.c()) != null) {
                it.remove();
            } else {
                try {
                    kn5Var.f23415a.d(this.f10425b, new ns3<>());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    this.f10425b.a("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        i();
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void k(int i) {
        D();
        this.i = true;
        this.d.e(i, this.f10425b.m());
        pb pbVar = this.f10426c;
        c cVar = this.m;
        cVar.n.sendMessageDelayed(Message.obtain(cVar.n, 9, pbVar), PushUIConfig.dismissTime);
        pb pbVar2 = this.f10426c;
        c cVar2 = this.m;
        cVar2.n.sendMessageDelayed(Message.obtain(cVar2.n, 11, pbVar2), 120000L);
        this.m.g.c();
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            ((kn5) it.next()).f23417c.run();
        }
    }

    private final void l() {
        this.m.n.removeMessages(12, this.f10426c);
        pb pbVar = this.f10426c;
        c cVar = this.m;
        cVar.n.sendMessageDelayed(cVar.n.obtainMessage(12, pbVar), this.m.f10364a);
    }

    @WorkerThread
    private final void m(j0 j0Var) {
        j0Var.d(this.d, c());
        try {
            j0Var.c(this);
        } catch (DeadObjectException unused) {
            onConnectionSuspended(1);
            this.f10425b.a("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    @WorkerThread
    private final void n() {
        if (this.i) {
            c cVar = this.m;
            cVar.n.removeMessages(11, this.f10426c);
            c cVar2 = this.m;
            cVar2.n.removeMessages(9, this.f10426c);
            this.i = false;
        }
    }

    @WorkerThread
    private final boolean o(j0 j0Var) {
        if (!(j0Var instanceof gn5)) {
            m(j0Var);
            return true;
        }
        gn5 gn5Var = (gn5) j0Var;
        Feature featureE = e(gn5Var.g(this));
        if (featureE == null) {
            m(j0Var);
            return true;
        }
        Log.w("GoogleApiManager", this.f10425b.getClass().getName() + " could not execute call because it requires feature (" + featureE.q() + ", " + featureE.w() + ").");
        if (!this.m.o || !gn5Var.f(this)) {
            gn5Var.b(new UnsupportedApiCallException(featureE));
            return true;
        }
        u uVar = new u(this.f10426c, featureE, null);
        int iIndexOf = this.j.indexOf(uVar);
        if (iIndexOf >= 0) {
            u uVar2 = (u) this.j.get(iIndexOf);
            this.m.n.removeMessages(15, uVar2);
            c cVar = this.m;
            cVar.n.sendMessageDelayed(Message.obtain(cVar.n, 15, uVar2), PushUIConfig.dismissTime);
            return false;
        }
        this.j.add(uVar);
        c cVar2 = this.m;
        cVar2.n.sendMessageDelayed(Message.obtain(cVar2.n, 15, uVar), PushUIConfig.dismissTime);
        c cVar3 = this.m;
        cVar3.n.sendMessageDelayed(Message.obtain(cVar3.n, 16, uVar), 120000L);
        ConnectionResult connectionResult = new ConnectionResult(2, null);
        if (p(connectionResult)) {
            return false;
        }
        this.m.e(connectionResult, this.g);
        return false;
    }

    @WorkerThread
    private final boolean p(@NonNull ConnectionResult connectionResult) {
        synchronized (c.r) {
            c cVar = this.m;
            if (cVar.k == null || !cVar.l.contains(this.f10426c)) {
                return false;
            }
            this.m.k.r(connectionResult, this.g);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final boolean q(boolean z) {
        mz2.d(this.m.n);
        if (!this.f10425b.isConnected() || !this.f.isEmpty()) {
            return false;
        }
        if (!this.d.g()) {
            this.f10425b.a("Timing out service connection.");
            return true;
        }
        if (!z) {
            return false;
        }
        l();
        return false;
    }

    @WorkerThread
    public final void D() {
        mz2.d(this.m.n);
        this.k = null;
    }

    @WorkerThread
    public final void E() {
        mz2.d(this.m.n);
        if (this.f10425b.isConnected() || this.f10425b.isConnecting()) {
            return;
        }
        try {
            c cVar = this.m;
            int iB = cVar.g.b(cVar.e, this.f10425b);
            if (iB == 0) {
                c cVar2 = this.m;
                a.f fVar = this.f10425b;
                w wVar = new w(cVar2, fVar, this.f10426c);
                if (fVar.f()) {
                    ((rn5) mz2.k(this.h)).i(wVar);
                }
                try {
                    this.f10425b.d(wVar);
                    return;
                } catch (SecurityException e) {
                    H(new ConnectionResult(10), e);
                    return;
                }
            }
            ConnectionResult connectionResult = new ConnectionResult(iB, null);
            Log.w("GoogleApiManager", "The service for " + this.f10425b.getClass().getName() + " is not available: " + connectionResult.toString());
            H(connectionResult, null);
        } catch (IllegalStateException e2) {
            H(new ConnectionResult(10), e2);
        }
    }

    @WorkerThread
    public final void F(j0 j0Var) {
        mz2.d(this.m.n);
        if (this.f10425b.isConnected()) {
            if (o(j0Var)) {
                l();
                return;
            } else {
                this.f10424a.add(j0Var);
                return;
            }
        }
        this.f10424a.add(j0Var);
        ConnectionResult connectionResult = this.k;
        if (connectionResult == null || !connectionResult.D()) {
            E();
        } else {
            H(this.k, null);
        }
    }

    @WorkerThread
    final void G() {
        this.l++;
    }

    @WorkerThread
    public final void H(@NonNull ConnectionResult connectionResult, @Nullable Exception exc) {
        mz2.d(this.m.n);
        rn5 rn5Var = this.h;
        if (rn5Var != null) {
            rn5Var.k();
        }
        D();
        this.m.g.c();
        f(connectionResult);
        if ((this.f10425b instanceof ap5) && connectionResult.q() != 24) {
            this.m.f10365b = true;
            c cVar = this.m;
            cVar.n.sendMessageDelayed(cVar.n.obtainMessage(19), Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }
        if (connectionResult.q() == 4) {
            g(c.q);
            return;
        }
        if (this.f10424a.isEmpty()) {
            this.k = connectionResult;
            return;
        }
        if (exc != null) {
            mz2.d(this.m.n);
            h(null, exc, false);
            return;
        }
        if (!this.m.o) {
            g(c.f(this.f10426c, connectionResult));
            return;
        }
        h(c.f(this.f10426c, connectionResult), null, true);
        if (this.f10424a.isEmpty() || p(connectionResult) || this.m.e(connectionResult, this.g)) {
            return;
        }
        if (connectionResult.q() == 18) {
            this.i = true;
        }
        if (!this.i) {
            g(c.f(this.f10426c, connectionResult));
            return;
        }
        c cVar2 = this.m;
        cVar2.n.sendMessageDelayed(Message.obtain(cVar2.n, 9, this.f10426c), PushUIConfig.dismissTime);
    }

    @WorkerThread
    public final void I(@NonNull ConnectionResult connectionResult) {
        mz2.d(this.m.n);
        a.f fVar = this.f10425b;
        fVar.a("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(connectionResult));
        H(connectionResult, null);
    }

    @WorkerThread
    public final void J(to5 to5Var) {
        mz2.d(this.m.n);
        this.e.add(to5Var);
    }

    @WorkerThread
    public final void K() {
        mz2.d(this.m.n);
        if (this.i) {
            E();
        }
    }

    @WorkerThread
    public final void L() {
        mz2.d(this.m.n);
        g(c.p);
        this.d.f();
        for (d.a aVar : (d.a[]) this.f.keySet().toArray(new d.a[0])) {
            F(new i0(aVar, new ns3()));
        }
        f(new ConnectionResult(4));
        if (this.f10425b.isConnected()) {
            this.f10425b.j(new s(this));
        }
    }

    @WorkerThread
    public final void M() {
        mz2.d(this.m.n);
        if (this.i) {
            n();
            c cVar = this.m;
            g(cVar.f.g(cVar.e) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f10425b.a("Timing out connection while resuming.");
        }
    }

    final boolean P() {
        return this.f10425b.isConnected();
    }

    @Override // defpackage.j20
    public final void a(@Nullable Bundle bundle) {
        if (Looper.myLooper() == this.m.n.getLooper()) {
            j();
        } else {
            this.m.n.post(new p(this));
        }
    }

    @Override // defpackage.jm2
    @WorkerThread
    public final void b(@NonNull ConnectionResult connectionResult) {
        H(connectionResult, null);
    }

    public final boolean c() {
        return this.f10425b.f();
    }

    @ResultIgnorabilityUnspecified
    @WorkerThread
    public final boolean d() {
        return q(true);
    }

    @Override // defpackage.j20
    public final void onConnectionSuspended(int i) {
        if (Looper.myLooper() == this.m.n.getLooper()) {
            k(i);
        } else {
            this.m.n.post(new q(this, i));
        }
    }

    public final int r() {
        return this.g;
    }

    @WorkerThread
    final int s() {
        return this.l;
    }

    @Nullable
    @WorkerThread
    public final ConnectionResult t() {
        mz2.d(this.m.n);
        return this.k;
    }

    public final a.f v() {
        return this.f10425b;
    }

    public final Map x() {
        return this.f;
    }
}
