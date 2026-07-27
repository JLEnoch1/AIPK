package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes5.dex */
public class hq implements iq<hq, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f654a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f655a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f656a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f657a = new BitSet(6);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f658a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f659b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f660b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f661c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f653a = new jg("OnlineConfigItem");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19591a = new iy("", (byte) 8, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19592b = new iy("", (byte) 8, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19593c = new iy("", (byte) 2, 3);
    private static final iy d = new iy("", (byte) 8, 4);
    private static final iy e = new iy("", (byte) 10, 5);
    private static final iy f = new iy("", (byte) 11, 6);
    private static final iy g = new iy("", (byte) 2, 7);

    public int a() {
        return this.f654a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hq hqVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        if (!getClass().equals(hqVar.getClass())) {
            return getClass().getName().compareTo(hqVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m533a()).compareTo(Boolean.valueOf(hqVar.m533a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m533a() && (iA7 = ir.a(this.f654a, hqVar.f654a)) != 0) {
            return iA7;
        }
        int iCompareTo2 = Boolean.valueOf(m535b()).compareTo(Boolean.valueOf(hqVar.m535b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m535b() && (iA6 = ir.a(this.f659b, hqVar.f659b)) != 0) {
            return iA6;
        }
        int iCompareTo3 = Boolean.valueOf(m536c()).compareTo(Boolean.valueOf(hqVar.m536c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m536c() && (iA5 = ir.a(this.f658a, hqVar.f658a)) != 0) {
            return iA5;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hqVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA4 = ir.a(this.f661c, hqVar.f661c)) != 0) {
            return iA4;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hqVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA3 = ir.a(this.f655a, hqVar.f655a)) != 0) {
            return iA3;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hqVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA2 = ir.a(this.f656a, hqVar.f656a)) != 0) {
            return iA2;
        }
        int iCompareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hqVar.h()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (!h() || (iA = ir.a(this.f660b, hqVar.f660b)) == 0) {
            return 0;
        }
        return iA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m530a() {
        return this.f655a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m531a() {
        return this.f656a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m532a() {
    }

    @Override // com.xiaomi.push.iq
    public void a(jb jbVar) {
        jbVar.mo662a();
        while (true) {
            iy iyVarMo658a = jbVar.mo658a();
            byte b2 = iyVarMo658a.f19670a;
            if (b2 == 0) {
                jbVar.f();
                m532a();
                return;
            }
            switch (iyVarMo658a.f953a) {
                case 1:
                    if (b2 == 8) {
                        this.f654a = jbVar.mo656a();
                        a(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 8) {
                        this.f659b = jbVar.mo656a();
                        b(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 2) {
                        this.f658a = jbVar.mo668a();
                        c(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 8) {
                        this.f661c = jbVar.mo656a();
                        d(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 5:
                    if (b2 == 10) {
                        this.f655a = jbVar.mo657a();
                        e(true);
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f656a = jbVar.mo663a();
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 2) {
                        this.f660b = jbVar.mo668a();
                        f(true);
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
        this.f657a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m533a() {
        return this.f657a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m534a(hq hqVar) {
        if (hqVar == null) {
            return false;
        }
        boolean zM533a = m533a();
        boolean zM533a2 = hqVar.m533a();
        if ((zM533a || zM533a2) && !(zM533a && zM533a2 && this.f654a == hqVar.f654a)) {
            return false;
        }
        boolean zM535b = m535b();
        boolean zM535b2 = hqVar.m535b();
        if ((zM535b || zM535b2) && !(zM535b && zM535b2 && this.f659b == hqVar.f659b)) {
            return false;
        }
        boolean zM536c = m536c();
        boolean zM536c2 = hqVar.m536c();
        if ((zM536c || zM536c2) && !(zM536c && zM536c2 && this.f658a == hqVar.f658a)) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = hqVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f661c == hqVar.f661c)) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = hqVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f655a == hqVar.f655a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = hqVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f656a.equals(hqVar.f656a))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = hqVar.h();
        if (zH || zH2) {
            return zH && zH2 && this.f660b == hqVar.f660b;
        }
        return true;
    }

    public int b() {
        return this.f659b;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) {
        m532a();
        jbVar.a(f653a);
        if (m533a()) {
            jbVar.a(f19591a);
            jbVar.mo667a(this.f654a);
            jbVar.b();
        }
        if (m535b()) {
            jbVar.a(f19592b);
            jbVar.mo667a(this.f659b);
            jbVar.b();
        }
        if (m536c()) {
            jbVar.a(f19593c);
            jbVar.a(this.f658a);
            jbVar.b();
        }
        if (d()) {
            jbVar.a(d);
            jbVar.mo667a(this.f661c);
            jbVar.b();
        }
        if (e()) {
            jbVar.a(e);
            jbVar.a(this.f655a);
            jbVar.b();
        }
        if (this.f656a != null && f()) {
            jbVar.a(f);
            jbVar.a(this.f656a);
            jbVar.b();
        }
        if (h()) {
            jbVar.a(g);
            jbVar.a(this.f660b);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public void b(boolean z) {
        this.f657a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m535b() {
        return this.f657a.get(1);
    }

    public int c() {
        return this.f661c;
    }

    public void c(boolean z) {
        this.f657a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m536c() {
        return this.f657a.get(2);
    }

    public void d(boolean z) {
        this.f657a.set(3, z);
    }

    public boolean d() {
        return this.f657a.get(3);
    }

    public void e(boolean z) {
        this.f657a.set(4, z);
    }

    public boolean e() {
        return this.f657a.get(4);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hq)) {
            return m534a((hq) obj);
        }
        return false;
    }

    public void f(boolean z) {
        this.f657a.set(5, z);
    }

    public boolean f() {
        return this.f656a != null;
    }

    public boolean g() {
        return this.f660b;
    }

    public boolean h() {
        return this.f657a.get(5);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("OnlineConfigItem(");
        boolean z2 = false;
        if (m533a()) {
            sb.append("key:");
            sb.append(this.f654a);
            z = false;
        } else {
            z = true;
        }
        if (m535b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("type:");
            sb.append(this.f659b);
            z = false;
        }
        if (m536c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("clear:");
            sb.append(this.f658a);
            z = false;
        }
        if (d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("intValue:");
            sb.append(this.f661c);
            z = false;
        }
        if (e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("longValue:");
            sb.append(this.f655a);
            z = false;
        }
        if (f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("stringValue:");
            String str = this.f656a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
        } else {
            z2 = z;
        }
        if (h()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("boolValue:");
            sb.append(this.f660b);
        }
        sb.append(")");
        return sb.toString();
    }
}
