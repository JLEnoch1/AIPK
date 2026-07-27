package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.Cdo;
import com.umeng.analytics.pro.cz;
import com.umeng.analytics.pro.dc;
import com.umeng.analytics.pro.di;
import com.umeng.analytics.pro.dj;
import com.umeng.analytics.pro.dp;
import com.umeng.analytics.pro.dr;
import com.umeng.analytics.pro.dt;
import com.umeng.analytics.pro.dv;
import com.umeng.analytics.pro.dw;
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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class d implements dc<d, e>, Serializable, Cloneable {
    public static final Map<e, Cdo> d;
    private static final long e = 2846460275012375038L;
    private static final eg f = new eg("Imprint");
    private static final dw g = new dw("property", ei.k, 1);
    private static final dw h = new dw("version", (byte) 8, 2);
    private static final dw i = new dw("checksum", (byte) 11, 3);
    private static final Map<Class<? extends ej>, ek> j;
    private static final int k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, com.umeng.commonsdk.statistics.proto.e> f18817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18819c;
    private byte l;

    private static class a extends el<d> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(eb ebVar, d dVar) throws di {
            ebVar.j();
            while (true) {
                dw dwVarL = ebVar.l();
                byte b2 = dwVarL.f18445b;
                if (b2 == 0) {
                    break;
                }
                short s = dwVarL.f18446c;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            ee.a(ebVar, b2);
                        } else if (b2 == 11) {
                            dVar.f18819c = ebVar.z();
                            dVar.c(true);
                        } else {
                            ee.a(ebVar, b2);
                        }
                    } else if (b2 == 8) {
                        dVar.f18818b = ebVar.w();
                        dVar.b(true);
                    } else {
                        ee.a(ebVar, b2);
                    }
                } else if (b2 == 13) {
                    dy dyVarN = ebVar.n();
                    dVar.f18817a = new HashMap(dyVarN.f18451c * 2);
                    for (int i = 0; i < dyVarN.f18451c; i++) {
                        String strZ = ebVar.z();
                        com.umeng.commonsdk.statistics.proto.e eVar = new com.umeng.commonsdk.statistics.proto.e();
                        eVar.read(ebVar);
                        dVar.f18817a.put(strZ, eVar);
                    }
                    ebVar.o();
                    dVar.a(true);
                } else {
                    ee.a(ebVar, b2);
                }
                ebVar.m();
            }
            ebVar.k();
            if (dVar.h()) {
                dVar.l();
                return;
            }
            throw new ec("Required field 'version' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(eb ebVar, d dVar) throws di {
            dVar.l();
            ebVar.a(d.f);
            if (dVar.f18817a != null) {
                ebVar.a(d.g);
                ebVar.a(new dy((byte) 11, (byte) 12, dVar.f18817a.size()));
                for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.e> entry : dVar.f18817a.entrySet()) {
                    ebVar.a(entry.getKey());
                    entry.getValue().write(ebVar);
                }
                ebVar.e();
                ebVar.c();
            }
            ebVar.a(d.h);
            ebVar.a(dVar.f18818b);
            ebVar.c();
            if (dVar.f18819c != null) {
                ebVar.a(d.i);
                ebVar.a(dVar.f18819c);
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

    private static class c extends em<d> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.ej
        public void a(eb ebVar, d dVar) throws di {
            eh ehVar = (eh) ebVar;
            ehVar.a(dVar.f18817a.size());
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.e> entry : dVar.f18817a.entrySet()) {
                ehVar.a(entry.getKey());
                entry.getValue().write(ehVar);
            }
            ehVar.a(dVar.f18818b);
            ehVar.a(dVar.f18819c);
        }

        @Override // com.umeng.analytics.pro.ej
        public void b(eb ebVar, d dVar) throws di {
            eh ehVar = (eh) ebVar;
            dy dyVar = new dy((byte) 11, (byte) 12, ehVar.w());
            dVar.f18817a = new HashMap(dyVar.f18451c * 2);
            for (int i = 0; i < dyVar.f18451c; i++) {
                String strZ = ehVar.z();
                com.umeng.commonsdk.statistics.proto.e eVar = new com.umeng.commonsdk.statistics.proto.e();
                eVar.read(ehVar);
                dVar.f18817a.put(strZ, eVar);
            }
            dVar.a(true);
            dVar.f18818b = ehVar.w();
            dVar.b(true);
            dVar.f18819c = ehVar.z();
            dVar.c(true);
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.d$d, reason: collision with other inner class name */
    private static class C0657d implements ek {
        private C0657d() {
        }

        @Override // com.umeng.analytics.pro.ek
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    static {
        HashMap map = new HashMap();
        j = map;
        map.put(el.class, new b());
        map.put(em.class, new C0657d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.PROPERTY, new Cdo("property", (byte) 1, new dr(ei.k, new dp((byte) 11), new dt((byte) 12, com.umeng.commonsdk.statistics.proto.e.class))));
        enumMap.put(e.VERSION, new Cdo("version", (byte) 1, new dp((byte) 8)));
        enumMap.put(e.CHECKSUM, new Cdo("checksum", (byte) 1, new dp((byte) 11)));
        Map<e, Cdo> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        d = mapUnmodifiableMap;
        Cdo.a(d.class, mapUnmodifiableMap);
    }

    public d() {
        this.l = (byte) 0;
    }

    @Override // com.umeng.analytics.pro.dc
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d deepCopy() {
        return new d(this);
    }

    public int b() {
        Map<String, com.umeng.commonsdk.statistics.proto.e> map = this.f18817a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public Map<String, com.umeng.commonsdk.statistics.proto.e> c() {
        return this.f18817a;
    }

    @Override // com.umeng.analytics.pro.dc
    public void clear() {
        this.f18817a = null;
        b(false);
        this.f18818b = 0;
        this.f18819c = null;
    }

    public void d() {
        this.f18817a = null;
    }

    public boolean e() {
        return this.f18817a != null;
    }

    public int f() {
        return this.f18818b;
    }

    public void g() {
        this.l = cz.b(this.l, 0);
    }

    public boolean h() {
        return cz.a(this.l, 0);
    }

    public String i() {
        return this.f18819c;
    }

    public void j() {
        this.f18819c = null;
    }

    public boolean k() {
        return this.f18819c != null;
    }

    public void l() throws di {
        if (this.f18817a == null) {
            throw new ec("Required field 'property' was not present! Struct: " + toString());
        }
        if (this.f18819c != null) {
            return;
        }
        throw new ec("Required field 'checksum' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.dc
    public void read(eb ebVar) throws di {
        j.get(ebVar.D()).b().b(ebVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Imprint(");
        sb.append("property:");
        Map<String, com.umeng.commonsdk.statistics.proto.e> map = this.f18817a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f18818b);
        sb.append(", ");
        sb.append("checksum:");
        String str = this.f18819c;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.dc
    public void write(eb ebVar) throws di {
        j.get(ebVar.D()).b().a(ebVar, this);
    }

    public enum e implements dj {
        PROPERTY(1, "property"),
        VERSION(2, "version"),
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
                return PROPERTY;
            }
            if (i == 2) {
                return VERSION;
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

    public void a(String str, com.umeng.commonsdk.statistics.proto.e eVar) {
        if (this.f18817a == null) {
            this.f18817a = new HashMap();
        }
        this.f18817a.put(str, eVar);
    }

    public void b(boolean z) {
        this.l = cz.a(this.l, 0, z);
    }

    public void c(boolean z) {
        if (z) {
            return;
        }
        this.f18819c = null;
    }

    public d(Map<String, com.umeng.commonsdk.statistics.proto.e> map, int i2, String str) {
        this();
        this.f18817a = map;
        this.f18818b = i2;
        b(true);
        this.f18819c = str;
    }

    @Override // com.umeng.analytics.pro.dc
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i2) {
        return e.a(i2);
    }

    public d a(Map<String, com.umeng.commonsdk.statistics.proto.e> map) {
        this.f18817a = map;
        return this;
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.f18817a = null;
    }

    public d a(int i2) {
        this.f18818b = i2;
        b(true);
        return this;
    }

    public d(d dVar) {
        this.l = (byte) 0;
        this.l = dVar.l;
        if (dVar.e()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.e> entry : dVar.f18817a.entrySet()) {
                map.put(entry.getKey(), new com.umeng.commonsdk.statistics.proto.e(entry.getValue()));
            }
            this.f18817a = map;
        }
        this.f18818b = dVar.f18818b;
        if (dVar.k()) {
            this.f18819c = dVar.f18819c;
        }
    }

    public d a(String str) {
        this.f18819c = str;
        return this;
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
            this.l = (byte) 0;
            read(new dv(new en(objectInputStream)));
        } catch (di e2) {
            throw new IOException(e2.getMessage());
        }
    }
}
