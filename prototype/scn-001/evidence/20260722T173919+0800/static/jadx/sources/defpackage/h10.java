package defpackage;

import android.util.Log;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.components.MissingDependencyException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class h10 extends r implements b10 {
    private static final g23<Set<Object>> g = g10.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<r00<?>, g23<?>> f21711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, g23<?>> f21712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, bu1<?>> f21713c;
    private final List<g23<c10>> d;
    private final mp0 e;
    private final AtomicReference<Boolean> f;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f21714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<g23<c10>> f21715b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<r00<?>> f21716c = new ArrayList();

        b(Executor executor) {
            this.f21714a = executor;
        }

        public b a(r00<?> r00Var) {
            this.f21716c.add(r00Var);
            return this;
        }

        public b b(Collection<g23<c10>> collection) {
            this.f21715b.addAll(collection);
            return this;
        }

        public h10 c() {
            return new h10(this.f21714a, this.f21715b, this.f21716c);
        }
    }

    public static b d(Executor executor) {
        return new b(executor);
    }

    private void e(List<r00<?>> list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<g23<c10>> it = this.d.iterator();
            while (it.hasNext()) {
                try {
                    c10 c10Var = it.next().get();
                    if (c10Var != null) {
                        list.addAll(c10Var.a());
                        it.remove();
                    }
                } catch (InvalidRegistrarException e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            if (this.f21711a.isEmpty()) {
                x60.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f21711a.keySet());
                arrayList2.addAll(list);
                x60.a(arrayList2);
            }
            for (r00<?> r00Var : list) {
                this.f21711a.put(r00Var, new vt1(d10.a(this, r00Var)));
            }
            arrayList.addAll(n(list));
            arrayList.addAll(o());
            m();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
        l();
    }

    private void f(Map<r00<?>, g23<?>> map, boolean z) {
        for (Map.Entry<r00<?>, g23<?>> entry : map.entrySet()) {
            r00<?> key = entry.getKey();
            g23<?> value = entry.getValue();
            if (key.h() || (key.i() && z)) {
                value.get();
            }
        }
        this.e.a();
    }

    private static <T> List<T> h(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    private void l() {
        Boolean bool = this.f.get();
        if (bool != null) {
            f(this.f21711a, bool.booleanValue());
        }
    }

    private void m() {
        for (r00<?> r00Var : this.f21711a.keySet()) {
            for (qh0 qh0Var : r00Var.c()) {
                if (qh0Var.f() && !this.f21713c.containsKey(qh0Var.b())) {
                    this.f21713c.put(qh0Var.b(), bu1.b(Collections.emptySet()));
                } else if (this.f21712b.containsKey(qh0Var.b())) {
                    continue;
                } else {
                    if (qh0Var.e()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", r00Var, qh0Var.b()));
                    }
                    if (!qh0Var.f()) {
                        this.f21712b.put(qh0Var.b(), no2.a());
                    }
                }
            }
        }
    }

    private List<Runnable> n(List<r00<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (r00<?> r00Var : list) {
            if (r00Var.j()) {
                g23<?> g23Var = this.f21711a.get(r00Var);
                for (Class<? super Object> cls : r00Var.e()) {
                    if (this.f21712b.containsKey(cls)) {
                        arrayList.add(e10.a((no2) this.f21712b.get(cls), g23Var));
                    } else {
                        this.f21712b.put(cls, g23Var);
                    }
                }
            }
        }
        return arrayList;
    }

    private List<Runnable> o() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry<r00<?>, g23<?>> entry : this.f21711a.entrySet()) {
            r00<?> key = entry.getKey();
            if (!key.j()) {
                g23<?> value = entry.getValue();
                for (Class<? super Object> cls : key.e()) {
                    if (!map.containsKey(cls)) {
                        map.put(cls, new HashSet());
                    }
                    ((Set) map.get(cls)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f21713c.containsKey(entry2.getKey())) {
                bu1<?> bu1Var = this.f21713c.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(f10.a(bu1Var, (g23) it.next()));
                }
            } else {
                this.f21713c.put((Class) entry2.getKey(), bu1.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // defpackage.w00
    public synchronized <T> g23<Set<T>> a(Class<T> cls) {
        bu1<?> bu1Var = this.f21713c.get(cls);
        if (bu1Var != null) {
            return bu1Var;
        }
        return (g23<Set<T>>) g;
    }

    @Override // defpackage.r, defpackage.w00
    public /* bridge */ /* synthetic */ Set b(Class cls) {
        return super.b(cls);
    }

    @Override // defpackage.w00
    public synchronized <T> g23<T> c(Class<T> cls) {
        oz2.c(cls, "Null interface requested.");
        return (g23) this.f21712b.get(cls);
    }

    public void g(boolean z) {
        HashMap map;
        if (j03.a(this.f, null, Boolean.valueOf(z))) {
            synchronized (this) {
                map = new HashMap(this.f21711a);
            }
            f(map, z);
        }
    }

    @Override // defpackage.r, defpackage.w00
    public /* bridge */ /* synthetic */ Object get(Class cls) {
        return super.get(cls);
    }

    private h10(Executor executor, Iterable<g23<c10>> iterable, Collection<r00<?>> collection) {
        this.f21711a = new HashMap();
        this.f21712b = new HashMap();
        this.f21713c = new HashMap();
        this.f = new AtomicReference<>();
        mp0 mp0Var = new mp0(executor);
        this.e = mp0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(r00.l(mp0Var, mp0.class, qq3.class, o23.class));
        arrayList.add(r00.l(this, b10.class, new Class[0]));
        for (r00<?> r00Var : collection) {
            if (r00Var != null) {
                arrayList.add(r00Var);
            }
        }
        this.d = h(iterable);
        e(arrayList);
    }
}
