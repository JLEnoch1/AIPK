package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class bu implements dc<bu, e>, Serializable, Cloneable {
    private static final int A = 2;
    private static final int B = 3;
    public static final Map<e, Cdo> k;
    private static final long l = 420342210744516016L;
    private static final eg m = new eg("UMEnvelope");
    private static final dw n = new dw("version", (byte) 11, 1);
    private static final dw o = new dw("address", (byte) 11, 2);
    private static final dw p = new dw(com.umeng.ccg.a.A, (byte) 11, 3);
    private static final dw q = new dw("serial_num", (byte) 8, 4);
    private static final dw r = new dw("ts_secs", (byte) 8, 5);
    private static final dw s = new dw("length", (byte) 8, 6);
    private static final dw t = new dw("entity", (byte) 11, 7);
    private static final dw u = new dw("guid", (byte) 11, 8);
    private static final dw v = new dw("checksum", (byte) 11, 9);
    private static final dw w = new dw("codex", (byte) 8, 10);
    private static final Map<Class<? extends ej>, ek> x;
    private static final int y = 0;
    private static final int z = 1;
    private byte C;
    private e[] D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18309c;
    public int d;
    public int e;
    public int f;
    public ByteBuffer g;
    public String h;
    public String i;
    public int j;

    private static class a extends el<bu> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(eb ebVar, bu buVar) throws di {
            ebVar.j();
            while (true) {
                dw dwVarL = ebVar.l();
                byte b2 = dwVarL.f18445b;
                if (b2 == 0) {
                    ebVar.k();
                    if (!buVar.m()) {
                        throw new ec("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                    }
                    if (!buVar.p()) {
                        throw new ec("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    }
                    if (buVar.s()) {
                        buVar.G();
                        return;
                    }
                    throw new ec("Required field 'length' was not found in serialized data! Struct: " + toString());
                }
                switch (dwVarL.f18446c) {
                    case 1:
                        if (b2 != 11) {
                            ee.a(ebVar, b2);
                        } else {
                            buVar.f18307a = ebVar.z();
                            buVar.a(true);
                        }
                        break;
                    case 2:
                        if (b2 != 11) {
                            ee.a(ebVar, b2);
                        } else {
                            buVar.f18308b = ebVar.z();
                            buVar.b(true);
                        }
                        break;
                    case 3:
                        if (b2 != 11) {
                            ee.a(ebVar, b2);
                        } else {
                            buVar.f18309c = ebVar.z();
                            buVar.c(true);
                        }
                        break;
                    case 4:
                        if (b2 != 8) {
                            ee.a(ebVar, b2);
                        } else {
                            buVar.d = ebVar.w();
                            buVar.d(true);
                        }
                        break;
                    case 5:
                        if (b2 != 8) {
                            ee.a(ebVar, b2);
                        } else {
                            buVar.e = ebVar.w();
                            buVar.e(true);
                        }
                        break;
                    case 6:
                        if (b2 != 8) {
                            ee.a(ebVar, b2);
                        } else {
                            buVar.f = ebVar.w();
                            buVar.f(true);
                        }
                        break;
                    case 7:
                        if (b2 != 11) {
                            ee.a(ebVar, b2);
                        } else {
                            buVar.g = ebVar.A();
                            buVar.g(true);
                        }
                        break;
                    case 8:
                        if (b2 != 11) {
                            ee.a(ebVar, b2);
                        } else {
                            buVar.h = ebVar.z();
                            buVar.h(true);
                        }
                        break;
                    case 9:
                        if (b2 != 11) {
                            ee.a(ebVar, b2);
                        } else {
                            buVar.i = ebVar.z();
                            buVar.i(true);
                        }
                        break;
                    case 10:
                        if (b2 != 8) {
                            ee.a(ebVar, b2);
                        } else {
                            buVar.j = ebVar.w();
                            buVar.j(true);
                        }
                        break;
                    default:
                        ee.a(ebVar, b2);
                        break;
                }
                ebVar.m();
            }
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(eb ebVar, bu buVar) throws di {
            buVar.G();
            ebVar.a(bu.m);
            if (buVar.f18307a != null) {
                ebVar.a(bu.n);
                ebVar.a(buVar.f18307a);
                ebVar.c();
            }
            if (buVar.f18308b != null) {
                ebVar.a(bu.o);
                ebVar.a(buVar.f18308b);
                ebVar.c();
            }
            if (buVar.f18309c != null) {
                ebVar.a(bu.p);
                ebVar.a(buVar.f18309c);
                ebVar.c();
            }
            ebVar.a(bu.q);
            ebVar.a(buVar.d);
            ebVar.c();
            ebVar.a(bu.r);
            ebVar.a(buVar.e);
            ebVar.c();
            ebVar.a(bu.s);
            ebVar.a(buVar.f);
            ebVar.c();
            if (buVar.g != null) {
                ebVar.a(bu.t);
                ebVar.a(buVar.g);
                ebVar.c();
            }
            if (buVar.h != null) {
                ebVar.a(bu.u);
                ebVar.a(buVar.h);
                ebVar.c();
            }
            if (buVar.i != null) {
                ebVar.a(bu.v);
                ebVar.a(buVar.i);
                ebVar.c();
            }
            if (buVar.F()) {
                ebVar.a(bu.w);
                ebVar.a(buVar.j);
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

    private static class c extends em<bu> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.ej
        public void a(eb ebVar, bu buVar) throws di {
            eh ehVar = (eh) ebVar;
            ehVar.a(buVar.f18307a);
            ehVar.a(buVar.f18308b);
            ehVar.a(buVar.f18309c);
            ehVar.a(buVar.d);
            ehVar.a(buVar.e);
            ehVar.a(buVar.f);
            ehVar.a(buVar.g);
            ehVar.a(buVar.h);
            ehVar.a(buVar.i);
            BitSet bitSet = new BitSet();
            if (buVar.F()) {
                bitSet.set(0);
            }
            ehVar.a(bitSet, 1);
            if (buVar.F()) {
                ehVar.a(buVar.j);
            }
        }

        @Override // com.umeng.analytics.pro.ej
        public void b(eb ebVar, bu buVar) throws di {
            eh ehVar = (eh) ebVar;
            buVar.f18307a = ehVar.z();
            buVar.a(true);
            buVar.f18308b = ehVar.z();
            buVar.b(true);
            buVar.f18309c = ehVar.z();
            buVar.c(true);
            buVar.d = ehVar.w();
            buVar.d(true);
            buVar.e = ehVar.w();
            buVar.e(true);
            buVar.f = ehVar.w();
            buVar.f(true);
            buVar.g = ehVar.A();
            buVar.g(true);
            buVar.h = ehVar.z();
            buVar.h(true);
            buVar.i = ehVar.z();
            buVar.i(true);
            if (ehVar.b(1).get(0)) {
                buVar.j = ehVar.w();
                buVar.j(true);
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
        x = map;
        map.put(el.class, new b());
        map.put(em.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.VERSION, new Cdo("version", (byte) 1, new dp((byte) 11)));
        enumMap.put(e.ADDRESS, new Cdo("address", (byte) 1, new dp((byte) 11)));
        enumMap.put(e.SIGNATURE, new Cdo(com.umeng.ccg.a.A, (byte) 1, new dp((byte) 11)));
        enumMap.put(e.SERIAL_NUM, new Cdo("serial_num", (byte) 1, new dp((byte) 8)));
        enumMap.put(e.TS_SECS, new Cdo("ts_secs", (byte) 1, new dp((byte) 8)));
        enumMap.put(e.LENGTH, new Cdo("length", (byte) 1, new dp((byte) 8)));
        enumMap.put(e.ENTITY, new Cdo("entity", (byte) 1, new dp((byte) 11, true)));
        enumMap.put(e.GUID, new Cdo("guid", (byte) 1, new dp((byte) 11)));
        enumMap.put(e.CHECKSUM, new Cdo("checksum", (byte) 1, new dp((byte) 11)));
        enumMap.put(e.CODEX, new Cdo("codex", (byte) 2, new dp((byte) 8)));
        Map<e, Cdo> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        k = mapUnmodifiableMap;
        Cdo.a(bu.class, mapUnmodifiableMap);
    }

    public bu() {
        this.C = (byte) 0;
        this.D = new e[]{e.CODEX};
    }

    public String A() {
        return this.i;
    }

    public void B() {
        this.i = null;
    }

    public boolean C() {
        return this.i != null;
    }

    public int D() {
        return this.j;
    }

    public void E() {
        this.C = cz.b(this.C, 3);
    }

    public boolean F() {
        return cz.a(this.C, 3);
    }

    public void G() throws di {
        if (this.f18307a == null) {
            throw new ec("Required field 'version' was not present! Struct: " + toString());
        }
        if (this.f18308b == null) {
            throw new ec("Required field 'address' was not present! Struct: " + toString());
        }
        if (this.f18309c == null) {
            throw new ec("Required field 'signature' was not present! Struct: " + toString());
        }
        if (this.g == null) {
            throw new ec("Required field 'entity' was not present! Struct: " + toString());
        }
        if (this.h == null) {
            throw new ec("Required field 'guid' was not present! Struct: " + toString());
        }
        if (this.i != null) {
            return;
        }
        throw new ec("Required field 'checksum' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.dc
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public bu deepCopy() {
        return new bu(this);
    }

    public String b() {
        return this.f18307a;
    }

    public void c() {
        this.f18307a = null;
    }

    @Override // com.umeng.analytics.pro.dc
    public void clear() {
        this.f18307a = null;
        this.f18308b = null;
        this.f18309c = null;
        d(false);
        this.d = 0;
        e(false);
        this.e = 0;
        f(false);
        this.f = 0;
        this.g = null;
        this.h = null;
        this.i = null;
        j(false);
        this.j = 0;
    }

    public boolean d() {
        return this.f18307a != null;
    }

    public String e() {
        return this.f18308b;
    }

    public void f() {
        this.f18308b = null;
    }

    public boolean g() {
        return this.f18308b != null;
    }

    public String h() {
        return this.f18309c;
    }

    public void i() {
        this.f18309c = null;
    }

    public boolean j() {
        return this.f18309c != null;
    }

    public int k() {
        return this.d;
    }

    public void l() {
        this.C = cz.b(this.C, 0);
    }

    public boolean m() {
        return cz.a(this.C, 0);
    }

    public int n() {
        return this.e;
    }

    public void o() {
        this.C = cz.b(this.C, 1);
    }

    public boolean p() {
        return cz.a(this.C, 1);
    }

    public int q() {
        return this.f;
    }

    public void r() {
        this.C = cz.b(this.C, 2);
    }

    @Override // com.umeng.analytics.pro.dc
    public void read(eb ebVar) throws di {
        x.get(ebVar.D()).b().b(ebVar, this);
    }

    public boolean s() {
        return cz.a(this.C, 2);
    }

    public byte[] t() {
        a(dd.c(this.g));
        ByteBuffer byteBuffer = this.g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMEnvelope(");
        sb.append("version:");
        String str = this.f18307a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("address:");
        String str2 = this.f18308b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("signature:");
        String str3 = this.f18309c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.d);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.e);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f);
        sb.append(", ");
        sb.append("entity:");
        ByteBuffer byteBuffer = this.g;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            dd.a(byteBuffer, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        String str4 = this.h;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("checksum:");
        String str5 = this.i;
        if (str5 == null) {
            sb.append("null");
        } else {
            sb.append(str5);
        }
        if (F()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.j);
        }
        sb.append(")");
        return sb.toString();
    }

    public ByteBuffer u() {
        return this.g;
    }

    public void v() {
        this.g = null;
    }

    public boolean w() {
        return this.g != null;
    }

    @Override // com.umeng.analytics.pro.dc
    public void write(eb ebVar) throws di {
        x.get(ebVar.D()).b().a(ebVar, this);
    }

    public String x() {
        return this.h;
    }

    public void y() {
        this.h = null;
    }

    public boolean z() {
        return this.h != null;
    }

    public enum e implements dj {
        VERSION(1, "version"),
        ADDRESS(2, "address"),
        SIGNATURE(3, com.umeng.ccg.a.A),
        SERIAL_NUM(4, "serial_num"),
        TS_SECS(5, "ts_secs"),
        LENGTH(6, "length"),
        ENTITY(7, "entity"),
        GUID(8, "guid"),
        CHECKSUM(9, "checksum"),
        CODEX(10, "codex");

        private static final Map<String, e> k = new HashMap();
        private final short l;
        private final String m;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                k.put(eVar.b(), eVar);
            }
        }

        e(short s, String str) {
            this.l = s;
            this.m = str;
        }

        public static e a(int i) {
            switch (i) {
                case 1:
                    return VERSION;
                case 2:
                    return ADDRESS;
                case 3:
                    return SIGNATURE;
                case 4:
                    return SERIAL_NUM;
                case 5:
                    return TS_SECS;
                case 6:
                    return LENGTH;
                case 7:
                    return ENTITY;
                case 8:
                    return GUID;
                case 9:
                    return CHECKSUM;
                case 10:
                    return CODEX;
                default:
                    return null;
            }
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
            return this.m;
        }

        public static e a(String str) {
            return k.get(str);
        }

        @Override // com.umeng.analytics.pro.dj
        public short a() {
            return this.l;
        }
    }

    public bu a(String str) {
        this.f18307a = str;
        return this;
    }

    public bu b(String str) {
        this.f18308b = str;
        return this;
    }

    public bu c(String str) {
        this.f18309c = str;
        return this;
    }

    public void d(boolean z2) {
        this.C = cz.a(this.C, 0, z2);
    }

    public void e(boolean z2) {
        this.C = cz.a(this.C, 1, z2);
    }

    public void f(boolean z2) {
        this.C = cz.a(this.C, 2, z2);
    }

    public void g(boolean z2) {
        if (z2) {
            return;
        }
        this.g = null;
    }

    public void h(boolean z2) {
        if (z2) {
            return;
        }
        this.h = null;
    }

    public void i(boolean z2) {
        if (z2) {
            return;
        }
        this.i = null;
    }

    public void j(boolean z2) {
        this.C = cz.a(this.C, 3, z2);
    }

    public void a(boolean z2) {
        if (z2) {
            return;
        }
        this.f18307a = null;
    }

    public void b(boolean z2) {
        if (z2) {
            return;
        }
        this.f18308b = null;
    }

    public void c(boolean z2) {
        if (z2) {
            return;
        }
        this.f18309c = null;
    }

    public bu d(String str) {
        this.h = str;
        return this;
    }

    public bu e(String str) {
        this.i = str;
        return this;
    }

    public bu(String str, String str2, String str3, int i, int i2, int i3, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f18307a = str;
        this.f18308b = str2;
        this.f18309c = str3;
        this.d = i;
        d(true);
        this.e = i2;
        e(true);
        this.f = i3;
        f(true);
        this.g = byteBuffer;
        this.h = str4;
        this.i = str5;
    }

    public bu a(int i) {
        this.d = i;
        d(true);
        return this;
    }

    public bu b(int i) {
        this.e = i;
        e(true);
        return this;
    }

    public bu c(int i) {
        this.f = i;
        f(true);
        return this;
    }

    public bu d(int i) {
        this.j = i;
        j(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.dc
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i) {
        return e.a(i);
    }

    public bu a(byte[] bArr) {
        a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    public bu a(ByteBuffer byteBuffer) {
        this.g = byteBuffer;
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
            this.C = (byte) 0;
            read(new dv(new en(objectInputStream)));
        } catch (di e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public bu(bu buVar) {
        this.C = (byte) 0;
        this.D = new e[]{e.CODEX};
        this.C = buVar.C;
        if (buVar.d()) {
            this.f18307a = buVar.f18307a;
        }
        if (buVar.g()) {
            this.f18308b = buVar.f18308b;
        }
        if (buVar.j()) {
            this.f18309c = buVar.f18309c;
        }
        this.d = buVar.d;
        this.e = buVar.e;
        this.f = buVar.f;
        if (buVar.w()) {
            this.g = dd.d(buVar.g);
        }
        if (buVar.z()) {
            this.h = buVar.h;
        }
        if (buVar.C()) {
            this.i = buVar.i;
        }
        this.j = buVar.j;
    }
}
