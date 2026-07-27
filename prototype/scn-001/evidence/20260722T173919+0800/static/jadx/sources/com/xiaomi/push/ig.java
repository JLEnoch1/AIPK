package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes5.dex */
public class ig implements iq<ig, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f836a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f837a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f838a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f839a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f840a = new BitSet(5);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f841b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f842b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f843b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public long f844c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f845c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f846d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f847e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f848f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f849g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f850h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f851i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f852j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f853k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f854l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f835a = new jg("XmPushActionRegistrationResult");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19635a = new iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19636b = new iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19637c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 10, 6);
    private static final iy f = new iy("", (byte) 11, 7);
    private static final iy g = new iy("", (byte) 11, 8);
    private static final iy h = new iy("", (byte) 11, 9);
    private static final iy i = new iy("", (byte) 11, 10);
    private static final iy j = new iy("", (byte) 10, 11);
    private static final iy k = new iy("", (byte) 11, 12);
    private static final iy l = new iy("", (byte) 11, 13);
    private static final iy m = new iy("", (byte) 10, 14);
    private static final iy n = new iy("", (byte) 11, 15);
    private static final iy o = new iy("", (byte) 8, 16);
    private static final iy p = new iy("", (byte) 11, 17);
    private static final iy q = new iy("", (byte) 8, 18);
    private static final iy r = new iy("", (byte) 11, 19);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ig igVar) {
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
        int iA14;
        int iA15;
        int iA16;
        int iA17;
        int iA18;
        if (!getClass().equals(igVar.getClass())) {
            return getClass().getName().compareTo(igVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m619a()).compareTo(Boolean.valueOf(igVar.m619a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m619a() && (iA18 = ir.a(this.f839a, igVar.f839a)) != 0) {
            return iA18;
        }
        int iCompareTo2 = Boolean.valueOf(m621b()).compareTo(Boolean.valueOf(igVar.m621b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m621b() && (iA17 = ir.a(this.f838a, igVar.f838a)) != 0) {
            return iA17;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(igVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA16 = ir.a(this.f843b, igVar.f843b)) != 0) {
            return iA16;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(igVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA15 = ir.a(this.f845c, igVar.f845c)) != 0) {
            return iA15;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(igVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA14 = ir.a(this.f837a, igVar.f837a)) != 0) {
            return iA14;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(igVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA13 = ir.a(this.f846d, igVar.f846d)) != 0) {
            return iA13;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(igVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA12 = ir.a(this.f847e, igVar.f847e)) != 0) {
            return iA12;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(igVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA11 = ir.a(this.f848f, igVar.f848f)) != 0) {
            return iA11;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(igVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA10 = ir.a(this.f849g, igVar.f849g)) != 0) {
            return iA10;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(igVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA9 = ir.a(this.f842b, igVar.f842b)) != 0) {
            return iA9;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(igVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA8 = ir.a(this.f850h, igVar.f850h)) != 0) {
            return iA8;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(igVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA7 = ir.a(this.f851i, igVar.f851i)) != 0) {
            return iA7;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(igVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA6 = ir.a(this.f844c, igVar.f844c)) != 0) {
            return iA6;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(igVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA5 = ir.a(this.f852j, igVar.f852j)) != 0) {
            return iA5;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(igVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA4 = ir.a(this.f836a, igVar.f836a)) != 0) {
            return iA4;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(igVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA3 = ir.a(this.f853k, igVar.f853k)) != 0) {
            return iA3;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(igVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA2 = ir.a(this.f841b, igVar.f841b)) != 0) {
            return iA2;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(igVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (!r() || (iA = ir.a(this.f854l, igVar.f854l)) == 0) {
            return 0;
        }
        return iA;
    }

    public long a() {
        return this.f837a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m617a() {
        return this.f843b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m618a() throws jc {
        if (this.f843b == null) {
            throw new jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f845c != null) {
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
                    m618a();
                    return;
                }
                throw new jc("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (iyVarMo658a.f953a) {
                case 1:
                    if (b2 == 11) {
                        this.f839a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        hu huVar = new hu();
                        this.f838a = huVar;
                        huVar.a(jbVar);
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f843b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f845c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f837a = jbVar.mo657a();
                        a(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f846d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f847e = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f848f = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f849g = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 11:
                    if (b2 == 10) {
                        this.f842b = jbVar.mo657a();
                        b(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f850h = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 13:
                    if (b2 == 11) {
                        this.f851i = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 14:
                    if (b2 == 10) {
                        this.f844c = jbVar.mo657a();
                        c(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 15:
                    if (b2 == 11) {
                        this.f852j = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 16:
                    if (b2 == 8) {
                        this.f836a = jbVar.mo656a();
                        d(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 17:
                    if (b2 == 11) {
                        this.f853k = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 18:
                    if (b2 == 8) {
                        this.f841b = jbVar.mo656a();
                        e(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 19:
                    if (b2 == 11) {
                        this.f854l = jbVar.mo663a();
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
        this.f840a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m619a() {
        return this.f839a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m620a(ig igVar) {
        if (igVar == null) {
            return false;
        }
        boolean zM619a = m619a();
        boolean zM619a2 = igVar.m619a();
        if ((zM619a || zM619a2) && !(zM619a && zM619a2 && this.f839a.equals(igVar.f839a))) {
            return false;
        }
        boolean zM621b = m621b();
        boolean zM621b2 = igVar.m621b();
        if ((zM621b || zM621b2) && !(zM621b && zM621b2 && this.f838a.m557a(igVar.f838a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = igVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f843b.equals(igVar.f843b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = igVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f845c.equals(igVar.f845c))) || this.f837a != igVar.f837a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = igVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f846d.equals(igVar.f846d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = igVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f847e.equals(igVar.f847e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = igVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f848f.equals(igVar.f848f))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = igVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f849g.equals(igVar.f849g))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = igVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f842b == igVar.f842b)) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = igVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f850h.equals(igVar.f850h))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = igVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f851i.equals(igVar.f851i))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = igVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f844c == igVar.f844c)) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = igVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f852j.equals(igVar.f852j))) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = igVar.o();
        if ((zO || zO2) && !(zO && zO2 && this.f836a == igVar.f836a)) {
            return false;
        }
        boolean zP = p();
        boolean zP2 = igVar.p();
        if ((zP || zP2) && !(zP && zP2 && this.f853k.equals(igVar.f853k))) {
            return false;
        }
        boolean zQ = q();
        boolean zQ2 = igVar.q();
        if ((zQ || zQ2) && !(zQ && zQ2 && this.f841b == igVar.f841b)) {
            return false;
        }
        boolean zR = r();
        boolean zR2 = igVar.r();
        if (zR || zR2) {
            return zR && zR2 && this.f854l.equals(igVar.f854l);
        }
        return true;
    }

    public String b() {
        return this.f849g;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m618a();
        jbVar.a(f835a);
        if (this.f839a != null && m619a()) {
            jbVar.a(f19635a);
            jbVar.a(this.f839a);
            jbVar.b();
        }
        if (this.f838a != null && m621b()) {
            jbVar.a(f19636b);
            this.f838a.b(jbVar);
            jbVar.b();
        }
        if (this.f843b != null) {
            jbVar.a(f19637c);
            jbVar.a(this.f843b);
            jbVar.b();
        }
        if (this.f845c != null) {
            jbVar.a(d);
            jbVar.a(this.f845c);
            jbVar.b();
        }
        jbVar.a(e);
        jbVar.a(this.f837a);
        jbVar.b();
        if (this.f846d != null && f()) {
            jbVar.a(f);
            jbVar.a(this.f846d);
            jbVar.b();
        }
        if (this.f847e != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f847e);
            jbVar.b();
        }
        if (this.f848f != null && h()) {
            jbVar.a(h);
            jbVar.a(this.f848f);
            jbVar.b();
        }
        if (this.f849g != null && i()) {
            jbVar.a(i);
            jbVar.a(this.f849g);
            jbVar.b();
        }
        if (j()) {
            jbVar.a(j);
            jbVar.a(this.f842b);
            jbVar.b();
        }
        if (this.f850h != null && k()) {
            jbVar.a(k);
            jbVar.a(this.f850h);
            jbVar.b();
        }
        if (this.f851i != null && l()) {
            jbVar.a(l);
            jbVar.a(this.f851i);
            jbVar.b();
        }
        if (m()) {
            jbVar.a(m);
            jbVar.a(this.f844c);
            jbVar.b();
        }
        if (this.f852j != null && n()) {
            jbVar.a(n);
            jbVar.a(this.f852j);
            jbVar.b();
        }
        if (o()) {
            jbVar.a(o);
            jbVar.mo667a(this.f836a);
            jbVar.b();
        }
        if (this.f853k != null && p()) {
            jbVar.a(p);
            jbVar.a(this.f853k);
            jbVar.b();
        }
        if (q()) {
            jbVar.a(q);
            jbVar.mo667a(this.f841b);
            jbVar.b();
        }
        if (this.f854l != null && r()) {
            jbVar.a(r);
            jbVar.a(this.f854l);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public void b(boolean z) {
        this.f840a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m621b() {
        return this.f838a != null;
    }

    public void c(boolean z) {
        this.f840a.set(2, z);
    }

    public boolean c() {
        return this.f843b != null;
    }

    public void d(boolean z) {
        this.f840a.set(3, z);
    }

    public boolean d() {
        return this.f845c != null;
    }

    public void e(boolean z) {
        this.f840a.set(4, z);
    }

    public boolean e() {
        return this.f840a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ig)) {
            return m620a((ig) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f846d != null;
    }

    public boolean g() {
        return this.f847e != null;
    }

    public boolean h() {
        return this.f848f != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f849g != null;
    }

    public boolean j() {
        return this.f840a.get(1);
    }

    public boolean k() {
        return this.f850h != null;
    }

    public boolean l() {
        return this.f851i != null;
    }

    public boolean m() {
        return this.f840a.get(2);
    }

    public boolean n() {
        return this.f852j != null;
    }

    public boolean o() {
        return this.f840a.get(3);
    }

    public boolean p() {
        return this.f853k != null;
    }

    public boolean q() {
        return this.f840a.get(4);
    }

    public boolean r() {
        return this.f854l != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionRegistrationResult(");
        boolean z2 = false;
        if (m619a()) {
            sb.append("debug:");
            String str = this.f839a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m621b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            hu huVar = this.f838a;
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
        String str2 = this.f843b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f845c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f837a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f846d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("regId:");
            String str5 = this.f847e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("regSecret:");
            String str6 = this.f848f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str7 = this.f849g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("registeredAt:");
            sb.append(this.f842b);
        }
        if (k()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str8 = this.f850h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("clientId:");
            String str9 = this.f851i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f844c);
        }
        if (n()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str10 = this.f852j;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (o()) {
            sb.append(", ");
            sb.append("pushSdkVersionCode:");
            sb.append(this.f836a);
        }
        if (p()) {
            sb.append(", ");
            sb.append("hybridPushEndpoint:");
            String str11 = this.f853k;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (q()) {
            sb.append(", ");
            sb.append("appVersionCode:");
            sb.append(this.f841b);
        }
        if (r()) {
            sb.append(", ");
            sb.append("region:");
            String str12 = this.f854l;
            if (str12 == null) {
                sb.append("null");
            } else {
                sb.append(str12);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
