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
public class e implements dc<e, EnumC0658e>, Serializable, Cloneable {
    public static final Map<EnumC0658e, Cdo> d;
    private static final long e = 7501688097813630241L;
    private static final eg f = new eg("ImprintValue");
    private static final dw g = new dw("value", (byte) 11, 1);
    private static final dw h = new dw("ts", (byte) 10, 2);
    private static final dw i = new dw("guid", (byte) 11, 3);
    private static final Map<Class<? extends ej>, ek> j;
    private static final int k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f18824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18825c;
    private byte l;
    private EnumC0658e[] m;

    private static class a extends el<e> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(eb ebVar, e eVar) throws di {
            ebVar.j();
            while (true) {
                dw dwVarL = ebVar.l();
                byte b2 = dwVarL.f18445b;
                if (b2 == 0) {
                    ebVar.k();
                    eVar.k();
                    return;
                }
                short s = dwVarL.f18446c;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            ee.a(ebVar, b2);
                        } else if (b2 == 11) {
                            eVar.f18825c = ebVar.z();
                            eVar.c(true);
                        } else {
                            ee.a(ebVar, b2);
                        }
                    } else if (b2 == 10) {
                        eVar.f18824b = ebVar.x();
                        eVar.b(true);
                    } else {
                        ee.a(ebVar, b2);
                    }
                } else if (b2 == 11) {
                    eVar.f18823a = ebVar.z();
                    eVar.a(true);
                } else {
                    ee.a(ebVar, b2);
                }
                ebVar.m();
            }
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(eb ebVar, e eVar) throws di {
            eVar.k();
            ebVar.a(e.f);
            if (eVar.f18823a != null && eVar.d()) {
                ebVar.a(e.g);
                ebVar.a(eVar.f18823a);
                ebVar.c();
            }
            if (eVar.g()) {
                ebVar.a(e.h);
                ebVar.a(eVar.f18824b);
                ebVar.c();
            }
            if (eVar.f18825c != null && eVar.j()) {
                ebVar.a(e.i);
                ebVar.a(eVar.f18825c);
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

    private static class c extends em<e> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.ej
        public void a(eb ebVar, e eVar) throws di {
            eh ehVar = (eh) ebVar;
            BitSet bitSet = new BitSet();
            if (eVar.d()) {
                bitSet.set(0);
            }
            if (eVar.g()) {
                bitSet.set(1);
            }
            if (eVar.j()) {
                bitSet.set(2);
            }
            ehVar.a(bitSet, 3);
            if (eVar.d()) {
                ehVar.a(eVar.f18823a);
            }
            if (eVar.g()) {
                ehVar.a(eVar.f18824b);
            }
            if (eVar.j()) {
                ehVar.a(eVar.f18825c);
            }
        }

        @Override // com.umeng.analytics.pro.ej
        public void b(eb ebVar, e eVar) throws di {
            eh ehVar = (eh) ebVar;
            BitSet bitSetB = ehVar.b(3);
            if (bitSetB.get(0)) {
                eVar.f18823a = ehVar.z();
                eVar.a(true);
            }
            if (bitSetB.get(1)) {
                eVar.f18824b = ehVar.x();
                eVar.b(true);
            }
            if (bitSetB.get(2)) {
                eVar.f18825c = ehVar.z();
                eVar.c(true);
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
        j = map;
        map.put(el.class, new b());
        map.put(em.class, new d());
        EnumMap enumMap = new EnumMap(EnumC0658e.class);
        enumMap.put(EnumC0658e.VALUE, new Cdo("value", (byte) 2, new dp((byte) 11)));
        enumMap.put(EnumC0658e.TS, new Cdo("ts", (byte) 2, new dp((byte) 10)));
        enumMap.put(EnumC0658e.GUID, new Cdo("guid", (byte) 2, new dp((byte) 11)));
        Map<EnumC0658e, Cdo> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        d = mapUnmodifiableMap;
        Cdo.a(e.class, mapUnmodifiableMap);
    }

    public e() {
        this.l = (byte) 0;
        this.m = new EnumC0658e[]{EnumC0658e.VALUE, EnumC0658e.TS, EnumC0658e.GUID};
    }

    @Override // com.umeng.analytics.pro.dc
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e deepCopy() {
        return new e(this);
    }

    public String b() {
        return this.f18823a;
    }

    public void c() {
        this.f18823a = null;
    }

    @Override // com.umeng.analytics.pro.dc
    public void clear() {
        this.f18823a = null;
        b(false);
        this.f18824b = 0L;
        this.f18825c = null;
    }

    public boolean d() {
        return this.f18823a != null;
    }

    public long e() {
        return this.f18824b;
    }

    public void f() {
        this.l = cz.b(this.l, 0);
    }

    public boolean g() {
        return cz.a(this.l, 0);
    }

    public String h() {
        return this.f18825c;
    }

    public void i() {
        this.f18825c = null;
    }

    public boolean j() {
        return this.f18825c != null;
    }

    public void k() throws di {
    }

    @Override // com.umeng.analytics.pro.dc
    public void read(eb ebVar) throws di {
        j.get(ebVar.D()).b().b(ebVar, this);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ImprintValue(");
        if (d()) {
            sb.append("value:");
            String str = this.f18823a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("ts:");
        sb.append(this.f18824b);
        sb.append(", ");
        sb.append("guid:");
        String str2 = this.f18825c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.dc
    public void write(eb ebVar) throws di {
        j.get(ebVar.D()).b().a(ebVar, this);
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.e$e, reason: collision with other inner class name */
    public enum EnumC0658e implements dj {
        VALUE(1, "value"),
        TS(2, "ts"),
        GUID(3, "guid");

        private static final Map<String, EnumC0658e> d = new HashMap();
        private final short e;
        private final String f;

        static {
            for (EnumC0658e enumC0658e : EnumSet.allOf(EnumC0658e.class)) {
                d.put(enumC0658e.b(), enumC0658e);
            }
        }

        EnumC0658e(short s, String str) {
            this.e = s;
            this.f = str;
        }

        public static EnumC0658e a(int i) {
            if (i == 1) {
                return VALUE;
            }
            if (i == 2) {
                return TS;
            }
            if (i != 3) {
                return null;
            }
            return GUID;
        }

        public static EnumC0658e b(int i) {
            EnumC0658e enumC0658eA = a(i);
            if (enumC0658eA != null) {
                return enumC0658eA;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.dj
        public String b() {
            return this.f;
        }

        public static EnumC0658e a(String str) {
            return d.get(str);
        }

        @Override // com.umeng.analytics.pro.dj
        public short a() {
            return this.e;
        }
    }

    public e a(String str) {
        this.f18823a = str;
        return this;
    }

    public void b(boolean z) {
        this.l = cz.a(this.l, 0, z);
    }

    public void c(boolean z) {
        if (z) {
            return;
        }
        this.f18825c = null;
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.f18823a = null;
    }

    public e b(String str) {
        this.f18825c = str;
        return this;
    }

    public e(long j2, String str) {
        this();
        this.f18824b = j2;
        b(true);
        this.f18825c = str;
    }

    public e a(long j2) {
        this.f18824b = j2;
        b(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.dc
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public EnumC0658e fieldForId(int i2) {
        return EnumC0658e.a(i2);
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new dv(new en(objectOutputStream)));
        } catch (di e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public e(e eVar) {
        this.l = (byte) 0;
        this.m = new EnumC0658e[]{EnumC0658e.VALUE, EnumC0658e.TS, EnumC0658e.GUID};
        this.l = eVar.l;
        if (eVar.d()) {
            this.f18823a = eVar.f18823a;
        }
        this.f18824b = eVar.f18824b;
        if (eVar.j()) {
            this.f18825c = eVar.f18825c;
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
