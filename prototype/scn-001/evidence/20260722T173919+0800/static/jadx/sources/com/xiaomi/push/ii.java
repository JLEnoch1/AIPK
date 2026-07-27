package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ii implements iq<ii, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hr f865a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f866a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f867a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f869a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f871b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f872c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f873d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f874e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f875f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f876g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f877h;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f864a = new jg("XmPushActionSendMessage");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19641a = new iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19642b = new iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19643c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 11, 5);
    private static final iy f = new iy("", (byte) 11, 6);
    private static final iy g = new iy("", (byte) 11, 7);
    private static final iy h = new iy("", (byte) 12, 8);
    private static final iy i = new iy("", (byte) 2, 9);
    private static final iy j = new iy("", com.umeng.analytics.pro.ei.k, 10);
    private static final iy k = new iy("", (byte) 11, 11);
    private static final iy l = new iy("", (byte) 11, 12);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f868a = new BitSet(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f870a = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ii iiVar) {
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
        if (!getClass().equals(iiVar.getClass())) {
            return getClass().getName().compareTo(iiVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m626a()).compareTo(Boolean.valueOf(iiVar.m626a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m626a() && (iA12 = ir.a(this.f867a, iiVar.f867a)) != 0) {
            return iA12;
        }
        int iCompareTo2 = Boolean.valueOf(m628b()).compareTo(Boolean.valueOf(iiVar.m628b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m628b() && (iA11 = ir.a(this.f866a, iiVar.f866a)) != 0) {
            return iA11;
        }
        int iCompareTo3 = Boolean.valueOf(m629c()).compareTo(Boolean.valueOf(iiVar.m629c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m629c() && (iA10 = ir.a(this.f871b, iiVar.f871b)) != 0) {
            return iA10;
        }
        int iCompareTo4 = Boolean.valueOf(m630d()).compareTo(Boolean.valueOf(iiVar.m630d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m630d() && (iA9 = ir.a(this.f872c, iiVar.f872c)) != 0) {
            return iA9;
        }
        int iCompareTo5 = Boolean.valueOf(m631e()).compareTo(Boolean.valueOf(iiVar.m631e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m631e() && (iA8 = ir.a(this.f873d, iiVar.f873d)) != 0) {
            return iA8;
        }
        int iCompareTo6 = Boolean.valueOf(m632f()).compareTo(Boolean.valueOf(iiVar.m632f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m632f() && (iA7 = ir.a(this.f874e, iiVar.f874e)) != 0) {
            return iA7;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(iiVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA6 = ir.a(this.f875f, iiVar.f875f)) != 0) {
            return iA6;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(iiVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA5 = ir.a(this.f865a, iiVar.f865a)) != 0) {
            return iA5;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(iiVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA4 = ir.a(this.f870a, iiVar.f870a)) != 0) {
            return iA4;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(iiVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA3 = ir.a(this.f869a, iiVar.f869a)) != 0) {
            return iA3;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(iiVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA2 = ir.a(this.f876g, iiVar.f876g)) != 0) {
            return iA2;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(iiVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (!l() || (iA = ir.a(this.f877h, iiVar.f877h)) == 0) {
            return 0;
        }
        return iA;
    }

    public hr a() {
        return this.f865a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m624a() {
        return this.f871b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m625a() throws jc {
        if (this.f871b == null) {
            throw new jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f872c != null) {
            return;
        }
        throw new jc("Required field 'appId' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.iq
    public void a(jb jbVar) throws jc {
        jbVar.mo662a();
        while (true) {
            iy iyVarMo658a = jbVar.mo658a();
            byte b2 = iyVarMo658a.f19670a;
            if (b2 == 0) {
                jbVar.f();
                m625a();
                return;
            }
            switch (iyVarMo658a.f953a) {
                case 1:
                    if (b2 == 11) {
                        this.f867a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        hu huVar = new hu();
                        this.f866a = huVar;
                        huVar.a(jbVar);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f871b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f872c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f873d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f874e = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f875f = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 12) {
                        hr hrVar = new hr();
                        this.f865a = hrVar;
                        hrVar.a(jbVar);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 9:
                    if (b2 == 2) {
                        this.f870a = jbVar.mo668a();
                        a(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 10:
                    if (b2 == 13) {
                        ja jaVarMo660a = jbVar.mo660a();
                        this.f869a = new HashMap(jaVarMo660a.f957a * 2);
                        for (int i2 = 0; i2 < jaVarMo660a.f957a; i2++) {
                            this.f869a.put(jbVar.mo663a(), jbVar.mo663a());
                        }
                        jbVar.h();
                    }
                    jbVar.g();
                    break;
                case 11:
                    if (b2 == 11) {
                        this.f876g = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f877h = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
            }
            je.a(jbVar, b2);
            jbVar.g();
        }
    }

    public void a(boolean z) {
        this.f868a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m626a() {
        return this.f867a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m627a(ii iiVar) {
        if (iiVar == null) {
            return false;
        }
        boolean zM626a = m626a();
        boolean zM626a2 = iiVar.m626a();
        if ((zM626a || zM626a2) && !(zM626a && zM626a2 && this.f867a.equals(iiVar.f867a))) {
            return false;
        }
        boolean zM628b = m628b();
        boolean zM628b2 = iiVar.m628b();
        if ((zM628b || zM628b2) && !(zM628b && zM628b2 && this.f866a.m557a(iiVar.f866a))) {
            return false;
        }
        boolean zM629c = m629c();
        boolean zM629c2 = iiVar.m629c();
        if ((zM629c || zM629c2) && !(zM629c && zM629c2 && this.f871b.equals(iiVar.f871b))) {
            return false;
        }
        boolean zM630d = m630d();
        boolean zM630d2 = iiVar.m630d();
        if ((zM630d || zM630d2) && !(zM630d && zM630d2 && this.f872c.equals(iiVar.f872c))) {
            return false;
        }
        boolean zM631e = m631e();
        boolean zM631e2 = iiVar.m631e();
        if ((zM631e || zM631e2) && !(zM631e && zM631e2 && this.f873d.equals(iiVar.f873d))) {
            return false;
        }
        boolean zM632f = m632f();
        boolean zM632f2 = iiVar.m632f();
        if ((zM632f || zM632f2) && !(zM632f && zM632f2 && this.f874e.equals(iiVar.f874e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = iiVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f875f.equals(iiVar.f875f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = iiVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f865a.m540a(iiVar.f865a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = iiVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f870a == iiVar.f870a)) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = iiVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f869a.equals(iiVar.f869a))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = iiVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f876g.equals(iiVar.f876g))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = iiVar.l();
        if (zL || zL2) {
            return zL && zL2 && this.f877h.equals(iiVar.f877h);
        }
        return true;
    }

    public String b() {
        return this.f872c;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m625a();
        jbVar.a(f864a);
        if (this.f867a != null && m626a()) {
            jbVar.a(f19641a);
            jbVar.a(this.f867a);
            jbVar.b();
        }
        if (this.f866a != null && m628b()) {
            jbVar.a(f19642b);
            this.f866a.b(jbVar);
            jbVar.b();
        }
        if (this.f871b != null) {
            jbVar.a(f19643c);
            jbVar.a(this.f871b);
            jbVar.b();
        }
        if (this.f872c != null) {
            jbVar.a(d);
            jbVar.a(this.f872c);
            jbVar.b();
        }
        if (this.f873d != null && m631e()) {
            jbVar.a(e);
            jbVar.a(this.f873d);
            jbVar.b();
        }
        if (this.f874e != null && m632f()) {
            jbVar.a(f);
            jbVar.a(this.f874e);
            jbVar.b();
        }
        if (this.f875f != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f875f);
            jbVar.b();
        }
        if (this.f865a != null && h()) {
            jbVar.a(h);
            this.f865a.b(jbVar);
            jbVar.b();
        }
        if (i()) {
            jbVar.a(i);
            jbVar.a(this.f870a);
            jbVar.b();
        }
        if (this.f869a != null && j()) {
            jbVar.a(j);
            jbVar.a(new ja((byte) 11, (byte) 11, this.f869a.size()));
            for (Map.Entry<String, String> entry : this.f869a.entrySet()) {
                jbVar.a(entry.getKey());
                jbVar.a(entry.getValue());
            }
            jbVar.d();
            jbVar.b();
        }
        if (this.f876g != null && k()) {
            jbVar.a(k);
            jbVar.a(this.f876g);
            jbVar.b();
        }
        if (this.f877h != null && l()) {
            jbVar.a(l);
            jbVar.a(this.f877h);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m628b() {
        return this.f866a != null;
    }

    public String c() {
        return this.f874e;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m629c() {
        return this.f871b != null;
    }

    public String d() {
        return this.f875f;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m630d() {
        return this.f872c != null;
    }

    public String e() {
        return this.f876g;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public boolean m631e() {
        return this.f873d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ii)) {
            return m627a((ii) obj);
        }
        return false;
    }

    public String f() {
        return this.f877h;
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    public boolean m632f() {
        return this.f874e != null;
    }

    public boolean g() {
        return this.f875f != null;
    }

    public boolean h() {
        return this.f865a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f868a.get(0);
    }

    public boolean j() {
        return this.f869a != null;
    }

    public boolean k() {
        return this.f876g != null;
    }

    public boolean l() {
        return this.f877h != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendMessage(");
        boolean z2 = false;
        if (m626a()) {
            sb.append("debug:");
            String str = this.f867a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m628b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            hu huVar = this.f866a;
            if (huVar == null) {
                sb.append("null");
            } else {
                sb.append(huVar);
            }
        } else {
            z2 = z;
        }
        if (!z2) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f871b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f872c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (m631e()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f873d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (m632f()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f874e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str6 = this.f875f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("message:");
            hr hrVar = this.f865a;
            if (hrVar == null) {
                sb.append("null");
            } else {
                sb.append(hrVar);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f870a);
        }
        if (j()) {
            sb.append(", ");
            sb.append("params:");
            Map<String, String> map = this.f869a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f876g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str8 = this.f877h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
