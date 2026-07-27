package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes5.dex */
public class ik implements iq<ik, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f888a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f889a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f890a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f891a = new BitSet(1);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f892b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f893c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f894d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f895e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f896f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f897g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f887a = new jg("XmPushActionSubscriptionResult");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19647a = new iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19648b = new iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19649c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 10, 6);
    private static final iy f = new iy("", (byte) 11, 7);
    private static final iy g = new iy("", (byte) 11, 8);
    private static final iy h = new iy("", (byte) 11, 9);
    private static final iy i = new iy("", (byte) 11, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ik ikVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        if (!getClass().equals(ikVar.getClass())) {
            return getClass().getName().compareTo(ikVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m636a()).compareTo(Boolean.valueOf(ikVar.m636a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m636a() && (iA9 = ir.a(this.f890a, ikVar.f890a)) != 0) {
            return iA9;
        }
        int iCompareTo2 = Boolean.valueOf(m638b()).compareTo(Boolean.valueOf(ikVar.m638b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m638b() && (iA8 = ir.a(this.f889a, ikVar.f889a)) != 0) {
            return iA8;
        }
        int iCompareTo3 = Boolean.valueOf(m639c()).compareTo(Boolean.valueOf(ikVar.m639c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m639c() && (iA7 = ir.a(this.f892b, ikVar.f892b)) != 0) {
            return iA7;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ikVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA6 = ir.a(this.f893c, ikVar.f893c)) != 0) {
            return iA6;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ikVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA5 = ir.a(this.f888a, ikVar.f888a)) != 0) {
            return iA5;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ikVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA4 = ir.a(this.f894d, ikVar.f894d)) != 0) {
            return iA4;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ikVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA3 = ir.a(this.f895e, ikVar.f895e)) != 0) {
            return iA3;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ikVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA2 = ir.a(this.f896f, ikVar.f896f)) != 0) {
            return iA2;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ikVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!i() || (iA = ir.a(this.f897g, ikVar.f897g)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f892b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m635a() throws jc {
        if (this.f892b != null) {
            return;
        }
        throw new jc("Required field 'id' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.iq
    public void a(jb jbVar) throws jc {
        jbVar.mo662a();
        while (true) {
            iy iyVarMo658a = jbVar.mo658a();
            byte b2 = iyVarMo658a.f19670a;
            if (b2 == 0) {
                jbVar.f();
                m635a();
                return;
            }
            switch (iyVarMo658a.f953a) {
                case 1:
                    if (b2 == 11) {
                        this.f890a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        hu huVar = new hu();
                        this.f889a = huVar;
                        huVar.a(jbVar);
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f892b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f893c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f888a = jbVar.mo657a();
                        a(true);
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f894d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f895e = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f896f = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f897g = jbVar.mo663a();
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
        this.f891a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m636a() {
        return this.f890a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m637a(ik ikVar) {
        if (ikVar == null) {
            return false;
        }
        boolean zM636a = m636a();
        boolean zM636a2 = ikVar.m636a();
        if ((zM636a || zM636a2) && !(zM636a && zM636a2 && this.f890a.equals(ikVar.f890a))) {
            return false;
        }
        boolean zM638b = m638b();
        boolean zM638b2 = ikVar.m638b();
        if ((zM638b || zM638b2) && !(zM638b && zM638b2 && this.f889a.m557a(ikVar.f889a))) {
            return false;
        }
        boolean zM639c = m639c();
        boolean zM639c2 = ikVar.m639c();
        if ((zM639c || zM639c2) && !(zM639c && zM639c2 && this.f892b.equals(ikVar.f892b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ikVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f893c.equals(ikVar.f893c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ikVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f888a == ikVar.f888a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ikVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f894d.equals(ikVar.f894d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ikVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f895e.equals(ikVar.f895e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ikVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f896f.equals(ikVar.f896f))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ikVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f897g.equals(ikVar.f897g);
        }
        return true;
    }

    public String b() {
        return this.f895e;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m635a();
        jbVar.a(f887a);
        if (this.f890a != null && m636a()) {
            jbVar.a(f19647a);
            jbVar.a(this.f890a);
            jbVar.b();
        }
        if (this.f889a != null && m638b()) {
            jbVar.a(f19648b);
            this.f889a.b(jbVar);
            jbVar.b();
        }
        if (this.f892b != null) {
            jbVar.a(f19649c);
            jbVar.a(this.f892b);
            jbVar.b();
        }
        if (this.f893c != null && d()) {
            jbVar.a(d);
            jbVar.a(this.f893c);
            jbVar.b();
        }
        if (e()) {
            jbVar.a(e);
            jbVar.a(this.f888a);
            jbVar.b();
        }
        if (this.f894d != null && f()) {
            jbVar.a(f);
            jbVar.a(this.f894d);
            jbVar.b();
        }
        if (this.f895e != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f895e);
            jbVar.b();
        }
        if (this.f896f != null && h()) {
            jbVar.a(h);
            jbVar.a(this.f896f);
            jbVar.b();
        }
        if (this.f897g != null && i()) {
            jbVar.a(i);
            jbVar.a(this.f897g);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m638b() {
        return this.f889a != null;
    }

    public String c() {
        return this.f897g;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m639c() {
        return this.f892b != null;
    }

    public boolean d() {
        return this.f893c != null;
    }

    public boolean e() {
        return this.f891a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ik)) {
            return m637a((ik) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f894d != null;
    }

    public boolean g() {
        return this.f895e != null;
    }

    public boolean h() {
        return this.f896f != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f897g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscriptionResult(");
        boolean z2 = false;
        if (m636a()) {
            sb.append("debug:");
            String str = this.f890a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m638b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            hu huVar = this.f889a;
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
        String str2 = this.f892b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f893c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f888a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f894d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f895e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f896f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f897g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
