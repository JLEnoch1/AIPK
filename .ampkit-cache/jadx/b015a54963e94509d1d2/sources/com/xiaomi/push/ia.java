package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ia implements iq<ia, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f762a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f763a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f764a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f766a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f768b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f769c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f770d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f771e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f772f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f761a = new jg("XmPushActionCommandResult");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19621a = new iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19622b = new iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19623c = new iy("", (byte) 11, 4);
    private static final iy d = new iy("", (byte) 11, 5);
    private static final iy e = new iy("", (byte) 10, 7);
    private static final iy f = new iy("", (byte) 11, 8);
    private static final iy g = new iy("", (byte) 11, 9);
    private static final iy h = new iy("", com.umeng.analytics.pro.ei.m, 10);
    private static final iy i = new iy("", (byte) 11, 12);
    private static final iy j = new iy("", (byte) 2, 13);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f765a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f767a = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ia iaVar) {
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
        if (!getClass().equals(iaVar.getClass())) {
            return getClass().getName().compareTo(iaVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m584a()).compareTo(Boolean.valueOf(iaVar.m584a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m584a() && (iA10 = ir.a(this.f763a, iaVar.f763a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(m586b()).compareTo(Boolean.valueOf(iaVar.m586b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m586b() && (iA9 = ir.a(this.f764a, iaVar.f764a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(m587c()).compareTo(Boolean.valueOf(iaVar.m587c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m587c() && (iA8 = ir.a(this.f768b, iaVar.f768b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(iaVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = ir.a(this.f769c, iaVar.f769c)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(iaVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = ir.a(this.f762a, iaVar.f762a)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(iaVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = ir.a(this.f770d, iaVar.f770d)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(iaVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = ir.a(this.f771e, iaVar.f771e)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(iaVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = ir.a(this.f766a, iaVar.f766a)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(iaVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = ir.a(this.f772f, iaVar.f772f)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(iaVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!j() || (iA = ir.a(this.f767a, iaVar.f767a)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f764a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public List<String> m582a() {
        return this.f766a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m583a() throws jc {
        if (this.f764a == null) {
            throw new jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f768b == null) {
            throw new jc("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f769c != null) {
            return;
        }
        throw new jc("Required field 'cmdName' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.iq
    public void a(jb jbVar) throws jc {
        jbVar.mo662a();
        while (true) {
            iy iyVarMo658a = jbVar.mo658a();
            byte b2 = iyVarMo658a.f19670a;
            if (b2 == 0) {
                jbVar.f();
                if (e()) {
                    m583a();
                    return;
                }
                throw new jc("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (iyVarMo658a.f953a) {
                case 2:
                    if (b2 == 12) {
                        hu huVar = new hu();
                        this.f763a = huVar;
                        huVar.a(jbVar);
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f764a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f768b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f769c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 10) {
                        this.f762a = jbVar.mo657a();
                        a(true);
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f770d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f771e = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 10:
                    if (b2 == 15) {
                        iz izVarMo659a = jbVar.mo659a();
                        this.f766a = new ArrayList(izVarMo659a.f954a);
                        for (int i2 = 0; i2 < izVarMo659a.f954a; i2++) {
                            this.f766a.add(jbVar.mo663a());
                        }
                        jbVar.i();
                    }
                    jbVar.g();
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f772f = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 13:
                    if (b2 == 2) {
                        this.f767a = jbVar.mo668a();
                        b(true);
                    }
                    jbVar.g();
                    break;
            }
            je.a(jbVar, b2);
            jbVar.g();
        }
    }

    public void a(boolean z) {
        this.f765a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m584a() {
        return this.f763a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m585a(ia iaVar) {
        if (iaVar == null) {
            return false;
        }
        boolean zM584a = m584a();
        boolean zM584a2 = iaVar.m584a();
        if ((zM584a || zM584a2) && !(zM584a && zM584a2 && this.f763a.m557a(iaVar.f763a))) {
            return false;
        }
        boolean zM586b = m586b();
        boolean zM586b2 = iaVar.m586b();
        if ((zM586b || zM586b2) && !(zM586b && zM586b2 && this.f764a.equals(iaVar.f764a))) {
            return false;
        }
        boolean zM587c = m587c();
        boolean zM587c2 = iaVar.m587c();
        if ((zM587c || zM587c2) && !(zM587c && zM587c2 && this.f768b.equals(iaVar.f768b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = iaVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f769c.equals(iaVar.f769c))) || this.f762a != iaVar.f762a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = iaVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f770d.equals(iaVar.f770d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = iaVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f771e.equals(iaVar.f771e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = iaVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f766a.equals(iaVar.f766a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = iaVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f772f.equals(iaVar.f772f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = iaVar.j();
        if (zJ || zJ2) {
            return zJ && zJ2 && this.f767a == iaVar.f767a;
        }
        return true;
    }

    public String b() {
        return this.f769c;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m583a();
        jbVar.a(f761a);
        if (this.f763a != null && m584a()) {
            jbVar.a(f19621a);
            this.f763a.b(jbVar);
            jbVar.b();
        }
        if (this.f764a != null) {
            jbVar.a(f19622b);
            jbVar.a(this.f764a);
            jbVar.b();
        }
        if (this.f768b != null) {
            jbVar.a(f19623c);
            jbVar.a(this.f768b);
            jbVar.b();
        }
        if (this.f769c != null) {
            jbVar.a(d);
            jbVar.a(this.f769c);
            jbVar.b();
        }
        jbVar.a(e);
        jbVar.a(this.f762a);
        jbVar.b();
        if (this.f770d != null && f()) {
            jbVar.a(f);
            jbVar.a(this.f770d);
            jbVar.b();
        }
        if (this.f771e != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f771e);
            jbVar.b();
        }
        if (this.f766a != null && h()) {
            jbVar.a(h);
            jbVar.a(new iz((byte) 11, this.f766a.size()));
            Iterator<String> it = this.f766a.iterator();
            while (it.hasNext()) {
                jbVar.a(it.next());
            }
            jbVar.e();
            jbVar.b();
        }
        if (this.f772f != null && i()) {
            jbVar.a(i);
            jbVar.a(this.f772f);
            jbVar.b();
        }
        if (j()) {
            jbVar.a(j);
            jbVar.a(this.f767a);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public void b(boolean z) {
        this.f765a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m586b() {
        return this.f764a != null;
    }

    public String c() {
        return this.f772f;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m587c() {
        return this.f768b != null;
    }

    public boolean d() {
        return this.f769c != null;
    }

    public boolean e() {
        return this.f765a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ia)) {
            return m585a((ia) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f770d != null;
    }

    public boolean g() {
        return this.f771e != null;
    }

    public boolean h() {
        return this.f766a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f772f != null;
    }

    public boolean j() {
        return this.f765a.get(1);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionCommandResult(");
        if (m584a()) {
            sb.append("target:");
            hu huVar = this.f763a;
            if (huVar == null) {
                sb.append("null");
            } else {
                sb.append(huVar);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f764a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f768b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f769c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f762a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f770d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f771e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f766a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f772f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f767a);
        }
        sb.append(")");
        return sb.toString();
    }
}
