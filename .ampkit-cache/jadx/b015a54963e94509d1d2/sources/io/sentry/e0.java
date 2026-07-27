package io.sentry;

import defpackage.dg1;
import defpackage.ig1;
import defpackage.jd1;
import defpackage.lg1;
import defpackage.m63;
import defpackage.mg3;
import defpackage.ny;
import defpackage.tl2;
import defpackage.w13;
import defpackage.y44;
import defpackage.yp0;
import io.sentry.protocol.Contexts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SentryLevel f22638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private lg1 f22639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22640c;
    private y44 d;
    private String e;
    private m63 f;
    private List<String> g;
    private final Queue<io.sentry.c> h;
    private Map<String, String> i;
    private Map<String, Object> j;
    private List<yp0> k;
    private final SentryOptions l;
    private volatile Session m;
    private final Object n;
    private final Object o;
    private final Object p;
    private Contexts q;
    private List<io.sentry.a> r;
    private w13 s;
    private mg3 t;

    @ApiStatus.Internal
    public interface a {
        void a(w13 w13Var);
    }

    interface b {
        void a(Session session);
    }

    @ApiStatus.Internal
    public interface c {
        void a(lg1 lg1Var);
    }

    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Session f22641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Session f22642b;

        public d(Session session, Session session2) {
            this.f22642b = session;
            this.f22641a = session2;
        }

        public Session a() {
            return this.f22642b;
        }

        public Session b() {
            return this.f22641a;
        }
    }

    public e0(SentryOptions sentryOptions) {
        this.g = new ArrayList();
        this.i = new ConcurrentHashMap();
        this.j = new ConcurrentHashMap();
        this.k = new CopyOnWriteArrayList();
        this.n = new Object();
        this.o = new Object();
        this.p = new Object();
        this.q = new Contexts();
        this.r = new CopyOnWriteArrayList();
        this.t = mg3.f24224b;
        SentryOptions sentryOptions2 = (SentryOptions) tl2.c(sentryOptions, "SentryOptions is required.");
        this.l = sentryOptions2;
        this.h = K(sentryOptions2.getMaxBreadcrumbs());
        this.s = new w13();
    }

    private Queue<io.sentry.c> K(int i) {
        return i > 0 ? SynchronizedQueue.synchronizedQueue(new CircularFifoQueue(i)) : SynchronizedQueue.synchronizedQueue(new DisabledQueue());
    }

    @Override // io.sentry.o
    public mg3 A() {
        return this.t;
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public w13 B() {
        return this.s;
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public void C(String str) {
        this.e = str;
        Contexts contextsK = k();
        io.sentry.protocol.a app = contextsK.getApp();
        if (app == null) {
            app = new io.sentry.protocol.a();
            contextsK.setApp(app);
        }
        if (str == null) {
            app.u(null);
        } else {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(str);
            app.u(arrayList);
        }
        Iterator<dg1> it = this.l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().j(contextsK);
        }
    }

    @Override // io.sentry.o
    public void D(lg1 lg1Var) {
        synchronized (this.o) {
            this.f22639b = lg1Var;
            for (dg1 dg1Var : this.l.getScopeObservers()) {
                if (lg1Var != null) {
                    dg1Var.l(lg1Var.getName());
                    dg1Var.i(lg1Var.n(), this);
                } else {
                    dg1Var.l(null);
                    dg1Var.i(null, this);
                }
            }
        }
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public List<io.sentry.a> E() {
        return new CopyOnWriteArrayList(this.r);
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public void F() {
        this.m = null;
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public w13 G(a aVar) {
        w13 w13Var;
        synchronized (this.p) {
            aVar.a(this.s);
            w13Var = new w13(this.s);
        }
        return w13Var;
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public void H(c cVar) {
        synchronized (this.o) {
            cVar.a(this.f22639b);
        }
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public List<yp0> I() {
        return this.k;
    }

    public void J() {
        this.r.clear();
    }

    @Override // io.sentry.o
    public void a(String str) {
        this.j.remove(str);
        for (dg1 dg1Var : this.l.getScopeObservers()) {
            dg1Var.a(str);
            dg1Var.k(this.j);
        }
    }

    @Override // io.sentry.o
    public void b(String str) {
        this.i.remove(str);
        for (dg1 dg1Var : this.l.getScopeObservers()) {
            dg1Var.b(str);
            dg1Var.g(this.i);
        }
    }

    @Override // io.sentry.o
    public void c(String str, String str2) {
        this.i.put(str, str2);
        for (dg1 dg1Var : this.l.getScopeObservers()) {
            dg1Var.c(str, str2);
            dg1Var.g(this.i);
        }
    }

    @Override // io.sentry.o
    public void clear() {
        this.f22638a = null;
        this.d = null;
        this.f = null;
        this.e = null;
        this.g.clear();
        p();
        this.i.clear();
        this.j.clear();
        this.k.clear();
        u();
        J();
    }

    @Override // io.sentry.o
    public void d(String str, String str2) {
        this.j.put(str, str2);
        for (dg1 dg1Var : this.l.getScopeObservers()) {
            dg1Var.d(str, str2);
            dg1Var.k(this.j);
        }
    }

    @Override // io.sentry.o
    public void e(y44 y44Var) {
        this.d = y44Var;
        Iterator<dg1> it = this.l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().e(y44Var);
        }
    }

    @Override // io.sentry.o
    public void f(mg3 mg3Var) {
        this.t = mg3Var;
        Iterator<dg1> it = this.l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().f(mg3Var);
        }
    }

    @Override // io.sentry.o
    public m63 g() {
        return this.f;
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public Map<String, Object> getExtras() {
        return this.j;
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public Map<String, String> getTags() {
        return ny.c(this.i);
    }

    @Override // io.sentry.o
    public ig1 h() {
        o1 o1VarL;
        lg1 lg1Var = this.f22639b;
        return (lg1Var == null || (o1VarL = lg1Var.l()) == null) ? lg1Var : o1VarL;
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public Queue<io.sentry.c> i() {
        return this.h;
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public Session j(b bVar) {
        Session sessionClone;
        synchronized (this.n) {
            bVar.a(this.m);
            sessionClone = this.m != null ? this.m.clone() : null;
        }
        return sessionClone;
    }

    @Override // io.sentry.o
    public Contexts k() {
        return this.q;
    }

    @Override // io.sentry.o
    public void l(String str, Object obj) {
        this.q.put(str, obj);
        Iterator<dg1> it = this.l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().j(this.q);
        }
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public String m() {
        return this.e;
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public List<String> n() {
        return this.g;
    }

    @Override // io.sentry.o
    public y44 o() {
        return this.d;
    }

    @Override // io.sentry.o
    public void p() {
        this.h.clear();
        Iterator<dg1> it = this.l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().h(this.h);
        }
    }

    @Override // io.sentry.o
    public lg1 q() {
        return this.f22639b;
    }

    @Override // io.sentry.o
    public String r() {
        lg1 lg1Var = this.f22639b;
        return lg1Var != null ? lg1Var.getName() : this.f22640c;
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public Session s() {
        Session session;
        synchronized (this.n) {
            session = null;
            if (this.m != null) {
                this.m.c();
                Session sessionClone = this.m.clone();
                this.m = null;
                session = sessionClone;
            }
        }
        return session;
    }

    @Override // io.sentry.o
    public void t(io.sentry.c cVar, jd1 jd1Var) {
        if (cVar == null) {
            return;
        }
        if (jd1Var == null) {
            new jd1();
        }
        this.l.getBeforeBreadcrumb();
        this.h.add(cVar);
        for (dg1 dg1Var : this.l.getScopeObservers()) {
            dg1Var.r(cVar);
            dg1Var.h(this.h);
        }
    }

    @Override // io.sentry.o
    public void u() {
        synchronized (this.o) {
            this.f22639b = null;
        }
        this.f22640c = null;
        for (dg1 dg1Var : this.l.getScopeObservers()) {
            dg1Var.l(null);
            dg1Var.i(null, this);
        }
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public d v() {
        d dVar;
        synchronized (this.n) {
            if (this.m != null) {
                this.m.c();
            }
            Session session = this.m;
            dVar = null;
            if (this.l.getRelease() != null) {
                this.m = new Session(this.l.getDistinctId(), this.d, this.l.getEnvironment(), this.l.getRelease());
                dVar = new d(this.m.clone(), session != null ? session.clone() : null);
            } else {
                this.l.getLogger().c(SentryLevel.WARNING, "Release is not set on SentryOptions. Session could not be started", new Object[0]);
            }
        }
        return dVar;
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public void w(w13 w13Var) {
        this.s = w13Var;
        p1 p1VarH = w13Var.h();
        Iterator<dg1> it = this.l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().i(p1VarH, this);
        }
    }

    @Override // io.sentry.o
    public void x(String str) {
        this.q.remove(str);
    }

    @Override // io.sentry.o
    @ApiStatus.Internal
    public Session y() {
        return this.m;
    }

    @Override // io.sentry.o
    public SentryLevel z() {
        return this.f22638a;
    }

    @Override // io.sentry.o
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public o m785clone() {
        return new e0(this);
    }

    private e0(e0 e0Var) {
        this.g = new ArrayList();
        this.i = new ConcurrentHashMap();
        this.j = new ConcurrentHashMap();
        this.k = new CopyOnWriteArrayList();
        this.n = new Object();
        this.o = new Object();
        this.p = new Object();
        this.q = new Contexts();
        this.r = new CopyOnWriteArrayList();
        this.t = mg3.f24224b;
        this.f22639b = e0Var.f22639b;
        this.f22640c = e0Var.f22640c;
        this.m = e0Var.m;
        this.l = e0Var.l;
        this.f22638a = e0Var.f22638a;
        y44 y44Var = e0Var.d;
        this.d = y44Var != null ? new y44(y44Var) : null;
        this.e = e0Var.e;
        this.t = e0Var.t;
        m63 m63Var = e0Var.f;
        this.f = m63Var != null ? new m63(m63Var) : null;
        this.g = new ArrayList(e0Var.g);
        this.k = new CopyOnWriteArrayList(e0Var.k);
        io.sentry.c[] cVarArr = (io.sentry.c[]) e0Var.h.toArray(new io.sentry.c[0]);
        Queue<io.sentry.c> queueK = K(e0Var.l.getMaxBreadcrumbs());
        for (io.sentry.c cVar : cVarArr) {
            queueK.add(new io.sentry.c(cVar));
        }
        this.h = queueK;
        Map<String, String> map = e0Var.i;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                concurrentHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.i = concurrentHashMap;
        Map<String, Object> map2 = e0Var.j;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
            if (entry2 != null) {
                concurrentHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        this.j = concurrentHashMap2;
        this.q = new Contexts(e0Var.q);
        this.r = new CopyOnWriteArrayList(e0Var.r);
        this.s = new w13(e0Var.s);
    }
}
