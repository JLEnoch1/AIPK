package defpackage;

import com.google.firebase.components.DependencyCycleException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
class x60 {

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r00<?> f27650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<b> f27651b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<b> f27652c = new HashSet();

        b(r00<?> r00Var) {
            this.f27650a = r00Var;
        }

        void a(b bVar) {
            this.f27651b.add(bVar);
        }

        void b(b bVar) {
            this.f27652c.add(bVar);
        }

        r00<?> c() {
            return this.f27650a;
        }

        Set<b> d() {
            return this.f27651b;
        }

        boolean e() {
            return this.f27651b.isEmpty();
        }

        boolean f() {
            return this.f27652c.isEmpty();
        }

        void g(b bVar) {
            this.f27652c.remove(bVar);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f27653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f27654b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f27653a.equals(this.f27653a) && cVar.f27654b == this.f27654b;
        }

        public int hashCode() {
            return ((this.f27653a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f27654b).hashCode();
        }

        private c(Class<?> cls, boolean z) {
            this.f27653a = cls;
            this.f27654b = z;
        }
    }

    static void a(List<r00<?>> list) {
        Set<b> setC = c(list);
        Set<b> setB = b(setC);
        int i = 0;
        while (!setB.isEmpty()) {
            b next = setB.iterator().next();
            setB.remove(next);
            i++;
            for (b bVar : next.d()) {
                bVar.g(next);
                if (bVar.f()) {
                    setB.add(bVar);
                }
            }
        }
        if (i == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar2 : setC) {
            if (!bVar2.f() && !bVar2.e()) {
                arrayList.add(bVar2.c());
            }
        }
        throw new DependencyCycleException(arrayList);
    }

    private static Set<b> b(Set<b> set) {
        HashSet hashSet = new HashSet();
        for (b bVar : set) {
            if (bVar.f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    private static Set<b> c(List<r00<?>> list) {
        Set<b> set;
        HashMap map = new HashMap(list.size());
        Iterator<r00<?>> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (b bVar : (Set) it2.next()) {
                        for (qh0 qh0Var : bVar.c().c()) {
                            if (qh0Var.d() && (set = (Set) map.get(new c(qh0Var.b(), qh0Var.f()))) != null) {
                                for (b bVar2 : set) {
                                    bVar.a(bVar2);
                                    bVar2.b(bVar);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            r00<?> next = it.next();
            b bVar3 = new b(next);
            for (Class<? super Object> cls : next.e()) {
                c cVar = new c(cls, !next.j());
                if (!map.containsKey(cVar)) {
                    map.put(cVar, new HashSet());
                }
                Set set2 = (Set) map.get(cVar);
                if (!set2.isEmpty() && !cVar.f27654b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", cls));
                }
                set2.add(bVar3);
            }
        }
    }
}
