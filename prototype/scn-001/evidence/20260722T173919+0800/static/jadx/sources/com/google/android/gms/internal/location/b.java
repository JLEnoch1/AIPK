package com.google.android.gms.internal.location;

import android.content.ContentProviderClient;
import android.content.Context;
import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.d;
import defpackage.cx1;
import defpackage.ks5;
import defpackage.mz2;
import defpackage.or5;
import defpackage.ox1;
import defpackage.ru5;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ru5<ks5> f10622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f10623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ContentProviderClient f10624c = null;
    private boolean d = false;
    private final Map<d.a<ox1>, g> e = new HashMap();
    private final Map<d.a<Object>, f> f = new HashMap();
    private final Map<d.a<cx1>, c> g = new HashMap();

    public b(Context context, ru5<ks5> ru5Var) {
        this.f10623b = context;
        this.f10622a = ru5Var;
    }

    private final c e(com.google.android.gms.common.api.internal.d<cx1> dVar) {
        c cVar;
        synchronized (this.g) {
            cVar = this.g.get(dVar.b());
            if (cVar == null) {
                cVar = new c(dVar);
            }
            this.g.put(dVar.b(), cVar);
        }
        return cVar;
    }

    public final Location a() throws RemoteException {
        this.f10622a.a();
        return ((ks5) this.f10622a.getService()).H(this.f10623b.getPackageName());
    }

    public final void b() throws RemoteException {
        synchronized (this.e) {
            for (g gVar : this.e.values()) {
                if (gVar != null) {
                    ((ks5) this.f10622a.getService()).y0(zzbf.g(gVar, null));
                }
            }
            this.e.clear();
        }
        synchronized (this.g) {
            for (c cVar : this.g.values()) {
                if (cVar != null) {
                    ((ks5) this.f10622a.getService()).y0(zzbf.d(cVar, null));
                }
            }
            this.g.clear();
        }
        synchronized (this.f) {
            for (f fVar : this.f.values()) {
                if (fVar != null) {
                    ((ks5) this.f10622a.getService()).q(new zzo(2, null, fVar.asBinder(), null));
                }
            }
            this.f.clear();
        }
    }

    public final void c(zzbd zzbdVar, com.google.android.gms.common.api.internal.d<cx1> dVar, or5 or5Var) throws RemoteException {
        this.f10622a.a();
        ((ks5) this.f10622a.getService()).y0(new zzbf(1, zzbdVar, null, null, e(dVar).asBinder(), or5Var != null ? or5Var.asBinder() : null));
    }

    public final void d(boolean z) throws RemoteException {
        this.f10622a.a();
        ((ks5) this.f10622a.getService()).v0(z);
        this.d = z;
    }

    public final void f() throws RemoteException {
        if (this.d) {
            d(false);
        }
    }

    public final void g(d.a<cx1> aVar, or5 or5Var) throws RemoteException {
        this.f10622a.a();
        mz2.l(aVar, "Invalid null listener key");
        synchronized (this.g) {
            c cVarRemove = this.g.remove(aVar);
            if (cVarRemove != null) {
                cVarRemove.f();
                ((ks5) this.f10622a.getService()).y0(zzbf.d(cVarRemove, or5Var));
            }
        }
    }
}
