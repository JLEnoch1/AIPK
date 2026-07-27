package com.baidu.platform.comapi.map.d0.f;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.d0.a;
import com.baidu.platform.comapi.map.d0.e.b;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class b implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinkedList<a.C0116a> f5943a = new LinkedList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.baidu.platform.comapi.map.d0.d f5944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MapController f5945c;
    private boolean d;
    private a e;
    private int f;

    public b(MapController mapController) {
        com.baidu.platform.comapi.map.d0.d dVar = new com.baidu.platform.comapi.map.d0.d();
        this.f5944b = dVar;
        this.d = false;
        this.f5945c = mapController;
        this.f = dVar.f5935c / 3;
    }

    private void c(com.baidu.platform.comapi.map.d0.e.b bVar) {
        if (this.f5945c.isOverlookGestureEnable()) {
            this.e.a(bVar, (Pair<a.d, a.d>) null);
            c cVar = new c(this.f5945c);
            this.e = cVar;
            cVar.a(bVar);
        }
    }

    private void d(com.baidu.platform.comapi.map.d0.e.b bVar) {
        if (this.f5943a.size() < 5) {
            this.f5943a.addLast(bVar.f5941c);
            this.f5944b.a(bVar.d);
        } else if (!this.d && this.f5943a.size() == 5 && a()) {
            c(bVar);
        }
    }

    @Override // com.baidu.platform.comapi.map.d0.e.b.a
    public boolean a(com.baidu.platform.comapi.map.d0.e.b bVar, MotionEvent motionEvent) {
        d(bVar);
        if (this.f5943a.size() == 1) {
            this.e.a(bVar);
        }
        this.e.a(bVar, motionEvent);
        return true;
    }

    @Override // com.baidu.platform.comapi.map.d0.e.b.a
    public boolean b(com.baidu.platform.comapi.map.d0.e.b bVar) {
        this.f5943a.clear();
        this.f5944b.b();
        this.e = new d(this.f5945c);
        this.d = false;
        return true;
    }

    @Override // com.baidu.platform.comapi.map.d0.e.b.a
    public boolean a(com.baidu.platform.comapi.map.d0.e.b bVar) {
        Pair<a.d, a.d> pairC = this.f5944b.c();
        this.f5944b.a();
        this.e.a(bVar, pairC);
        return true;
    }

    private boolean a() {
        int iA;
        double dA;
        this.d = true;
        Iterator<a.C0116a> it = this.f5943a.iterator();
        while (it.hasNext()) {
            Double dValueOf = Double.valueOf(a.d.a(com.baidu.platform.comapi.map.d0.a.f5910a.c(), it.next().c()));
            if (Math.abs(dValueOf.doubleValue()) > 45.0d && Math.abs(dValueOf.doubleValue()) < 135.0d) {
                return false;
            }
        }
        Pair<a.d, a.d> pairC = this.f5944b.c();
        a.d dVar = (a.d) pairC.first;
        a.d dVar2 = (a.d) pairC.second;
        boolean z = Math.abs(dVar.f5921b) > ((double) this.f) && Math.abs(dVar2.f5921b) > ((double) this.f);
        a.C0116a first = this.f5943a.getFirst();
        a.C0116a last = this.f5943a.getLast();
        a.C0116a c0116a = new a.C0116a(last.f5913a, first.f5913a);
        a.C0116a c0116a2 = new a.C0116a(last.f5914b, first.f5914b);
        if (dVar.f5921b > 0.0d && dVar2.f5921b > 0.0d) {
            a.d dVarC = c0116a.c();
            a.C0116a c0116a3 = com.baidu.platform.comapi.map.d0.a.f5912c;
            iA = (int) a.d.a(dVarC, c0116a3.c());
            dA = a.d.a(c0116a2.c(), c0116a3.c());
        } else {
            a.d dVarC2 = c0116a.c();
            a.C0116a c0116a4 = com.baidu.platform.comapi.map.d0.a.f5911b;
            iA = (int) a.d.a(dVarC2, c0116a4.c());
            dA = a.d.a(c0116a2.c(), c0116a4.c());
        }
        return z && (Math.abs(iA) < 40 && Math.abs((int) dA) < 40);
    }
}
