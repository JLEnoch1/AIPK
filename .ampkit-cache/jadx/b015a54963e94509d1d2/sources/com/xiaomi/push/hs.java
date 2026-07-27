package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class hs implements iq<hs, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f683a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f684a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f685a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f686a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f687a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f688a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f689b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f690b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Map<String, String> f691b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f692c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f693c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public Map<String, String> f694c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f695d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f696e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f682a = new jg("PushMetaInfo");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19597a = new iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19598b = new iy("", (byte) 10, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19599c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 11, 5);
    private static final iy f = new iy("", (byte) 8, 6);
    private static final iy g = new iy("", (byte) 11, 7);
    private static final iy h = new iy("", (byte) 8, 8);
    private static final iy i = new iy("", (byte) 8, 9);
    private static final iy j = new iy("", com.umeng.analytics.pro.ei.k, 10);
    private static final iy k = new iy("", com.umeng.analytics.pro.ei.k, 11);
    private static final iy l = new iy("", (byte) 2, 12);
    private static final iy m = new iy("", com.umeng.analytics.pro.ei.k, 13);

    public hs() {
        this.f686a = new BitSet(5);
        this.f688a = false;
    }

    public hs(hs hsVar) {
        BitSet bitSet = new BitSet(5);
        this.f686a = bitSet;
        bitSet.clear();
        this.f686a.or(hsVar.f686a);
        if (hsVar.m548a()) {
            this.f685a = hsVar.f685a;
        }
        this.f684a = hsVar.f684a;
        if (hsVar.m554c()) {
            this.f690b = hsVar.f690b;
        }
        if (hsVar.m555d()) {
            this.f693c = hsVar.f693c;
        }
        if (hsVar.e()) {
            this.f695d = hsVar.f695d;
        }
        this.f683a = hsVar.f683a;
        if (hsVar.g()) {
            this.f696e = hsVar.f696e;
        }
        this.f689b = hsVar.f689b;
        this.f692c = hsVar.f692c;
        if (hsVar.j()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, String> entry : hsVar.f687a.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            this.f687a = map;
        }
        if (hsVar.k()) {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, String> entry2 : hsVar.f691b.entrySet()) {
                map2.put(entry2.getKey(), entry2.getValue());
            }
            this.f691b = map2;
        }
        this.f688a = hsVar.f688a;
        if (hsVar.n()) {
            HashMap map3 = new HashMap();
            for (Map.Entry<String, String> entry3 : hsVar.f694c.entrySet()) {
                map3.put(entry3.getKey(), entry3.getValue());
            }
            this.f694c = map3;
        }
    }

    public int a() {
        return this.f683a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hs hsVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        int iA10;
        int iA11;
        int iA12;
        int iA13;
        if (!getClass().equals(hsVar.getClass())) {
            return getClass().getName().compareTo(hsVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m548a()).compareTo(Boolean.valueOf(hsVar.m548a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m548a() && (iA13 = ir.a(this.f685a, hsVar.f685a)) != 0) {
            return iA13;
        }
        int iCompareTo2 = Boolean.valueOf(m552b()).compareTo(Boolean.valueOf(hsVar.m552b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m552b() && (iA12 = ir.a(this.f684a, hsVar.f684a)) != 0) {
            return iA12;
        }
        int iCompareTo3 = Boolean.valueOf(m554c()).compareTo(Boolean.valueOf(hsVar.m554c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m554c() && (iA11 = ir.a(this.f690b, hsVar.f690b)) != 0) {
            return iA11;
        }
        int iCompareTo4 = Boolean.valueOf(m555d()).compareTo(Boolean.valueOf(hsVar.m555d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m555d() && (iA10 = ir.a(this.f693c, hsVar.f693c)) != 0) {
            return iA10;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hsVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA9 = ir.a(this.f695d, hsVar.f695d)) != 0) {
            return iA9;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hsVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA8 = ir.a(this.f683a, hsVar.f683a)) != 0) {
            return iA8;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hsVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA7 = ir.a(this.f696e, hsVar.f696e)) != 0) {
            return iA7;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hsVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA6 = ir.a(this.f689b, hsVar.f689b)) != 0) {
            return iA6;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hsVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA5 = ir.a(this.f692c, hsVar.f692c)) != 0) {
            return iA5;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hsVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA4 = ir.a(this.f687a, hsVar.f687a)) != 0) {
            return iA4;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hsVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA3 = ir.a(this.f691b, hsVar.f691b)) != 0) {
            return iA3;
        }
        int iCompareTo12 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(hsVar.m()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (m() && (iA2 = ir.a(this.f688a, hsVar.f688a)) != 0) {
            return iA2;
        }
        int iCompareTo13 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(hsVar.n()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (!n() || (iA = ir.a(this.f694c, hsVar.f694c)) == 0) {
            return 0;
        }
        return iA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m543a() {
        return this.f684a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public hs m544a() {
        return new hs(this);
    }

    public hs a(int i2) {
        this.f683a = i2;
        b(true);
        return this;
    }

    public hs a(String str) {
        this.f685a = str;
        return this;
    }

    public hs a(Map<String, String> map) {
        this.f687a = map;
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m545a() {
        return this.f685a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m546a() {
        return this.f687a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m547a() throws jc {
        if (this.f685a != null) {
            return;
        }
        throw new jc("Required field 'id' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    @Override // com.xiaomi.push.iq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(jb jbVar) throws jc {
        jbVar.mo662a();
        while (true) {
            iy iyVarMo658a = jbVar.mo658a();
            byte b2 = iyVarMo658a.f19670a;
            if (b2 == 0) {
                jbVar.f();
                if (m552b()) {
                    m547a();
                    return;
                }
                throw new jc("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            int i2 = 0;
            switch (iyVarMo658a.f953a) {
                case 1:
                    if (b2 != 11) {
                        je.a(jbVar, b2);
                    } else {
                        this.f685a = jbVar.mo663a();
                    }
                    break;
                case 2:
                    if (b2 == 10) {
                        this.f684a = jbVar.mo657a();
                        a(true);
                        break;
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f690b = jbVar.mo663a();
                        break;
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f693c = jbVar.mo663a();
                        break;
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f695d = jbVar.mo663a();
                        break;
                    }
                    break;
                case 6:
                    if (b2 == 8) {
                        this.f683a = jbVar.mo656a();
                        b(true);
                        break;
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f696e = jbVar.mo663a();
                        break;
                    }
                    break;
                case 8:
                    if (b2 == 8) {
                        this.f689b = jbVar.mo656a();
                        c(true);
                        break;
                    }
                    break;
                case 9:
                    if (b2 == 8) {
                        this.f692c = jbVar.mo656a();
                        d(true);
                        break;
                    }
                    break;
                case 10:
                    if (b2 == 13) {
                        ja jaVarMo660a = jbVar.mo660a();
                        this.f687a = new HashMap(jaVarMo660a.f957a * 2);
                        while (i2 < jaVarMo660a.f957a) {
                            this.f687a.put(jbVar.mo663a(), jbVar.mo663a());
                            i2++;
                        }
                        jbVar.h();
                    }
                    je.a(jbVar, b2);
                    break;
                case 11:
                    if (b2 == 13) {
                        ja jaVarMo660a2 = jbVar.mo660a();
                        this.f691b = new HashMap(jaVarMo660a2.f957a * 2);
                        while (i2 < jaVarMo660a2.f957a) {
                            this.f691b.put(jbVar.mo663a(), jbVar.mo663a());
                            i2++;
                        }
                        jbVar.h();
                    }
                    je.a(jbVar, b2);
                    break;
                case 12:
                    if (b2 == 2) {
                        this.f688a = jbVar.mo668a();
                        e(true);
                        break;
                    }
                    break;
                case 13:
                    if (b2 == 13) {
                        ja jaVarMo660a3 = jbVar.mo660a();
                        this.f694c = new HashMap(jaVarMo660a3.f957a * 2);
                        while (i2 < jaVarMo660a3.f957a) {
                            this.f694c.put(jbVar.mo663a(), jbVar.mo663a());
                            i2++;
                        }
                        jbVar.h();
                    }
                    je.a(jbVar, b2);
                    break;
            }
            jbVar.g();
        }
    }

    public void a(String str, String str2) {
        if (this.f687a == null) {
            this.f687a = new HashMap();
        }
        this.f687a.put(str, str2);
    }

    public void a(boolean z) {
        this.f686a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m548a() {
        return this.f685a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m549a(hs hsVar) {
        if (hsVar == null) {
            return false;
        }
        boolean zM548a = m548a();
        boolean zM548a2 = hsVar.m548a();
        if (((zM548a || zM548a2) && !(zM548a && zM548a2 && this.f685a.equals(hsVar.f685a))) || this.f684a != hsVar.f684a) {
            return false;
        }
        boolean zM554c = m554c();
        boolean zM554c2 = hsVar.m554c();
        if ((zM554c || zM554c2) && !(zM554c && zM554c2 && this.f690b.equals(hsVar.f690b))) {
            return false;
        }
        boolean zM555d = m555d();
        boolean zM555d2 = hsVar.m555d();
        if ((zM555d || zM555d2) && !(zM555d && zM555d2 && this.f693c.equals(hsVar.f693c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = hsVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f695d.equals(hsVar.f695d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = hsVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f683a == hsVar.f683a)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = hsVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f696e.equals(hsVar.f696e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = hsVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f689b == hsVar.f689b)) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = hsVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f692c == hsVar.f692c)) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = hsVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f687a.equals(hsVar.f687a))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = hsVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f691b.equals(hsVar.f691b))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = hsVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f688a == hsVar.f688a)) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = hsVar.n();
        if (zN || zN2) {
            return zN && zN2 && this.f694c.equals(hsVar.f694c);
        }
        return true;
    }

    public int b() {
        return this.f689b;
    }

    public hs b(int i2) {
        this.f689b = i2;
        c(true);
        return this;
    }

    public hs b(String str) {
        this.f690b = str;
        return this;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public String m550b() {
        return this.f690b;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public Map<String, String> m551b() {
        return this.f691b;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m547a();
        jbVar.a(f682a);
        if (this.f685a != null) {
            jbVar.a(f19597a);
            jbVar.a(this.f685a);
            jbVar.b();
        }
        jbVar.a(f19598b);
        jbVar.a(this.f684a);
        jbVar.b();
        if (this.f690b != null && m554c()) {
            jbVar.a(f19599c);
            jbVar.a(this.f690b);
            jbVar.b();
        }
        if (this.f693c != null && m555d()) {
            jbVar.a(d);
            jbVar.a(this.f693c);
            jbVar.b();
        }
        if (this.f695d != null && e()) {
            jbVar.a(e);
            jbVar.a(this.f695d);
            jbVar.b();
        }
        if (f()) {
            jbVar.a(f);
            jbVar.mo667a(this.f683a);
            jbVar.b();
        }
        if (this.f696e != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f696e);
            jbVar.b();
        }
        if (h()) {
            jbVar.a(h);
            jbVar.mo667a(this.f689b);
            jbVar.b();
        }
        if (i()) {
            jbVar.a(i);
            jbVar.mo667a(this.f692c);
            jbVar.b();
        }
        if (this.f687a != null && j()) {
            jbVar.a(j);
            jbVar.a(new ja((byte) 11, (byte) 11, this.f687a.size()));
            for (Map.Entry<String, String> entry : this.f687a.entrySet()) {
                jbVar.a(entry.getKey());
                jbVar.a(entry.getValue());
            }
            jbVar.d();
            jbVar.b();
        }
        if (this.f691b != null && k()) {
            jbVar.a(k);
            jbVar.a(new ja((byte) 11, (byte) 11, this.f691b.size()));
            for (Map.Entry<String, String> entry2 : this.f691b.entrySet()) {
                jbVar.a(entry2.getKey());
                jbVar.a(entry2.getValue());
            }
            jbVar.d();
            jbVar.b();
        }
        if (m()) {
            jbVar.a(l);
            jbVar.a(this.f688a);
            jbVar.b();
        }
        if (this.f694c != null && n()) {
            jbVar.a(m);
            jbVar.a(new ja((byte) 11, (byte) 11, this.f694c.size()));
            for (Map.Entry<String, String> entry3 : this.f694c.entrySet()) {
                jbVar.a(entry3.getKey());
                jbVar.a(entry3.getValue());
            }
            jbVar.d();
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public void b(String str, String str2) {
        if (this.f691b == null) {
            this.f691b = new HashMap();
        }
        this.f691b.put(str, str2);
    }

    public void b(boolean z) {
        this.f686a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m552b() {
        return this.f686a.get(0);
    }

    public int c() {
        return this.f692c;
    }

    public hs c(int i2) {
        this.f692c = i2;
        d(true);
        return this;
    }

    public hs c(String str) {
        this.f693c = str;
        return this;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m553c() {
        return this.f693c;
    }

    public void c(boolean z) {
        this.f686a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m554c() {
        return this.f690b != null;
    }

    public hs d(String str) {
        this.f695d = str;
        return this;
    }

    public String d() {
        return this.f695d;
    }

    public void d(boolean z) {
        this.f686a.set(3, z);
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m555d() {
        return this.f693c != null;
    }

    public void e(boolean z) {
        this.f686a.set(4, z);
    }

    public boolean e() {
        return this.f695d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hs)) {
            return m549a((hs) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f686a.get(1);
    }

    public boolean g() {
        return this.f696e != null;
    }

    public boolean h() {
        return this.f686a.get(2);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f686a.get(3);
    }

    public boolean j() {
        return this.f687a != null;
    }

    public boolean k() {
        return this.f691b != null;
    }

    public boolean l() {
        return this.f688a;
    }

    public boolean m() {
        return this.f686a.get(4);
    }

    public boolean n() {
        return this.f694c != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PushMetaInfo(");
        sb.append("id:");
        String str = this.f685a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f684a);
        if (m554c()) {
            sb.append(", ");
            sb.append("topic:");
            String str2 = this.f690b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (m555d()) {
            sb.append(", ");
            sb.append("title:");
            String str3 = this.f693c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("description:");
            String str4 = this.f695d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("notifyType:");
            sb.append(this.f683a);
        }
        if (g()) {
            sb.append(", ");
            sb.append("url:");
            String str5 = this.f696e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f689b);
        }
        if (i()) {
            sb.append(", ");
            sb.append("notifyId:");
            sb.append(this.f692c);
        }
        if (j()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f687a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("internal:");
            Map<String, String> map2 = this.f691b;
            if (map2 == null) {
                sb.append("null");
            } else {
                sb.append(map2);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("ignoreRegInfo:");
            sb.append(this.f688a);
        }
        if (n()) {
            sb.append(", ");
            sb.append("apsProperFields:");
            Map<String, String> map3 = this.f694c;
            if (map3 == null) {
                sb.append("null");
            } else {
                sb.append(map3);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
