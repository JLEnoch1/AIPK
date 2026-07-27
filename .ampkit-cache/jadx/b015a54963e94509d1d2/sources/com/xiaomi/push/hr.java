package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes5.dex */
public class hr implements iq<hr, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f663a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hs f664a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f665a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f666a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f667a = new BitSet(4);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f668a = false;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f669b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f670b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public long f671c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f672c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f673d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f674e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f675f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f676g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f677h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f678i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f679j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f680k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f681l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f662a = new jg("PushMessage");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19594a = new iy("", (byte) 12, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19595b = new iy("", (byte) 11, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19596c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 10, 5);
    private static final iy f = new iy("", (byte) 10, 6);
    private static final iy g = new iy("", (byte) 11, 7);
    private static final iy h = new iy("", (byte) 11, 8);
    private static final iy i = new iy("", (byte) 11, 9);
    private static final iy j = new iy("", (byte) 11, 10);
    private static final iy k = new iy("", (byte) 11, 11);
    private static final iy l = new iy("", (byte) 12, 12);
    private static final iy m = new iy("", (byte) 11, 13);
    private static final iy n = new iy("", (byte) 2, 14);
    private static final iy o = new iy("", (byte) 11, 15);
    private static final iy p = new iy("", (byte) 10, 16);
    private static final iy q = new iy("", (byte) 11, 20);
    private static final iy r = new iy("", (byte) 11, 21);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hr hrVar) {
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
        if (!getClass().equals(hrVar.getClass())) {
            return getClass().getName().compareTo(hrVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m539a()).compareTo(Boolean.valueOf(hrVar.m539a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m539a() && (iA18 = ir.a(this.f665a, hrVar.f665a)) != 0) {
            return iA18;
        }
        int iCompareTo2 = Boolean.valueOf(m541b()).compareTo(Boolean.valueOf(hrVar.m541b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m541b() && (iA17 = ir.a(this.f666a, hrVar.f666a)) != 0) {
            return iA17;
        }
        int iCompareTo3 = Boolean.valueOf(m542c()).compareTo(Boolean.valueOf(hrVar.m542c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m542c() && (iA16 = ir.a(this.f670b, hrVar.f670b)) != 0) {
            return iA16;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hrVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA15 = ir.a(this.f672c, hrVar.f672c)) != 0) {
            return iA15;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hrVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA14 = ir.a(this.f663a, hrVar.f663a)) != 0) {
            return iA14;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hrVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA13 = ir.a(this.f669b, hrVar.f669b)) != 0) {
            return iA13;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hrVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA12 = ir.a(this.f673d, hrVar.f673d)) != 0) {
            return iA12;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hrVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA11 = ir.a(this.f674e, hrVar.f674e)) != 0) {
            return iA11;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hrVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA10 = ir.a(this.f675f, hrVar.f675f)) != 0) {
            return iA10;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hrVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA9 = ir.a(this.f676g, hrVar.f676g)) != 0) {
            return iA9;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hrVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA8 = ir.a(this.f677h, hrVar.f677h)) != 0) {
            return iA8;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hrVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA7 = ir.a(this.f664a, hrVar.f664a)) != 0) {
            return iA7;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(hrVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA6 = ir.a(this.f678i, hrVar.f678i)) != 0) {
            return iA6;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(hrVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA5 = ir.a(this.f668a, hrVar.f668a)) != 0) {
            return iA5;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(hrVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA4 = ir.a(this.f679j, hrVar.f679j)) != 0) {
            return iA4;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(hrVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA3 = ir.a(this.f671c, hrVar.f671c)) != 0) {
            return iA3;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(hrVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA2 = ir.a(this.f680k, hrVar.f680k)) != 0) {
            return iA2;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(hrVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (!r() || (iA = ir.a(this.f681l, hrVar.f681l)) == 0) {
            return 0;
        }
        return iA;
    }

    public long a() {
        return this.f663a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m537a() {
        return this.f666a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m538a() throws jc {
        if (this.f666a == null) {
            throw new jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f670b == null) {
            throw new jc("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f672c != null) {
            return;
        }
        throw new jc("Required field 'payload' was not present! Struct: " + toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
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
                m538a();
                return;
            }
            short s = iyVarMo658a.f953a;
            if (s != 20) {
                if (s != 21) {
                    switch (s) {
                        case 1:
                            if (b2 == 12) {
                                hu huVar = new hu();
                                this.f665a = huVar;
                                huVar.a(jbVar);
                                continue;
                            }
                            break;
                        case 2:
                            if (b2 == 11) {
                                this.f666a = jbVar.mo663a();
                                continue;
                            }
                            break;
                        case 3:
                            if (b2 == 11) {
                                this.f670b = jbVar.mo663a();
                                continue;
                            }
                            break;
                        case 4:
                            if (b2 == 11) {
                                this.f672c = jbVar.mo663a();
                                continue;
                            }
                            break;
                        case 5:
                            if (b2 == 10) {
                                this.f663a = jbVar.mo657a();
                                a(true);
                                continue;
                            }
                            break;
                        case 6:
                            if (b2 == 10) {
                                this.f669b = jbVar.mo657a();
                                b(true);
                                continue;
                            }
                            break;
                        case 7:
                            if (b2 == 11) {
                                this.f673d = jbVar.mo663a();
                                continue;
                            }
                            break;
                        case 8:
                            if (b2 == 11) {
                                this.f674e = jbVar.mo663a();
                                continue;
                            }
                            break;
                        case 9:
                            if (b2 == 11) {
                                this.f675f = jbVar.mo663a();
                                continue;
                            }
                            break;
                        case 10:
                            if (b2 == 11) {
                                this.f676g = jbVar.mo663a();
                                continue;
                            }
                            break;
                        case 11:
                            if (b2 == 11) {
                                this.f677h = jbVar.mo663a();
                                continue;
                            }
                            break;
                        case 12:
                            if (b2 == 12) {
                                hs hsVar = new hs();
                                this.f664a = hsVar;
                                hsVar.a(jbVar);
                                continue;
                            }
                            break;
                        case 13:
                            if (b2 == 11) {
                                this.f678i = jbVar.mo663a();
                                continue;
                            }
                            break;
                        case 14:
                            if (b2 == 2) {
                                this.f668a = jbVar.mo668a();
                                c(true);
                            }
                            break;
                        case 15:
                            if (b2 == 11) {
                                this.f679j = jbVar.mo663a();
                                continue;
                            }
                            break;
                        case 16:
                            if (b2 == 10) {
                                this.f671c = jbVar.mo657a();
                                d(true);
                                continue;
                            }
                            break;
                    }
                    je.a(jbVar, b2);
                } else if (b2 == 11) {
                    this.f681l = jbVar.mo663a();
                } else {
                    je.a(jbVar, b2);
                }
            } else if (b2 == 11) {
                this.f680k = jbVar.mo663a();
            }
            jbVar.g();
        }
    }

    public void a(boolean z) {
        this.f667a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m539a() {
        return this.f665a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m540a(hr hrVar) {
        if (hrVar == null) {
            return false;
        }
        boolean zM539a = m539a();
        boolean zM539a2 = hrVar.m539a();
        if ((zM539a || zM539a2) && !(zM539a && zM539a2 && this.f665a.m557a(hrVar.f665a))) {
            return false;
        }
        boolean zM541b = m541b();
        boolean zM541b2 = hrVar.m541b();
        if ((zM541b || zM541b2) && !(zM541b && zM541b2 && this.f666a.equals(hrVar.f666a))) {
            return false;
        }
        boolean zM542c = m542c();
        boolean zM542c2 = hrVar.m542c();
        if ((zM542c || zM542c2) && !(zM542c && zM542c2 && this.f670b.equals(hrVar.f670b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = hrVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f672c.equals(hrVar.f672c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = hrVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f663a == hrVar.f663a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = hrVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f669b == hrVar.f669b)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = hrVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f673d.equals(hrVar.f673d))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = hrVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f674e.equals(hrVar.f674e))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = hrVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f675f.equals(hrVar.f675f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = hrVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f676g.equals(hrVar.f676g))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = hrVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f677h.equals(hrVar.f677h))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = hrVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f664a.m549a(hrVar.f664a))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = hrVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f678i.equals(hrVar.f678i))) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = hrVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f668a == hrVar.f668a)) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = hrVar.o();
        if ((zO || zO2) && !(zO && zO2 && this.f679j.equals(hrVar.f679j))) {
            return false;
        }
        boolean zP = p();
        boolean zP2 = hrVar.p();
        if ((zP || zP2) && !(zP && zP2 && this.f671c == hrVar.f671c)) {
            return false;
        }
        boolean zQ = q();
        boolean zQ2 = hrVar.q();
        if ((zQ || zQ2) && !(zQ && zQ2 && this.f680k.equals(hrVar.f680k))) {
            return false;
        }
        boolean zR = r();
        boolean zR2 = hrVar.r();
        if (zR || zR2) {
            return zR && zR2 && this.f681l.equals(hrVar.f681l);
        }
        return true;
    }

    public String b() {
        return this.f670b;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m538a();
        jbVar.a(f662a);
        if (this.f665a != null && m539a()) {
            jbVar.a(f19594a);
            this.f665a.b(jbVar);
            jbVar.b();
        }
        if (this.f666a != null) {
            jbVar.a(f19595b);
            jbVar.a(this.f666a);
            jbVar.b();
        }
        if (this.f670b != null) {
            jbVar.a(f19596c);
            jbVar.a(this.f670b);
            jbVar.b();
        }
        if (this.f672c != null) {
            jbVar.a(d);
            jbVar.a(this.f672c);
            jbVar.b();
        }
        if (e()) {
            jbVar.a(e);
            jbVar.a(this.f663a);
            jbVar.b();
        }
        if (f()) {
            jbVar.a(f);
            jbVar.a(this.f669b);
            jbVar.b();
        }
        if (this.f673d != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f673d);
            jbVar.b();
        }
        if (this.f674e != null && h()) {
            jbVar.a(h);
            jbVar.a(this.f674e);
            jbVar.b();
        }
        if (this.f675f != null && i()) {
            jbVar.a(i);
            jbVar.a(this.f675f);
            jbVar.b();
        }
        if (this.f676g != null && j()) {
            jbVar.a(j);
            jbVar.a(this.f676g);
            jbVar.b();
        }
        if (this.f677h != null && k()) {
            jbVar.a(k);
            jbVar.a(this.f677h);
            jbVar.b();
        }
        if (this.f664a != null && l()) {
            jbVar.a(l);
            this.f664a.b(jbVar);
            jbVar.b();
        }
        if (this.f678i != null && m()) {
            jbVar.a(m);
            jbVar.a(this.f678i);
            jbVar.b();
        }
        if (n()) {
            jbVar.a(n);
            jbVar.a(this.f668a);
            jbVar.b();
        }
        if (this.f679j != null && o()) {
            jbVar.a(o);
            jbVar.a(this.f679j);
            jbVar.b();
        }
        if (p()) {
            jbVar.a(p);
            jbVar.a(this.f671c);
            jbVar.b();
        }
        if (this.f680k != null && q()) {
            jbVar.a(q);
            jbVar.a(this.f680k);
            jbVar.b();
        }
        if (this.f681l != null && r()) {
            jbVar.a(r);
            jbVar.a(this.f681l);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public void b(boolean z) {
        this.f667a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m541b() {
        return this.f666a != null;
    }

    public String c() {
        return this.f672c;
    }

    public void c(boolean z) {
        this.f667a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m542c() {
        return this.f670b != null;
    }

    public void d(boolean z) {
        this.f667a.set(3, z);
    }

    public boolean d() {
        return this.f672c != null;
    }

    public boolean e() {
        return this.f667a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hr)) {
            return m540a((hr) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f667a.get(1);
    }

    public boolean g() {
        return this.f673d != null;
    }

    public boolean h() {
        return this.f674e != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f675f != null;
    }

    public boolean j() {
        return this.f676g != null;
    }

    public boolean k() {
        return this.f677h != null;
    }

    public boolean l() {
        return this.f664a != null;
    }

    public boolean m() {
        return this.f678i != null;
    }

    public boolean n() {
        return this.f667a.get(2);
    }

    public boolean o() {
        return this.f679j != null;
    }

    public boolean p() {
        return this.f667a.get(3);
    }

    public boolean q() {
        return this.f680k != null;
    }

    public boolean r() {
        return this.f681l != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("PushMessage(");
        if (m539a()) {
            sb.append("to:");
            hu huVar = this.f665a;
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
        String str = this.f666a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f670b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("payload:");
        String str3 = this.f672c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("createAt:");
            sb.append(this.f663a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("ttl:");
            sb.append(this.f669b);
        }
        if (g()) {
            sb.append(", ");
            sb.append("collapseKey:");
            String str4 = this.f673d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f674e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("regId:");
            String str6 = this.f675f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f676g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("topic:");
            String str8 = this.f677h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("metaInfo:");
            hs hsVar = this.f664a;
            if (hsVar == null) {
                sb.append("null");
            } else {
                sb.append(hsVar);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f678i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f668a);
        }
        if (o()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f679j;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (p()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.f671c);
        }
        if (q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f680k;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f681l;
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
