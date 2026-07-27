package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.Cdo;
import com.umeng.analytics.pro.dc;
import com.umeng.analytics.pro.di;
import com.umeng.analytics.pro.dj;
import com.umeng.analytics.pro.dp;
import com.umeng.analytics.pro.dq;
import com.umeng.analytics.pro.dr;
import com.umeng.analytics.pro.dt;
import com.umeng.analytics.pro.dv;
import com.umeng.analytics.pro.dw;
import com.umeng.analytics.pro.dx;
import com.umeng.analytics.pro.dy;
import com.umeng.analytics.pro.eb;
import com.umeng.analytics.pro.ec;
import com.umeng.analytics.pro.ee;
import com.umeng.analytics.pro.eg;
import com.umeng.analytics.pro.eh;
import com.umeng.analytics.pro.ei;
import com.umeng.analytics.pro.ej;
import com.umeng.analytics.pro.ek;
import com.umeng.analytics.pro.el;
import com.umeng.analytics.pro.em;
import com.umeng.analytics.pro.en;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class c implements dc<c, e>, Serializable, Cloneable {
    public static final Map<e, Cdo> d;
    private static final long e = -5764118265293965743L;
    private static final eg f = new eg("IdTracking");
    private static final dw g = new dw("snapshots", ei.k, 1);
    private static final dw h = new dw("journals", ei.m, 2);
    private static final dw i = new dw("checksum", (byte) 11, 3);
    private static final Map<Class<? extends ej>, ek> j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, com.umeng.commonsdk.statistics.proto.b> f18811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<com.umeng.commonsdk.statistics.proto.a> f18812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18813c;
    private e[] k;

    private static class a extends el<c> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(eb ebVar, c cVar) throws di {
            ebVar.j();
            while (true) {
                dw dwVarL = ebVar.l();
                byte b2 = dwVarL.f18445b;
                if (b2 == 0) {
                    ebVar.k();
                    cVar.n();
                    return;
                }
                short s = dwVarL.f18446c;
                int i = 0;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            ee.a(ebVar, b2);
                        } else if (b2 == 11) {
                            cVar.f18813c = ebVar.z();
                            cVar.c(true);
                        } else {
                            ee.a(ebVar, b2);
                        }
                    } else if (b2 == 15) {
                        dx dxVarP = ebVar.p();
                        cVar.f18812b = new ArrayList(dxVarP.f18448b);
                        while (i < dxVarP.f18448b) {
                            com.umeng.commonsdk.statistics.proto.a aVar = new com.umeng.commonsdk.statistics.proto.a();
                            aVar.read(ebVar);
                            cVar.f18812b.add(aVar);
                            i++;
                        }
                        ebVar.q();
                        cVar.b(true);
                    } else {
                        ee.a(ebVar, b2);
                    }
                } else if (b2 == 13) {
                    dy dyVarN = ebVar.n();
                    cVar.f18811a = new HashMap(dyVarN.f18451c * 2);
                    while (i < dyVarN.f18451c) {
                        String strZ = ebVar.z();
                        com.umeng.commonsdk.statistics.proto.b bVar = new com.umeng.commonsdk.statistics.proto.b();
                        bVar.read(ebVar);
                        cVar.f18811a.put(strZ, bVar);
                        i++;
                    }
                    ebVar.o();
                    cVar.a(true);
                } else {
                    ee.a(ebVar, b2);
                }
                ebVar.m();
            }
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(eb ebVar, c cVar) throws di {
            cVar.n();
            ebVar.a(c.f);
            if (cVar.f18811a != null) {
                ebVar.a(c.g);
                ebVar.a(new dy((byte) 11, (byte) 12, cVar.f18811a.size()));
                for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.b> entry : cVar.f18811a.entrySet()) {
                    ebVar.a(entry.getKey());
                    entry.getValue().write(ebVar);
                }
                ebVar.e();
                ebVar.c();
            }
            if (cVar.f18812b != null && cVar.j()) {
                ebVar.a(c.h);
                ebVar.a(new dx((byte) 12, cVar.f18812b.size()));
                Iterator<com.umeng.commonsdk.statistics.proto.a> it = cVar.f18812b.iterator();
                while (it.hasNext()) {
                    it.next().write(ebVar);
                }
                ebVar.f();
                ebVar.c();
            }
            if (cVar.f18813c != null && cVar.m()) {
                ebVar.a(c.i);
                ebVar.a(cVar.f18813c);
                ebVar.c();
            }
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

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.c$c, reason: collision with other inner class name */
    private static class C0656c extends em<c> {
        private C0656c() {
        }

        @Override // com.umeng.analytics.pro.ej
        public void a(eb ebVar, c cVar) throws di {
            eh ehVar = (eh) ebVar;
            ehVar.a(cVar.f18811a.size());
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.b> entry : cVar.f18811a.entrySet()) {
                ehVar.a(entry.getKey());
                entry.getValue().write(ehVar);
            }
            BitSet bitSet = new BitSet();
            if (cVar.j()) {
                bitSet.set(0);
            }
            if (cVar.m()) {
                bitSet.set(1);
            }
            ehVar.a(bitSet, 2);
            if (cVar.j()) {
                ehVar.a(cVar.f18812b.size());
                Iterator<com.umeng.commonsdk.statistics.proto.a> it = cVar.f18812b.iterator();
                while (it.hasNext()) {
                    it.next().write(ehVar);
                }
            }
            if (cVar.m()) {
                ehVar.a(cVar.f18813c);
            }
        }

        @Override // com.umeng.analytics.pro.ej
        public void b(eb ebVar, c cVar) throws di {
            eh ehVar = (eh) ebVar;
            dy dyVar = new dy((byte) 11, (byte) 12, ehVar.w());
            cVar.f18811a = new HashMap(dyVar.f18451c * 2);
            for (int i = 0; i < dyVar.f18451c; i++) {
                String strZ = ehVar.z();
                com.umeng.commonsdk.statistics.proto.b bVar = new com.umeng.commonsdk.statistics.proto.b();
                bVar.read(ehVar);
                cVar.f18811a.put(strZ, bVar);
            }
            cVar.a(true);
            BitSet bitSetB = ehVar.b(2);
            if (bitSetB.get(0)) {
                dx dxVar = new dx((byte) 12, ehVar.w());
                cVar.f18812b = new ArrayList(dxVar.f18448b);
                for (int i2 = 0; i2 < dxVar.f18448b; i2++) {
                    com.umeng.commonsdk.statistics.proto.a aVar = new com.umeng.commonsdk.statistics.proto.a();
                    aVar.read(ehVar);
                    cVar.f18812b.add(aVar);
                }
                cVar.b(true);
            }
            if (bitSetB.get(1)) {
                cVar.f18813c = ehVar.z();
                cVar.c(true);
            }
        }
    }

    private static class d implements ek {
        private d() {
        }

        @Override // com.umeng.analytics.pro.ek
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0656c b() {
            return new C0656c();
        }
    }

    static {
        HashMap map = new HashMap();
        j = map;
        map.put(el.class, new b());
        map.put(em.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.SNAPSHOTS, new Cdo("snapshots", (byte) 1, new dr(ei.k, new dp((byte) 11), new dt((byte) 12, com.umeng.commonsdk.statistics.proto.b.class))));
        enumMap.put(e.JOURNALS, new Cdo("journals", (byte) 2, new dq(ei.m, new dt((byte) 12, com.umeng.commonsdk.statistics.proto.a.class))));
        enumMap.put(e.CHECKSUM, new Cdo("checksum", (byte) 2, new dp((byte) 11)));
        Map<e, Cdo> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        d = mapUnmodifiableMap;
        Cdo.a(c.class, mapUnmodifiableMap);
    }

    public c() {
        this.k = new e[]{e.JOURNALS, e.CHECKSUM};
    }

    @Override // com.umeng.analytics.pro.dc
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c deepCopy() {
        return new c(this);
    }

    public int b() {
        Map<String, com.umeng.commonsdk.statistics.proto.b> map = this.f18811a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public Map<String, com.umeng.commonsdk.statistics.proto.b> c() {
        return this.f18811a;
    }

    @Override // com.umeng.analytics.pro.dc
    public void clear() {
        this.f18811a = null;
        this.f18812b = null;
        this.f18813c = null;
    }

    public void d() {
        this.f18811a = null;
    }

    public boolean e() {
        return this.f18811a != null;
    }

    public int f() {
        List<com.umeng.commonsdk.statistics.proto.a> list = this.f18812b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public Iterator<com.umeng.commonsdk.statistics.proto.a> g() {
        List<com.umeng.commonsdk.statistics.proto.a> list = this.f18812b;
        if (list == null) {
            return null;
        }
        return list.iterator();
    }

    public List<com.umeng.commonsdk.statistics.proto.a> h() {
        return this.f18812b;
    }

    public void i() {
        this.f18812b = null;
    }

    public boolean j() {
        return this.f18812b != null;
    }

    public String k() {
        return this.f18813c;
    }

    public void l() {
        this.f18813c = null;
    }

    public boolean m() {
        return this.f18813c != null;
    }

    public void n() throws di {
        if (this.f18811a != null) {
            return;
        }
        throw new ec("Required field 'snapshots' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.dc
    public void read(eb ebVar) throws di {
        j.get(ebVar.D()).b().b(ebVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdTracking(");
        sb.append("snapshots:");
        Map<String, com.umeng.commonsdk.statistics.proto.b> map = this.f18811a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        if (j()) {
            sb.append(", ");
            sb.append("journals:");
            List<com.umeng.commonsdk.statistics.proto.a> list = this.f18812b;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("checksum:");
            String str = this.f18813c;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.dc
    public void write(eb ebVar) throws di {
        j.get(ebVar.D()).b().a(ebVar, this);
    }

    public enum e implements dj {
        SNAPSHOTS(1, "snapshots"),
        JOURNALS(2, "journals"),
        CHECKSUM(3, "checksum");

        private static final Map<String, e> d = new HashMap();
        private final short e;
        private final String f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                d.put(eVar.b(), eVar);
            }
        }

        e(short s, String str) {
            this.e = s;
            this.f = str;
        }

        public static e a(int i) {
            if (i == 1) {
                return SNAPSHOTS;
            }
            if (i == 2) {
                return JOURNALS;
            }
            if (i != 3) {
                return null;
            }
            return CHECKSUM;
        }

        public static e b(int i) {
            e eVarA = a(i);
            if (eVarA != null) {
                return eVarA;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.dj
        public String b() {
            return this.f;
        }

        public static e a(String str) {
            return d.get(str);
        }

        @Override // com.umeng.analytics.pro.dj
        public short a() {
            return this.e;
        }
    }

    public void a(String str, com.umeng.commonsdk.statistics.proto.b bVar) {
        if (this.f18811a == null) {
            this.f18811a = new HashMap();
        }
        this.f18811a.put(str, bVar);
    }

    public void b(boolean z) {
        if (z) {
            return;
        }
        this.f18812b = null;
    }

    public void c(boolean z) {
        if (z) {
            return;
        }
        this.f18813c = null;
    }

    public c(Map<String, com.umeng.commonsdk.statistics.proto.b> map) {
        this();
        this.f18811a = map;
    }

    public c(c cVar) {
        this.k = new e[]{e.JOURNALS, e.CHECKSUM};
        if (cVar.e()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.b> entry : cVar.f18811a.entrySet()) {
                map.put(entry.getKey(), new com.umeng.commonsdk.statistics.proto.b(entry.getValue()));
            }
            this.f18811a = map;
        }
        if (cVar.j()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.umeng.commonsdk.statistics.proto.a> it = cVar.f18812b.iterator();
            while (it.hasNext()) {
                arrayList.add(new com.umeng.commonsdk.statistics.proto.a(it.next()));
            }
            this.f18812b = arrayList;
        }
        if (cVar.m()) {
            this.f18813c = cVar.f18813c;
        }
    }

    public c a(Map<String, com.umeng.commonsdk.statistics.proto.b> map) {
        this.f18811a = map;
        return this;
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.f18811a = null;
    }

    public void a(com.umeng.commonsdk.statistics.proto.a aVar) {
        if (this.f18812b == null) {
            this.f18812b = new ArrayList();
        }
        this.f18812b.add(aVar);
    }

    public c a(List<com.umeng.commonsdk.statistics.proto.a> list) {
        this.f18812b = list;
        return this;
    }

    public c a(String str) {
        this.f18813c = str;
        return this;
    }

    @Override // com.umeng.analytics.pro.dc
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i2) {
        return e.a(i2);
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new dv(new en(objectOutputStream)));
        } catch (di e2) {
            throw new IOException(e2.getMessage());
        }
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            read(new dv(new en(objectInputStream)));
        } catch (di e2) {
            throw new IOException(e2.getMessage());
        }
    }
}
