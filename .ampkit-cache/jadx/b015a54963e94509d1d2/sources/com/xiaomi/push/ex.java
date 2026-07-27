package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes5.dex */
public class ex implements iq<ex, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte f487a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f488a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f489a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f490a = new BitSet(6);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f491b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f492b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f493c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f494c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public int f495d;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f496d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public int f497e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f486a = new jg("StatsEvent");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19457a = new iy("", (byte) 3, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19458b = new iy("", (byte) 8, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19459c = new iy("", (byte) 8, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 11, 5);
    private static final iy f = new iy("", (byte) 8, 6);
    private static final iy g = new iy("", (byte) 11, 7);
    private static final iy h = new iy("", (byte) 11, 8);
    private static final iy i = new iy("", (byte) 8, 9);
    private static final iy j = new iy("", (byte) 8, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ex exVar) {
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
        if (!getClass().equals(exVar.getClass())) {
            return getClass().getName().compareTo(exVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m431a()).compareTo(Boolean.valueOf(exVar.m431a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m431a() && (iA10 = ir.a(this.f487a, exVar.f487a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(exVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA9 = ir.a(this.f488a, exVar.f488a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(exVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA8 = ir.a(this.f491b, exVar.f491b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(exVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = ir.a(this.f489a, exVar.f489a)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(exVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = ir.a(this.f492b, exVar.f492b)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(exVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = ir.a(this.f493c, exVar.f493c)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(exVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = ir.a(this.f494c, exVar.f494c)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(exVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = ir.a(this.f496d, exVar.f496d)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(exVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = ir.a(this.f495d, exVar.f495d)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(exVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!j() || (iA = ir.a(this.f497e, exVar.f497e)) == 0) {
            return 0;
        }
        return iA;
    }

    public ex a(byte b2) {
        this.f487a = b2;
        a(true);
        return this;
    }

    public ex a(int i2) {
        this.f488a = i2;
        b(true);
        return this;
    }

    public ex a(String str) {
        this.f489a = str;
        return this;
    }

    public void a() throws jc {
        if (this.f489a != null) {
            return;
        }
        throw new jc("Required field 'connpt' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.iq
    public void a(jb jbVar) throws jc {
        jbVar.mo662a();
        while (true) {
            iy iyVarMo658a = jbVar.mo658a();
            byte b2 = iyVarMo658a.f19670a;
            if (b2 == 0) {
                jbVar.f();
                if (!m431a()) {
                    throw new jc("Required field 'chid' was not found in serialized data! Struct: " + toString());
                }
                if (!b()) {
                    throw new jc("Required field 'type' was not found in serialized data! Struct: " + toString());
                }
                if (c()) {
                    a();
                    return;
                }
                throw new jc("Required field 'value' was not found in serialized data! Struct: " + toString());
            }
            switch (iyVarMo658a.f953a) {
                case 1:
                    if (b2 == 3) {
                        this.f487a = jbVar.a();
                        a(true);
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 8) {
                        this.f488a = jbVar.mo656a();
                        b(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 8) {
                        this.f491b = jbVar.mo656a();
                        c(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f489a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f492b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 8) {
                        this.f493c = jbVar.mo656a();
                        d(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f494c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f496d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 9:
                    if (b2 == 8) {
                        this.f495d = jbVar.mo656a();
                        e(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 10:
                    if (b2 == 8) {
                        this.f497e = jbVar.mo656a();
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
        this.f490a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m431a() {
        return this.f490a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m432a(ex exVar) {
        if (exVar == null || this.f487a != exVar.f487a || this.f488a != exVar.f488a || this.f491b != exVar.f491b) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = exVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f489a.equals(exVar.f489a))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = exVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f492b.equals(exVar.f492b))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = exVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f493c == exVar.f493c)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = exVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f494c.equals(exVar.f494c))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = exVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f496d.equals(exVar.f496d))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = exVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f495d == exVar.f495d)) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = exVar.j();
        if (zJ || zJ2) {
            return zJ && zJ2 && this.f497e == exVar.f497e;
        }
        return true;
    }

    public ex b(int i2) {
        this.f491b = i2;
        c(true);
        return this;
    }

    public ex b(String str) {
        this.f492b = str;
        return this;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) {
        a();
        jbVar.a(f486a);
        jbVar.a(f19457a);
        jbVar.a(this.f487a);
        jbVar.b();
        jbVar.a(f19458b);
        jbVar.mo667a(this.f488a);
        jbVar.b();
        jbVar.a(f19459c);
        jbVar.mo667a(this.f491b);
        jbVar.b();
        if (this.f489a != null) {
            jbVar.a(d);
            jbVar.a(this.f489a);
            jbVar.b();
        }
        if (this.f492b != null && e()) {
            jbVar.a(e);
            jbVar.a(this.f492b);
            jbVar.b();
        }
        if (f()) {
            jbVar.a(f);
            jbVar.mo667a(this.f493c);
            jbVar.b();
        }
        if (this.f494c != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f494c);
            jbVar.b();
        }
        if (this.f496d != null && h()) {
            jbVar.a(h);
            jbVar.a(this.f496d);
            jbVar.b();
        }
        if (i()) {
            jbVar.a(i);
            jbVar.mo667a(this.f495d);
            jbVar.b();
        }
        if (j()) {
            jbVar.a(j);
            jbVar.mo667a(this.f497e);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public void b(boolean z) {
        this.f490a.set(1, z);
    }

    public boolean b() {
        return this.f490a.get(1);
    }

    public ex c(int i2) {
        this.f493c = i2;
        d(true);
        return this;
    }

    public ex c(String str) {
        this.f494c = str;
        return this;
    }

    public void c(boolean z) {
        this.f490a.set(2, z);
    }

    public boolean c() {
        return this.f490a.get(2);
    }

    public ex d(int i2) {
        this.f495d = i2;
        e(true);
        return this;
    }

    public ex d(String str) {
        this.f496d = str;
        return this;
    }

    public void d(boolean z) {
        this.f490a.set(3, z);
    }

    public boolean d() {
        return this.f489a != null;
    }

    public void e(boolean z) {
        this.f490a.set(4, z);
    }

    public boolean e() {
        return this.f492b != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ex)) {
            return m432a((ex) obj);
        }
        return false;
    }

    public void f(boolean z) {
        this.f490a.set(5, z);
    }

    public boolean f() {
        return this.f490a.get(3);
    }

    public boolean g() {
        return this.f494c != null;
    }

    public boolean h() {
        return this.f496d != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f490a.get(4);
    }

    public boolean j() {
        return this.f490a.get(5);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvent(");
        sb.append("chid:");
        sb.append((int) this.f487a);
        sb.append(", ");
        sb.append("type:");
        sb.append(this.f488a);
        sb.append(", ");
        sb.append("value:");
        sb.append(this.f491b);
        sb.append(", ");
        sb.append("connpt:");
        String str = this.f489a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (e()) {
            sb.append(", ");
            sb.append("host:");
            String str2 = this.f492b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("subvalue:");
            sb.append(this.f493c);
        }
        if (g()) {
            sb.append(", ");
            sb.append("annotation:");
            String str3 = this.f494c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("user:");
            String str4 = this.f496d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("time:");
            sb.append(this.f495d);
        }
        if (j()) {
            sb.append(", ");
            sb.append("clientIp:");
            sb.append(this.f497e);
        }
        sb.append(")");
        return sb.toString();
    }
}
