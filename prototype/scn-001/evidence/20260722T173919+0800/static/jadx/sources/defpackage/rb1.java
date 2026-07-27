package defpackage;

import androidx.annotation.Nullable;
import defpackage.by2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class rb1<K extends by2, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f25862a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<K, a<K, V>> f25863b = new HashMap();

    private static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f25864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<V> f25865b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a<K, V> f25866c;
        a<K, V> d;

        a() {
            this(null);
        }

        public void a(V v) {
            if (this.f25865b == null) {
                this.f25865b = new ArrayList();
            }
            this.f25865b.add(v);
        }

        @Nullable
        public V b() {
            int iC = c();
            if (iC > 0) {
                return this.f25865b.remove(iC - 1);
            }
            return null;
        }

        public int c() {
            List<V> list = this.f25865b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(K k) {
            this.d = this;
            this.f25866c = this;
            this.f25864a = k;
        }
    }

    rb1() {
    }

    private void b(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f25862a;
        aVar.d = aVar2;
        aVar.f25866c = aVar2.f25866c;
        g(aVar);
    }

    private void c(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f25862a;
        aVar.d = aVar2.d;
        aVar.f25866c = aVar2;
        g(aVar);
    }

    private static <K, V> void e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.d;
        aVar2.f25866c = aVar.f25866c;
        aVar.f25866c.d = aVar2;
    }

    private static <K, V> void g(a<K, V> aVar) {
        aVar.f25866c.d = aVar;
        aVar.d.f25866c = aVar;
    }

    @Nullable
    public V a(K k) {
        a<K, V> aVar = this.f25863b.get(k);
        if (aVar == null) {
            aVar = new a<>(k);
            this.f25863b.put(k, aVar);
        } else {
            k.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(K k, V v) {
        a<K, V> aVar = this.f25863b.get(k);
        if (aVar == null) {
            aVar = new a<>(k);
            c(aVar);
            this.f25863b.put(k, aVar);
        } else {
            k.a();
        }
        aVar.a(v);
    }

    @Nullable
    public V f() {
        for (a aVar = this.f25862a.d; !aVar.equals(this.f25862a); aVar = aVar.d) {
            V v = (V) aVar.b();
            if (v != null) {
                return v;
            }
            e(aVar);
            this.f25863b.remove(aVar.f25864a);
            ((by2) aVar.f25864a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f25862a.f25866c;
        boolean z = false;
        while (!aVar.equals(this.f25862a)) {
            sb.append('{');
            sb.append(aVar.f25864a);
            sb.append(':');
            sb.append(aVar.c());
            sb.append("}, ");
            aVar = aVar.f25866c;
            z = true;
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
