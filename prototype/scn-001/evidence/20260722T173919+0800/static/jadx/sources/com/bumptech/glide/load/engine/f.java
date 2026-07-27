package com.bumptech.glide.load.engine;

import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.engine.DecodeJob;
import defpackage.b04;
import defpackage.ct1;
import defpackage.ef;
import defpackage.g73;
import defpackage.m73;
import defpackage.mi0;
import defpackage.no0;
import defpackage.p34;
import defpackage.pb2;
import defpackage.po2;
import defpackage.qi0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class f<Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<pb2.a<?>> f7799a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<ct1> f7800b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.c f7801c;
    private Object d;
    private int e;
    private int f;
    private Class<?> g;
    private DecodeJob.e h;
    private po2 i;
    private Map<Class<?>, b04<?>> j;
    private Class<Transcode> k;
    private boolean l;
    private boolean m;
    private ct1 n;
    private Priority o;
    private qi0 p;
    private boolean q;
    private boolean r;

    f() {
    }

    void a() {
        this.f7801c = null;
        this.d = null;
        this.n = null;
        this.g = null;
        this.k = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.p = null;
        this.f7799a.clear();
        this.l = false;
        this.f7800b.clear();
        this.m = false;
    }

    ef b() {
        return this.f7801c.b();
    }

    List<ct1> c() {
        if (!this.m) {
            this.m = true;
            this.f7800b.clear();
            List<pb2.a<?>> listG = g();
            int size = listG.size();
            for (int i = 0; i < size; i++) {
                pb2.a<?> aVar = listG.get(i);
                if (!this.f7800b.contains(aVar.f25205a)) {
                    this.f7800b.add(aVar.f25205a);
                }
                for (int i2 = 0; i2 < aVar.f25206b.size(); i2++) {
                    if (!this.f7800b.contains(aVar.f25206b.get(i2))) {
                        this.f7800b.add(aVar.f25206b.get(i2));
                    }
                }
            }
        }
        return this.f7800b;
    }

    mi0 d() {
        return this.h.a();
    }

    qi0 e() {
        return this.p;
    }

    int f() {
        return this.f;
    }

    List<pb2.a<?>> g() {
        if (!this.l) {
            this.l = true;
            this.f7799a.clear();
            List listI = this.f7801c.i().i(this.d);
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                pb2.a<?> aVarB = ((pb2) listI.get(i)).b(this.d, this.e, this.f, this.i);
                if (aVarB != null) {
                    this.f7799a.add(aVarB);
                }
            }
        }
        return this.f7799a;
    }

    <Data> o<Data, ?, Transcode> h(Class<Data> cls) {
        return this.f7801c.i().h(cls, this.g, this.k);
    }

    Class<?> i() {
        return this.d.getClass();
    }

    List<pb2<File, ?>> j(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f7801c.i().i(file);
    }

    po2 k() {
        return this.i;
    }

    Priority l() {
        return this.o;
    }

    List<Class<?>> m() {
        return this.f7801c.i().j(this.d.getClass(), this.g, this.k);
    }

    <Z> m73<Z> n(g73<Z> g73Var) {
        return this.f7801c.i().k(g73Var);
    }

    <T> com.bumptech.glide.load.data.a<T> o(T t) {
        return this.f7801c.i().l(t);
    }

    ct1 p() {
        return this.n;
    }

    <X> no0<X> q(X x) throws Registry.NoSourceEncoderAvailableException {
        return this.f7801c.i().m(x);
    }

    Class<?> r() {
        return this.k;
    }

    <Z> b04<Z> s(Class<Z> cls) {
        b04<Z> b04Var = (b04) this.j.get(cls);
        if (b04Var == null) {
            Iterator<Map.Entry<Class<?>, b04<?>>> it = this.j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, b04<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    b04Var = (b04) next.getValue();
                    break;
                }
            }
        }
        if (b04Var != null) {
            return b04Var;
        }
        if (!this.j.isEmpty() || !this.q) {
            return p34.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int t() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean u(Class<?> cls) {
        return h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> void v(com.bumptech.glide.c cVar, Object obj, ct1 ct1Var, int i, int i2, qi0 qi0Var, Class<?> cls, Class<R> cls2, Priority priority, po2 po2Var, Map<Class<?>, b04<?>> map, boolean z, boolean z2, DecodeJob.e eVar) {
        this.f7801c = cVar;
        this.d = obj;
        this.n = ct1Var;
        this.e = i;
        this.f = i2;
        this.p = qi0Var;
        this.g = cls;
        this.h = eVar;
        this.k = cls2;
        this.o = priority;
        this.i = po2Var;
        this.j = map;
        this.q = z;
        this.r = z2;
    }

    boolean w(g73<?> g73Var) {
        return this.f7801c.i().n(g73Var);
    }

    boolean x() {
        return this.r;
    }

    boolean y(ct1 ct1Var) {
        List<pb2.a<?>> listG = g();
        int size = listG.size();
        for (int i = 0; i < size; i++) {
            if (listG.get(i).f25205a.equals(ct1Var)) {
                return true;
            }
        }
        return false;
    }
}
