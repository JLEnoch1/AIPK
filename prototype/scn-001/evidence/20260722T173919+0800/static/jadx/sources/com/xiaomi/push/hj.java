package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class hj implements iq<hj, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f623a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f624a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f625a = new BitSet(3);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f626a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f627a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f628b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f629b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f630c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f631d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f632e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f633f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f634g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f622a = new jg("ClientUploadDataItem");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19571a = new iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19572b = new iy("", (byte) 11, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19573c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 10, 4);
    private static final iy e = new iy("", (byte) 10, 5);
    private static final iy f = new iy("", (byte) 2, 6);
    private static final iy g = new iy("", (byte) 11, 7);
    private static final iy h = new iy("", (byte) 11, 8);
    private static final iy i = new iy("", (byte) 11, 9);
    private static final iy j = new iy("", com.umeng.analytics.pro.ei.k, 10);
    private static final iy k = new iy("", (byte) 11, 11);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hj hjVar) {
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
        if (!getClass().equals(hjVar.getClass())) {
            return getClass().getName().compareTo(hjVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m517a()).compareTo(Boolean.valueOf(hjVar.m517a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m517a() && (iA11 = ir.a(this.f624a, hjVar.f624a)) != 0) {
            return iA11;
        }
        int iCompareTo2 = Boolean.valueOf(m519b()).compareTo(Boolean.valueOf(hjVar.m519b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m519b() && (iA10 = ir.a(this.f629b, hjVar.f629b)) != 0) {
            return iA10;
        }
        int iCompareTo3 = Boolean.valueOf(m520c()).compareTo(Boolean.valueOf(hjVar.m520c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m520c() && (iA9 = ir.a(this.f630c, hjVar.f630c)) != 0) {
            return iA9;
        }
        int iCompareTo4 = Boolean.valueOf(m521d()).compareTo(Boolean.valueOf(hjVar.m521d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m521d() && (iA8 = ir.a(this.f623a, hjVar.f623a)) != 0) {
            return iA8;
        }
        int iCompareTo5 = Boolean.valueOf(m522e()).compareTo(Boolean.valueOf(hjVar.m522e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m522e() && (iA7 = ir.a(this.f628b, hjVar.f628b)) != 0) {
            return iA7;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hjVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA6 = ir.a(this.f627a, hjVar.f627a)) != 0) {
            return iA6;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hjVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA5 = ir.a(this.f631d, hjVar.f631d)) != 0) {
            return iA5;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hjVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA4 = ir.a(this.f632e, hjVar.f632e)) != 0) {
            return iA4;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hjVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA3 = ir.a(this.f633f, hjVar.f633f)) != 0) {
            return iA3;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hjVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA2 = ir.a(this.f626a, hjVar.f626a)) != 0) {
            return iA2;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hjVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (!k() || (iA = ir.a(this.f634g, hjVar.f634g)) == 0) {
            return 0;
        }
        return iA;
    }

    public long a() {
        return this.f628b;
    }

    public hj a(long j2) {
        this.f623a = j2;
        m516a(true);
        return this;
    }

    public hj a(String str) {
        this.f624a = str;
        return this;
    }

    public hj a(Map<String, String> map) {
        this.f626a = map;
        return this;
    }

    public hj a(boolean z) {
        this.f627a = z;
        c(true);
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m513a() {
        return this.f624a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m514a() {
        return this.f626a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m515a() {
    }

    @Override // com.xiaomi.push.iq
    public void a(jb jbVar) {
        jbVar.mo662a();
        while (true) {
            iy iyVarMo658a = jbVar.mo658a();
            byte b2 = iyVarMo658a.f19670a;
            if (b2 == 0) {
                jbVar.f();
                m515a();
                return;
            }
            switch (iyVarMo658a.f953a) {
                case 1:
                    if (b2 == 11) {
                        this.f624a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 11) {
                        this.f629b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f630c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 10) {
                        this.f623a = jbVar.mo657a();
                        m516a(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 5:
                    if (b2 == 10) {
                        this.f628b = jbVar.mo657a();
                        b(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 2) {
                        this.f627a = jbVar.mo668a();
                        c(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f631d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f632e = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f633f = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 10:
                    if (b2 == 13) {
                        ja jaVarMo660a = jbVar.mo660a();
                        this.f626a = new HashMap(jaVarMo660a.f957a * 2);
                        for (int i2 = 0; i2 < jaVarMo660a.f957a; i2++) {
                            this.f626a.put(jbVar.mo663a(), jbVar.mo663a());
                        }
                        jbVar.h();
                    }
                    jbVar.g();
                    break;
                case 11:
                    if (b2 == 11) {
                        this.f634g = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
            }
            je.a(jbVar, b2);
            jbVar.g();
        }
    }

    public void a(String str, String str2) {
        if (this.f626a == null) {
            this.f626a = new HashMap();
        }
        this.f626a.put(str, str2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m516a(boolean z) {
        this.f625a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m517a() {
        return this.f624a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m518a(hj hjVar) {
        if (hjVar == null) {
            return false;
        }
        boolean zM517a = m517a();
        boolean zM517a2 = hjVar.m517a();
        if ((zM517a || zM517a2) && !(zM517a && zM517a2 && this.f624a.equals(hjVar.f624a))) {
            return false;
        }
        boolean zM519b = m519b();
        boolean zM519b2 = hjVar.m519b();
        if ((zM519b || zM519b2) && !(zM519b && zM519b2 && this.f629b.equals(hjVar.f629b))) {
            return false;
        }
        boolean zM520c = m520c();
        boolean zM520c2 = hjVar.m520c();
        if ((zM520c || zM520c2) && !(zM520c && zM520c2 && this.f630c.equals(hjVar.f630c))) {
            return false;
        }
        boolean zM521d = m521d();
        boolean zM521d2 = hjVar.m521d();
        if ((zM521d || zM521d2) && !(zM521d && zM521d2 && this.f623a == hjVar.f623a)) {
            return false;
        }
        boolean zM522e = m522e();
        boolean zM522e2 = hjVar.m522e();
        if ((zM522e || zM522e2) && !(zM522e && zM522e2 && this.f628b == hjVar.f628b)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = hjVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f627a == hjVar.f627a)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = hjVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f631d.equals(hjVar.f631d))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = hjVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f632e.equals(hjVar.f632e))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = hjVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f633f.equals(hjVar.f633f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = hjVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f626a.equals(hjVar.f626a))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = hjVar.k();
        if (zK || zK2) {
            return zK && zK2 && this.f634g.equals(hjVar.f634g);
        }
        return true;
    }

    public hj b(long j2) {
        this.f628b = j2;
        b(true);
        return this;
    }

    public hj b(String str) {
        this.f629b = str;
        return this;
    }

    public String b() {
        return this.f630c;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) {
        m515a();
        jbVar.a(f622a);
        if (this.f624a != null && m517a()) {
            jbVar.a(f19571a);
            jbVar.a(this.f624a);
            jbVar.b();
        }
        if (this.f629b != null && m519b()) {
            jbVar.a(f19572b);
            jbVar.a(this.f629b);
            jbVar.b();
        }
        if (this.f630c != null && m520c()) {
            jbVar.a(f19573c);
            jbVar.a(this.f630c);
            jbVar.b();
        }
        if (m521d()) {
            jbVar.a(d);
            jbVar.a(this.f623a);
            jbVar.b();
        }
        if (m522e()) {
            jbVar.a(e);
            jbVar.a(this.f628b);
            jbVar.b();
        }
        if (f()) {
            jbVar.a(f);
            jbVar.a(this.f627a);
            jbVar.b();
        }
        if (this.f631d != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f631d);
            jbVar.b();
        }
        if (this.f632e != null && h()) {
            jbVar.a(h);
            jbVar.a(this.f632e);
            jbVar.b();
        }
        if (this.f633f != null && i()) {
            jbVar.a(i);
            jbVar.a(this.f633f);
            jbVar.b();
        }
        if (this.f626a != null && j()) {
            jbVar.a(j);
            jbVar.a(new ja((byte) 11, (byte) 11, this.f626a.size()));
            for (Map.Entry<String, String> entry : this.f626a.entrySet()) {
                jbVar.a(entry.getKey());
                jbVar.a(entry.getValue());
            }
            jbVar.d();
            jbVar.b();
        }
        if (this.f634g != null && k()) {
            jbVar.a(k);
            jbVar.a(this.f634g);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public void b(boolean z) {
        this.f625a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m519b() {
        return this.f629b != null;
    }

    public hj c(String str) {
        this.f630c = str;
        return this;
    }

    public String c() {
        return this.f632e;
    }

    public void c(boolean z) {
        this.f625a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m520c() {
        return this.f630c != null;
    }

    public hj d(String str) {
        this.f631d = str;
        return this;
    }

    public String d() {
        return this.f633f;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m521d() {
        return this.f625a.get(0);
    }

    public hj e(String str) {
        this.f632e = str;
        return this;
    }

    public String e() {
        return this.f634g;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public boolean m522e() {
        return this.f625a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hj)) {
            return m518a((hj) obj);
        }
        return false;
    }

    public hj f(String str) {
        this.f633f = str;
        return this;
    }

    public boolean f() {
        return this.f625a.get(2);
    }

    public hj g(String str) {
        this.f634g = str;
        return this;
    }

    public boolean g() {
        return this.f631d != null;
    }

    public boolean h() {
        return this.f632e != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f633f != null;
    }

    public boolean j() {
        return this.f626a != null;
    }

    public boolean k() {
        return this.f634g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ClientUploadDataItem(");
        boolean z2 = false;
        if (m517a()) {
            sb.append("channel:");
            String str = this.f624a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m519b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("data:");
            String str2 = this.f629b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            z = false;
        }
        if (m520c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("name:");
            String str3 = this.f630c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
            z = false;
        }
        if (m521d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("counter:");
            sb.append(this.f623a);
            z = false;
        }
        if (m522e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("timestamp:");
            sb.append(this.f628b);
            z = false;
        }
        if (f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("fromSdk:");
            sb.append(this.f627a);
            z = false;
        }
        if (g()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("category:");
            String str4 = this.f631d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
            z = false;
        }
        if (h()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("sourcePackage:");
            String str5 = this.f632e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
            z = false;
        }
        if (i()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("id:");
            String str6 = this.f633f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
            z = false;
        }
        if (j()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("extra:");
            Map<String, String> map = this.f626a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        } else {
            z2 = z;
        }
        if (k()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("pkgName:");
            String str7 = this.f634g;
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
