package com.umeng.analytics.pro;

import com.umeng.analytics.pro.dj;
import com.umeng.analytics.pro.dm;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public abstract class dm<T extends dm<?, ?>, F extends dj> implements dc<T, F> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<Class<? extends ej>, ek> f18416c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object f18417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected F f18418b;

    private static class a extends el<dm> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(eb ebVar, dm dmVar) throws di {
            dmVar.f18418b = null;
            dmVar.f18417a = null;
            ebVar.j();
            dw dwVarL = ebVar.l();
            Object objA = dmVar.a(ebVar, dwVarL);
            dmVar.f18417a = objA;
            if (objA != null) {
                dmVar.f18418b = (F) dmVar.a(dwVarL.f18446c);
            }
            ebVar.m();
            ebVar.l();
            ebVar.k();
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(eb ebVar, dm dmVar) throws di {
            if (dmVar.a() == null || dmVar.b() == null) {
                throw new ec("Cannot write a TUnion with no set value!");
            }
            ebVar.a(dmVar.d());
            ebVar.a(dmVar.c(dmVar.f18418b));
            dmVar.a(ebVar);
            ebVar.c();
            ebVar.d();
            ebVar.b();
        }
    }

    private static class b implements ek {
        private b() {
        }

        @Override // com.umeng.analytics.pro.ek
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    private static class c extends em<dm> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(eb ebVar, dm dmVar) throws di {
            dmVar.f18418b = null;
            dmVar.f18417a = null;
            short sV = ebVar.v();
            Object objA = dmVar.a(ebVar, sV);
            dmVar.f18417a = objA;
            if (objA != null) {
                dmVar.f18418b = (F) dmVar.a(sV);
            }
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(eb ebVar, dm dmVar) throws di {
            if (dmVar.a() == null || dmVar.b() == null) {
                throw new ec("Cannot write a TUnion with no set value!");
            }
            ebVar.a(dmVar.f18418b.a());
            dmVar.b(ebVar);
        }
    }

    private static class d implements ek {
        private d() {
        }

        @Override // com.umeng.analytics.pro.ek
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    static {
        HashMap map = new HashMap();
        f18416c = map;
        map.put(el.class, new b());
        map.put(em.class, new d());
    }

    protected dm() {
        this.f18418b = null;
        this.f18417a = null;
    }

    private static Object a(Object obj) {
        return obj instanceof dc ? ((dc) obj).deepCopy() : obj instanceof ByteBuffer ? dd.d((ByteBuffer) obj) : obj instanceof List ? a((List) obj) : obj instanceof Set ? a((Set) obj) : obj instanceof Map ? a((Map<Object, Object>) obj) : obj;
    }

    protected abstract F a(short s);

    protected abstract Object a(eb ebVar, dw dwVar) throws di;

    protected abstract Object a(eb ebVar, short s) throws di;

    protected abstract void a(eb ebVar) throws di;

    public Object b() {
        return this.f18417a;
    }

    protected abstract void b(F f, Object obj) throws ClassCastException;

    protected abstract void b(eb ebVar) throws di;

    protected abstract dw c(F f);

    public boolean c() {
        return this.f18418b != null;
    }

    @Override // com.umeng.analytics.pro.dc
    public final void clear() {
        this.f18418b = null;
        this.f18417a = null;
    }

    protected abstract eg d();

    @Override // com.umeng.analytics.pro.dc
    public void read(eb ebVar) throws di {
        f18416c.get(ebVar.D()).b().b(ebVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(getClass().getSimpleName());
        sb.append(" ");
        if (a() != null) {
            Object objB = b();
            sb.append(c(a()).f18444a);
            sb.append(Constants.COLON_SEPARATOR);
            if (objB instanceof ByteBuffer) {
                dd.a((ByteBuffer) objB, sb);
            } else {
                sb.append(objB.toString());
            }
        }
        sb.append(">");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.dc
    public void write(eb ebVar) throws di {
        f18416c.get(ebVar.D()).b().a(ebVar, this);
    }

    public boolean b(F f) {
        return this.f18418b == f;
    }

    public boolean b(int i) {
        return b(a((short) i));
    }

    protected dm(F f, Object obj) {
        a(f, obj);
    }

    protected dm(dm<T, F> dmVar) {
        if (dmVar.getClass().equals(getClass())) {
            this.f18418b = dmVar.f18418b;
            this.f18417a = a(dmVar.f18417a);
            return;
        }
        throw new ClassCastException();
    }

    private static Map a(Map<Object, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            map2.put(a(entry.getKey()), a(entry.getValue()));
        }
        return map2;
    }

    private static Set a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(a(it.next()));
        }
        return hashSet;
    }

    private static List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public F a() {
        return this.f18418b;
    }

    public Object a(F f) {
        if (f == this.f18418b) {
            return b();
        }
        throw new IllegalArgumentException("Cannot get the value of field " + f + " because union's set field is " + this.f18418b);
    }

    public Object a(int i) {
        return a(a((short) i));
    }

    public void a(F f, Object obj) {
        b(f, obj);
        this.f18418b = f;
        this.f18417a = obj;
    }

    public void a(int i, Object obj) {
        a(a((short) i), obj);
    }
}
