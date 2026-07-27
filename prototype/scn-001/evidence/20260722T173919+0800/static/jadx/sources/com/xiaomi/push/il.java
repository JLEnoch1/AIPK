package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes5.dex */
public class il implements iq<il, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f899a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f900a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f901a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f902a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f903a = true;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f904b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f905c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f906d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f907e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f908f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f909g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f910h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f911i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f898a = new jg("XmPushActionUnRegistration");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19650a = new iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19651b = new iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19652c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 11, 5);
    private static final iy f = new iy("", (byte) 11, 6);
    private static final iy g = new iy("", (byte) 11, 7);
    private static final iy h = new iy("", (byte) 11, 8);
    private static final iy i = new iy("", (byte) 11, 9);
    private static final iy j = new iy("", (byte) 11, 10);
    private static final iy k = new iy("", (byte) 2, 11);
    private static final iy l = new iy("", (byte) 10, 12);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(il ilVar) {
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
        if (!getClass().equals(ilVar.getClass())) {
            return getClass().getName().compareTo(ilVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m640a()).compareTo(Boolean.valueOf(ilVar.m640a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m640a() && (iA12 = ir.a(this.f901a, ilVar.f901a)) != 0) {
            return iA12;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(ilVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA11 = ir.a(this.f900a, ilVar.f900a)) != 0) {
            return iA11;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ilVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA10 = ir.a(this.f904b, ilVar.f904b)) != 0) {
            return iA10;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ilVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA9 = ir.a(this.f905c, ilVar.f905c)) != 0) {
            return iA9;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ilVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA8 = ir.a(this.f906d, ilVar.f906d)) != 0) {
            return iA8;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ilVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA7 = ir.a(this.f907e, ilVar.f907e)) != 0) {
            return iA7;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ilVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA6 = ir.a(this.f908f, ilVar.f908f)) != 0) {
            return iA6;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ilVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA5 = ir.a(this.f909g, ilVar.f909g)) != 0) {
            return iA5;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ilVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA4 = ir.a(this.f910h, ilVar.f910h)) != 0) {
            return iA4;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(ilVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA3 = ir.a(this.f911i, ilVar.f911i)) != 0) {
            return iA3;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(ilVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA2 = ir.a(this.f903a, ilVar.f903a)) != 0) {
            return iA2;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(ilVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (!l() || (iA = ir.a(this.f899a, ilVar.f899a)) == 0) {
            return 0;
        }
        return iA;
    }

    public il a(String str) {
        this.f904b = str;
        return this;
    }

    public void a() throws jc {
        if (this.f904b == null) {
            throw new jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f905c != null) {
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
                a();
                return;
            }
            switch (iyVarMo658a.f953a) {
                case 1:
                    if (b2 == 11) {
                        this.f901a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        hu huVar = new hu();
                        this.f900a = huVar;
                        huVar.a(jbVar);
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f904b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f905c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f906d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f907e = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f908f = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f909g = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f910h = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f911i = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 11:
                    if (b2 == 2) {
                        this.f903a = jbVar.mo668a();
                        a(true);
                    }
                    jbVar.g();
                    break;
                case 12:
                    if (b2 == 10) {
                        this.f899a = jbVar.mo657a();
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
        this.f902a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m640a() {
        return this.f901a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m641a(il ilVar) {
        if (ilVar == null) {
            return false;
        }
        boolean zM640a = m640a();
        boolean zM640a2 = ilVar.m640a();
        if ((zM640a || zM640a2) && !(zM640a && zM640a2 && this.f901a.equals(ilVar.f901a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = ilVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f900a.m557a(ilVar.f900a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = ilVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f904b.equals(ilVar.f904b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ilVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f905c.equals(ilVar.f905c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ilVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f906d.equals(ilVar.f906d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ilVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f907e.equals(ilVar.f907e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ilVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f908f.equals(ilVar.f908f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ilVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f909g.equals(ilVar.f909g))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ilVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f910h.equals(ilVar.f910h))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = ilVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f911i.equals(ilVar.f911i))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = ilVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f903a == ilVar.f903a)) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = ilVar.l();
        if (zL || zL2) {
            return zL && zL2 && this.f899a == ilVar.f899a;
        }
        return true;
    }

    public il b(String str) {
        this.f905c = str;
        return this;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        a();
        jbVar.a(f898a);
        if (this.f901a != null && m640a()) {
            jbVar.a(f19650a);
            jbVar.a(this.f901a);
            jbVar.b();
        }
        if (this.f900a != null && b()) {
            jbVar.a(f19651b);
            this.f900a.b(jbVar);
            jbVar.b();
        }
        if (this.f904b != null) {
            jbVar.a(f19652c);
            jbVar.a(this.f904b);
            jbVar.b();
        }
        if (this.f905c != null) {
            jbVar.a(d);
            jbVar.a(this.f905c);
            jbVar.b();
        }
        if (this.f906d != null && e()) {
            jbVar.a(e);
            jbVar.a(this.f906d);
            jbVar.b();
        }
        if (this.f907e != null && f()) {
            jbVar.a(f);
            jbVar.a(this.f907e);
            jbVar.b();
        }
        if (this.f908f != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f908f);
            jbVar.b();
        }
        if (this.f909g != null && h()) {
            jbVar.a(h);
            jbVar.a(this.f909g);
            jbVar.b();
        }
        if (this.f910h != null && i()) {
            jbVar.a(i);
            jbVar.a(this.f910h);
            jbVar.b();
        }
        if (this.f911i != null && j()) {
            jbVar.a(j);
            jbVar.a(this.f911i);
            jbVar.b();
        }
        if (k()) {
            jbVar.a(k);
            jbVar.a(this.f903a);
            jbVar.b();
        }
        if (l()) {
            jbVar.a(l);
            jbVar.a(this.f899a);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public void b(boolean z) {
        this.f902a.set(1, z);
    }

    public boolean b() {
        return this.f900a != null;
    }

    public il c(String str) {
        this.f906d = str;
        return this;
    }

    public boolean c() {
        return this.f904b != null;
    }

    public il d(String str) {
        this.f908f = str;
        return this;
    }

    public boolean d() {
        return this.f905c != null;
    }

    public il e(String str) {
        this.f909g = str;
        return this;
    }

    public boolean e() {
        return this.f906d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof il)) {
            return m641a((il) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f907e != null;
    }

    public boolean g() {
        return this.f908f != null;
    }

    public boolean h() {
        return this.f909g != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f910h != null;
    }

    public boolean j() {
        return this.f911i != null;
    }

    public boolean k() {
        return this.f902a.get(0);
    }

    public boolean l() {
        return this.f902a.get(1);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistration(");
        boolean z2 = false;
        if (m640a()) {
            sb.append("debug:");
            String str = this.f901a;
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
            hu huVar = this.f900a;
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
        String str2 = this.f904b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f905c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("regId:");
            String str4 = this.f906d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str5 = this.f907e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f908f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("token:");
            String str7 = this.f909g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str8 = this.f910h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f911i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f903a);
        }
        if (l()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f899a);
        }
        sb.append(")");
        return sb.toString();
    }
}
