package com.umeng.commonsdk.statistics.proto;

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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b implements dc<b, e>, Serializable, Cloneable {
    public static final Map<e, Cdo> d;
    private static final long e = -6496538196005191531L;
    private static final eg f = new eg("IdSnapshot");
    private static final dw g = new dw("identity", (byte) 11, 1);
    private static final dw h = new dw("ts", (byte) 10, 2);
    private static final dw i = new dw("version", (byte) 8, 3);
    private static final Map<Class<? extends ej>, ek> j;
    private static final int k = 0;
    private static final int l = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f18806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18807c;
    private byte m;

    private static class a extends el<b> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(eb ebVar, b bVar) throws di {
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
                        } else if (b2 == 8) {
                            bVar.f18807c = ebVar.w();
                            bVar.c(true);
                        } else {
                            ee.a(ebVar, b2);
                        }
                    } else if (b2 == 10) {
                        bVar.f18806b = ebVar.x();
                        bVar.b(true);
                    } else {
                        ee.a(ebVar, b2);
                    }
                } else if (b2 == 11) {
                    bVar.f18805a = ebVar.z();
                    bVar.a(true);
                } else {
                    ee.a(ebVar, b2);
                }
                ebVar.m();
            }
            ebVar.k();
            if (!bVar.g()) {
                throw new ec("Required field 'ts' was not found in serialized data! Struct: " + toString());
            }
            if (bVar.j()) {
                bVar.k();
                return;
            }
            throw new ec("Required field 'version' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(eb ebVar, b bVar) throws di {
            bVar.k();
            ebVar.a(b.f);
            if (bVar.f18805a != null) {
                ebVar.a(b.g);
                ebVar.a(bVar.f18805a);
                ebVar.c();
            }
            ebVar.a(b.h);
            ebVar.a(bVar.f18806b);
            ebVar.c();
            ebVar.a(b.i);
            ebVar.a(bVar.f18807c);
            ebVar.c();
            ebVar.d();
            ebVar.b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.b$b, reason: collision with other inner class name */
    private static class C0655b implements ek {
        private C0655b() {
        }

        @Override // com.umeng.analytics.pro.ek
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    private static class c extends em<b> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.ej
        public void a(eb ebVar, b bVar) throws di {
            eh ehVar = (eh) ebVar;
            ehVar.a(bVar.f18805a);
            ehVar.a(bVar.f18806b);
            ehVar.a(bVar.f18807c);
        }

        @Override // com.umeng.analytics.pro.ej
        public void b(eb ebVar, b bVar) throws di {
            eh ehVar = (eh) ebVar;
            bVar.f18805a = ehVar.z();
            bVar.a(true);
            bVar.f18806b = ehVar.x();
            bVar.b(true);
            bVar.f18807c = ehVar.w();
            bVar.c(true);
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
        j = map;
        map.put(el.class, new C0655b());
        map.put(em.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.IDENTITY, new Cdo("identity", (byte) 1, new dp((byte) 11)));
        enumMap.put(e.TS, new Cdo("ts", (byte) 1, new dp((byte) 10)));
        enumMap.put(e.VERSION, new Cdo("version", (byte) 1, new dp((byte) 8)));
        Map<e, Cdo> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        d = mapUnmodifiableMap;
        Cdo.a(b.class, mapUnmodifiableMap);
    }

    public b() {
        this.m = (byte) 0;
    }

    @Override // com.umeng.analytics.pro.dc
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b deepCopy() {
        return new b(this);
    }

    public String b() {
        return this.f18805a;
    }

    public void c() {
        this.f18805a = null;
    }

    @Override // com.umeng.analytics.pro.dc
    public void clear() {
        this.f18805a = null;
        b(false);
        this.f18806b = 0L;
        c(false);
        this.f18807c = 0;
    }

    public boolean d() {
        return this.f18805a != null;
    }

    public long e() {
        return this.f18806b;
    }

    public void f() {
        this.m = cz.b(this.m, 0);
    }

    public boolean g() {
        return cz.a(this.m, 0);
    }

    public int h() {
        return this.f18807c;
    }

    public void i() {
        this.m = cz.b(this.m, 1);
    }

    public boolean j() {
        return cz.a(this.m, 1);
    }

    public void k() throws di {
        if (this.f18805a != null) {
            return;
        }
        throw new ec("Required field 'identity' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.dc
    public void read(eb ebVar) throws di {
        j.get(ebVar.D()).b().b(ebVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdSnapshot(");
        sb.append("identity:");
        String str = this.f18805a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f18806b);
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f18807c);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.dc
    public void write(eb ebVar) throws di {
        j.get(ebVar.D()).b().a(ebVar, this);
    }

    public enum e implements dj {
        IDENTITY(1, "identity"),
        TS(2, "ts"),
        VERSION(3, "version");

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
                return IDENTITY;
            }
            if (i == 2) {
                return TS;
            }
            if (i != 3) {
                return null;
            }
            return VERSION;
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

    public b a(String str) {
        this.f18805a = str;
        return this;
    }

    public void b(boolean z) {
        this.m = cz.a(this.m, 0, z);
    }

    public void c(boolean z) {
        this.m = cz.a(this.m, 1, z);
    }

    public b(String str, long j2, int i2) {
        this();
        this.f18805a = str;
        this.f18806b = j2;
        b(true);
        this.f18807c = i2;
        c(true);
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.f18805a = null;
    }

    @Override // com.umeng.analytics.pro.dc
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i2) {
        return e.a(i2);
    }

    public b a(long j2) {
        this.f18806b = j2;
        b(true);
        return this;
    }

    public b a(int i2) {
        this.f18807c = i2;
        c(true);
        return this;
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new dv(new en(objectOutputStream)));
        } catch (di e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public b(b bVar) {
        this.m = (byte) 0;
        this.m = bVar.m;
        if (bVar.d()) {
            this.f18805a = bVar.f18805a;
        }
        this.f18806b = bVar.f18806b;
        this.f18807c = bVar.f18807c;
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.m = (byte) 0;
            read(new dv(new en(objectInputStream)));
        } catch (di e2) {
            throw new IOException(e2.getMessage());
        }
    }
}
