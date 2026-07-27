package defpackage;

import android.util.Log;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class e02 implements ef {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final rb1<a, Object> f20325a = new rb1<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f20326b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f20327c = new HashMap();
    private final Map<Class<?>, re<?>> d = new HashMap();
    private final int e;
    private int f;

    private static final class a implements by2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f20328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f20329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class<?> f20330c;

        a(b bVar) {
            this.f20328a = bVar;
        }

        @Override // defpackage.by2
        public void a() {
            this.f20328a.c(this);
        }

        void b(int i, Class<?> cls) {
            this.f20329b = i;
            this.f20330c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f20329b == aVar.f20329b && this.f20330c == aVar.f20330c;
        }

        public int hashCode() {
            int i = this.f20329b * 31;
            Class<?> cls = this.f20330c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f20329b + "array=" + this.f20330c + '}';
        }
    }

    private static final class b extends vk<a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.vk
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i, Class<?> cls) {
            a aVarB = b();
            aVarB.b(i, cls);
            return aVarB;
        }
    }

    public e02(int i) {
        this.e = i;
    }

    private void e(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapL = l(cls);
        Integer num = navigableMapL.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapL.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapL.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    private void f() {
        g(this.e);
    }

    private void g(int i) {
        while (this.f > i) {
            Object objF = this.f20325a.f();
            pz2.d(objF);
            re reVarH = h(objF);
            this.f -= reVarH.b(objF) * reVarH.a();
            e(reVarH.b(objF), objF.getClass());
            if (Log.isLoggable(reVarH.getTag(), 2)) {
                Log.v(reVarH.getTag(), "evicted: " + reVarH.b(objF));
            }
        }
    }

    private <T> re<T> h(T t) {
        return i(t.getClass());
    }

    private <T> re<T> i(Class<T> cls) {
        re<T> uqVar = (re) this.d.get(cls);
        if (uqVar == null) {
            if (cls.equals(int[].class)) {
                uqVar = new fm1();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                uqVar = new uq();
            }
            this.d.put(cls, uqVar);
        }
        return uqVar;
    }

    @Nullable
    private <T> T j(a aVar) {
        return (T) this.f20325a.a(aVar);
    }

    private <T> T k(a aVar, Class<T> cls) {
        re<T> reVarI = i(cls);
        T t = (T) j(aVar);
        if (t != null) {
            this.f -= reVarI.b(t) * reVarI.a();
            e(reVarI.b(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(reVarI.getTag(), 2)) {
            Log.v(reVarI.getTag(), "Allocated " + aVar.f20329b + " bytes");
        }
        return reVarI.newArray(aVar.f20329b);
    }

    private NavigableMap<Integer, Integer> l(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f20327c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f20327c.put(cls, treeMap);
        return treeMap;
    }

    private boolean m() {
        int i = this.f;
        return i == 0 || this.e / i >= 2;
    }

    private boolean n(int i) {
        return i <= this.e / 2;
    }

    private boolean o(int i, Integer num) {
        return num != null && (m() || num.intValue() <= i * 8);
    }

    @Override // defpackage.ef
    public synchronized void a(int i) {
        try {
            if (i >= 40) {
                b();
            } else if (i >= 20 || i == 15) {
                g(this.e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.ef
    public synchronized void b() {
        g(0);
    }

    @Override // defpackage.ef
    public synchronized <T> T c(int i, Class<T> cls) {
        Integer numCeilingKey;
        numCeilingKey = l(cls).ceilingKey(Integer.valueOf(i));
        return (T) k(o(i, numCeilingKey) ? this.f20326b.e(numCeilingKey.intValue(), cls) : this.f20326b.e(i, cls), cls);
    }

    @Override // defpackage.ef
    public synchronized <T> T d(int i, Class<T> cls) {
        return (T) k(this.f20326b.e(i, cls), cls);
    }

    @Override // defpackage.ef
    public synchronized <T> void put(T t) {
        Class<?> cls = t.getClass();
        re<T> reVarI = i(cls);
        int iB = reVarI.b(t);
        int iA = reVarI.a() * iB;
        if (n(iA)) {
            a aVarE = this.f20326b.e(iB, cls);
            this.f20325a.d(aVarE, t);
            NavigableMap<Integer, Integer> navigableMapL = l(cls);
            Integer num = navigableMapL.get(Integer.valueOf(aVarE.f20329b));
            Integer numValueOf = Integer.valueOf(aVarE.f20329b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapL.put(numValueOf, Integer.valueOf(iIntValue));
            this.f += iA;
            f();
        }
    }
}
