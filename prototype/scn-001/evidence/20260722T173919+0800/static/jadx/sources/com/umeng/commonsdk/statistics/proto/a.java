package com.umeng.commonsdk.statistics.proto;

import anet.channel.strategy.dispatch.DispatchConstants;
import com.umeng.analytics.pro.Cdo;
import com.umeng.analytics.pro.cz;
import com.umeng.analytics.pro.dc;
import com.umeng.analytics.pro.di;
import com.umeng.analytics.pro.dj;
import com.umeng.analytics.pro.dp;
import com.umeng.analytics.pro.dv;
import com.umeng.analytics.pro.dw;
import com.umeng.analytics.pro.eb;
import com.umeng.analytics.pro.ec;
import com.umeng.analytics.pro.ee;
import com.umeng.analytics.pro.eg;
import com.umeng.analytics.pro.eh;
import com.umeng.analytics.pro.ej;
import com.umeng.analytics.pro.ek;
import com.umeng.analytics.pro.el;
import com.umeng.analytics.pro.em;
import com.umeng.analytics.pro.en;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a implements dc<a, e>, Serializable, Cloneable {
    public static final Map<e, Cdo> e;
    private static final long f = 9132678615281394583L;
    private static final eg g = new eg("IdJournal");
    private static final dw h = new dw(DispatchConstants.DOMAIN, (byte) 11, 1);
    private static final dw i = new dw("old_id", (byte) 11, 2);
    private static final dw j = new dw("new_id", (byte) 11, 3);
    private static final dw k = new dw("ts", (byte) 10, 4);
    private static final Map<Class<? extends ej>, ek> l;
    private static final int m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18801c;
    public long d;
    private byte n;
    private e[] o;

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.a$a, reason: collision with other inner class name */
    private static class C0654a extends el<a> {
        private C0654a() {
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(eb ebVar, a aVar) throws di {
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
                            if (s != 4) {
                                ee.a(ebVar, b2);
                            } else if (b2 == 10) {
                                aVar.d = ebVar.x();
                                aVar.d(true);
                            } else {
                                ee.a(ebVar, b2);
                            }
                        } else if (b2 == 11) {
                            aVar.f18801c = ebVar.z();
                            aVar.c(true);
                        } else {
                            ee.a(ebVar, b2);
                        }
                    } else if (b2 == 11) {
                        aVar.f18800b = ebVar.z();
                        aVar.b(true);
                    } else {
                        ee.a(ebVar, b2);
                    }
                } else if (b2 == 11) {
                    aVar.f18799a = ebVar.z();
                    aVar.a(true);
                } else {
                    ee.a(ebVar, b2);
                }
                ebVar.m();
            }
            ebVar.k();
            if (aVar.m()) {
                aVar.n();
                return;
            }
            throw new ec("Required field 'ts' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(eb ebVar, a aVar) throws di {
            aVar.n();
            ebVar.a(a.g);
            if (aVar.f18799a != null) {
                ebVar.a(a.h);
                ebVar.a(aVar.f18799a);
                ebVar.c();
            }
            if (aVar.f18800b != null && aVar.g()) {
                ebVar.a(a.i);
                ebVar.a(aVar.f18800b);
                ebVar.c();
            }
            if (aVar.f18801c != null) {
                ebVar.a(a.j);
                ebVar.a(aVar.f18801c);
                ebVar.c();
            }
            ebVar.a(a.k);
            ebVar.a(aVar.d);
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
        public C0654a b() {
            return new C0654a();
        }
    }

    private static class c extends em<a> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.ej
        public void a(eb ebVar, a aVar) throws di {
            eh ehVar = (eh) ebVar;
            ehVar.a(aVar.f18799a);
            ehVar.a(aVar.f18801c);
            ehVar.a(aVar.d);
            BitSet bitSet = new BitSet();
            if (aVar.g()) {
                bitSet.set(0);
            }
            ehVar.a(bitSet, 1);
            if (aVar.g()) {
                ehVar.a(aVar.f18800b);
            }
        }

        @Override // com.umeng.analytics.pro.ej
        public void b(eb ebVar, a aVar) throws di {
            eh ehVar = (eh) ebVar;
            aVar.f18799a = ehVar.z();
            aVar.a(true);
            aVar.f18801c = ehVar.z();
            aVar.c(true);
            aVar.d = ehVar.x();
            aVar.d(true);
            if (ehVar.b(1).get(0)) {
                aVar.f18800b = ehVar.z();
                aVar.b(true);
            }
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
        l = map;
        map.put(el.class, new b());
        map.put(em.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.DOMAIN, new Cdo(DispatchConstants.DOMAIN, (byte) 1, new dp((byte) 11)));
        enumMap.put(e.OLD_ID, new Cdo("old_id", (byte) 2, new dp((byte) 11)));
        enumMap.put(e.NEW_ID, new Cdo("new_id", (byte) 1, new dp((byte) 11)));
        enumMap.put(e.TS, new Cdo("ts", (byte) 1, new dp((byte) 10)));
        Map<e, Cdo> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        e = mapUnmodifiableMap;
        Cdo.a(a.class, mapUnmodifiableMap);
    }

    public a() {
        this.n = (byte) 0;
        this.o = new e[]{e.OLD_ID};
    }

    @Override // com.umeng.analytics.pro.dc
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a deepCopy() {
        return new a(this);
    }

    public String b() {
        return this.f18799a;
    }

    public void c() {
        this.f18799a = null;
    }

    @Override // com.umeng.analytics.pro.dc
    public void clear() {
        this.f18799a = null;
        this.f18800b = null;
        this.f18801c = null;
        d(false);
        this.d = 0L;
    }

    public boolean d() {
        return this.f18799a != null;
    }

    public String e() {
        return this.f18800b;
    }

    public void f() {
        this.f18800b = null;
    }

    public boolean g() {
        return this.f18800b != null;
    }

    public String h() {
        return this.f18801c;
    }

    public void i() {
        this.f18801c = null;
    }

    public boolean j() {
        return this.f18801c != null;
    }

    public long k() {
        return this.d;
    }

    public void l() {
        this.n = cz.b(this.n, 0);
    }

    public boolean m() {
        return cz.a(this.n, 0);
    }

    public void n() throws di {
        if (this.f18799a == null) {
            throw new ec("Required field 'domain' was not present! Struct: " + toString());
        }
        if (this.f18801c != null) {
            return;
        }
        throw new ec("Required field 'new_id' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.dc
    public void read(eb ebVar) throws di {
        l.get(ebVar.D()).b().b(ebVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdJournal(");
        sb.append("domain:");
        String str = this.f18799a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (g()) {
            sb.append(", ");
            sb.append("old_id:");
            String str2 = this.f18800b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("new_id:");
        String str3 = this.f18801c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.d);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.dc
    public void write(eb ebVar) throws di {
        l.get(ebVar.D()).b().a(ebVar, this);
    }

    public enum e implements dj {
        DOMAIN(1, DispatchConstants.DOMAIN),
        OLD_ID(2, "old_id"),
        NEW_ID(3, "new_id"),
        TS(4, "ts");

        private static final Map<String, e> e = new HashMap();
        private final short f;
        private final String g;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                e.put(eVar.b(), eVar);
            }
        }

        e(short s, String str) {
            this.f = s;
            this.g = str;
        }

        public static e a(int i) {
            if (i == 1) {
                return DOMAIN;
            }
            if (i == 2) {
                return OLD_ID;
            }
            if (i == 3) {
                return NEW_ID;
            }
            if (i != 4) {
                return null;
            }
            return TS;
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
            return this.g;
        }

        public static e a(String str) {
            return e.get(str);
        }

        @Override // com.umeng.analytics.pro.dj
        public short a() {
            return this.f;
        }
    }

    public a a(String str) {
        this.f18799a = str;
        return this;
    }

    public a b(String str) {
        this.f18800b = str;
        return this;
    }

    public a c(String str) {
        this.f18801c = str;
        return this;
    }

    public void d(boolean z) {
        this.n = cz.a(this.n, 0, z);
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.f18799a = null;
    }

    public void b(boolean z) {
        if (z) {
            return;
        }
        this.f18800b = null;
    }

    public void c(boolean z) {
        if (z) {
            return;
        }
        this.f18801c = null;
    }

    public a(String str, String str2, long j2) {
        this();
        this.f18799a = str;
        this.f18801c = str2;
        this.d = j2;
        d(true);
    }

    public a a(long j2) {
        this.d = j2;
        d(true);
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

    public a(a aVar) {
        this.n = (byte) 0;
        this.o = new e[]{e.OLD_ID};
        this.n = aVar.n;
        if (aVar.d()) {
            this.f18799a = aVar.f18799a;
        }
        if (aVar.g()) {
            this.f18800b = aVar.f18800b;
        }
        if (aVar.j()) {
            this.f18801c = aVar.f18801c;
        }
        this.d = aVar.d;
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.n = (byte) 0;
            read(new dv(new en(objectInputStream)));
        } catch (di e2) {
            throw new IOException(e2.getMessage());
        }
    }
}
