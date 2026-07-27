package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes5.dex */
public class im implements iq<im, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f913a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f914a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f915a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f916a = new BitSet(3);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f917b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f918b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public long f919c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f920c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f921d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f922e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f912a = new jg("XmPushActionUnRegistrationResult");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19653a = new iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19654b = new iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19655c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 10, 6);
    private static final iy f = new iy("", (byte) 11, 7);
    private static final iy g = new iy("", (byte) 11, 8);
    private static final iy h = new iy("", (byte) 10, 9);
    private static final iy i = new iy("", (byte) 10, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(im imVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        if (!getClass().equals(imVar.getClass())) {
            return getClass().getName().compareTo(imVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m643a()).compareTo(Boolean.valueOf(imVar.m643a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m643a() && (iA9 = ir.a(this.f915a, imVar.f915a)) != 0) {
            return iA9;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(imVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA8 = ir.a(this.f914a, imVar.f914a)) != 0) {
            return iA8;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(imVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA7 = ir.a(this.f918b, imVar.f918b)) != 0) {
            return iA7;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(imVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA6 = ir.a(this.f920c, imVar.f920c)) != 0) {
            return iA6;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(imVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA5 = ir.a(this.f913a, imVar.f913a)) != 0) {
            return iA5;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(imVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA4 = ir.a(this.f921d, imVar.f921d)) != 0) {
            return iA4;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(imVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA3 = ir.a(this.f922e, imVar.f922e)) != 0) {
            return iA3;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(imVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA2 = ir.a(this.f917b, imVar.f917b)) != 0) {
            return iA2;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(imVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!i() || (iA = ir.a(this.f919c, imVar.f919c)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f922e;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m642a() throws jc {
        if (this.f918b == null) {
            throw new jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f920c != null) {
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
                if (e()) {
                    m642a();
                    return;
                }
                throw new jc("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (iyVarMo658a.f953a) {
                case 1:
                    if (b2 == 11) {
                        this.f915a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        hu huVar = new hu();
                        this.f914a = huVar;
                        huVar.a(jbVar);
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f918b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f920c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f913a = jbVar.mo657a();
                        a(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f921d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f922e = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 9:
                    if (b2 == 10) {
                        this.f917b = jbVar.mo657a();
                        b(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 10:
                    if (b2 == 10) {
                        this.f919c = jbVar.mo657a();
                        c(true);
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
        this.f916a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m643a() {
        return this.f915a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m644a(im imVar) {
        if (imVar == null) {
            return false;
        }
        boolean zM643a = m643a();
        boolean zM643a2 = imVar.m643a();
        if ((zM643a || zM643a2) && !(zM643a && zM643a2 && this.f915a.equals(imVar.f915a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = imVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f914a.m557a(imVar.f914a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = imVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f918b.equals(imVar.f918b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = imVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f920c.equals(imVar.f920c))) || this.f913a != imVar.f913a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = imVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f921d.equals(imVar.f921d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = imVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f922e.equals(imVar.f922e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = imVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f917b == imVar.f917b)) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = imVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f919c == imVar.f919c;
        }
        return true;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m642a();
        jbVar.a(f912a);
        if (this.f915a != null && m643a()) {
            jbVar.a(f19653a);
            jbVar.a(this.f915a);
            jbVar.b();
        }
        if (this.f914a != null && b()) {
            jbVar.a(f19654b);
            this.f914a.b(jbVar);
            jbVar.b();
        }
        if (this.f918b != null) {
            jbVar.a(f19655c);
            jbVar.a(this.f918b);
            jbVar.b();
        }
        if (this.f920c != null) {
            jbVar.a(d);
            jbVar.a(this.f920c);
            jbVar.b();
        }
        jbVar.a(e);
        jbVar.a(this.f913a);
        jbVar.b();
        if (this.f921d != null && f()) {
            jbVar.a(f);
            jbVar.a(this.f921d);
            jbVar.b();
        }
        if (this.f922e != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f922e);
            jbVar.b();
        }
        if (h()) {
            jbVar.a(h);
            jbVar.a(this.f917b);
            jbVar.b();
        }
        if (i()) {
            jbVar.a(i);
            jbVar.a(this.f919c);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public void b(boolean z) {
        this.f916a.set(1, z);
    }

    public boolean b() {
        return this.f914a != null;
    }

    public void c(boolean z) {
        this.f916a.set(2, z);
    }

    public boolean c() {
        return this.f918b != null;
    }

    public boolean d() {
        return this.f920c != null;
    }

    public boolean e() {
        return this.f916a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof im)) {
            return m644a((im) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f921d != null;
    }

    public boolean g() {
        return this.f922e != null;
    }

    public boolean h() {
        return this.f916a.get(1);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f916a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistrationResult(");
        boolean z2 = false;
        if (m643a()) {
            sb.append("debug:");
            String str = this.f915a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            hu huVar = this.f914a;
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
        String str2 = this.f918b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f920c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f913a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f921d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f922e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("unRegisteredAt:");
            sb.append(this.f917b);
        }
        if (i()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f919c);
        }
        sb.append(")");
        return sb.toString();
    }
}
