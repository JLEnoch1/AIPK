package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class hv implements iq<hv, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f708a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f709a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f710a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ii f711a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f712a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f714a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public short f715a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f717b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public short f718b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f719c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f720d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f721e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f722f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f723g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f724h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f725i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f726j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f727k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f728l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f707a = new jg("XmPushActionAckMessage");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19606a = new iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19607b = new iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19608c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 10, 5);
    private static final iy f = new iy("", (byte) 11, 6);
    private static final iy g = new iy("", (byte) 11, 7);
    private static final iy h = new iy("", (byte) 12, 8);
    private static final iy i = new iy("", (byte) 11, 9);
    private static final iy j = new iy("", (byte) 11, 10);
    private static final iy k = new iy("", (byte) 2, 11);
    private static final iy l = new iy("", (byte) 11, 12);
    private static final iy m = new iy("", (byte) 11, 13);
    private static final iy n = new iy("", (byte) 11, 14);
    private static final iy o = new iy("", (byte) 6, 15);
    private static final iy p = new iy("", (byte) 6, 16);
    private static final iy q = new iy("", (byte) 11, 20);
    private static final iy r = new iy("", (byte) 11, 21);
    private static final iy s = new iy("", (byte) 8, 22);
    private static final iy t = new iy("", com.umeng.analytics.pro.ei.k, 23);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f713a = new BitSet(5);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f716a = false;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hv hvVar) {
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
        int iA19;
        int iA20;
        if (!getClass().equals(hvVar.getClass())) {
            return getClass().getName().compareTo(hvVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m558a()).compareTo(Boolean.valueOf(hvVar.m558a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m558a() && (iA20 = ir.a(this.f712a, hvVar.f712a)) != 0) {
            return iA20;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hvVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA19 = ir.a(this.f710a, hvVar.f710a)) != 0) {
            return iA19;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hvVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA18 = ir.a(this.f717b, hvVar.f717b)) != 0) {
            return iA18;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hvVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA17 = ir.a(this.f719c, hvVar.f719c)) != 0) {
            return iA17;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hvVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA16 = ir.a(this.f709a, hvVar.f709a)) != 0) {
            return iA16;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hvVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA15 = ir.a(this.f720d, hvVar.f720d)) != 0) {
            return iA15;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hvVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA14 = ir.a(this.f721e, hvVar.f721e)) != 0) {
            return iA14;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hvVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA13 = ir.a(this.f711a, hvVar.f711a)) != 0) {
            return iA13;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hvVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA12 = ir.a(this.f722f, hvVar.f722f)) != 0) {
            return iA12;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hvVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA11 = ir.a(this.f723g, hvVar.f723g)) != 0) {
            return iA11;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(hvVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA10 = ir.a(this.f716a, hvVar.f716a)) != 0) {
            return iA10;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(hvVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA9 = ir.a(this.f724h, hvVar.f724h)) != 0) {
            return iA9;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(hvVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA8 = ir.a(this.f725i, hvVar.f725i)) != 0) {
            return iA8;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(hvVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA7 = ir.a(this.f726j, hvVar.f726j)) != 0) {
            return iA7;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(hvVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA6 = ir.a(this.f715a, hvVar.f715a)) != 0) {
            return iA6;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(hvVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA5 = ir.a(this.f718b, hvVar.f718b)) != 0) {
            return iA5;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(hvVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA4 = ir.a(this.f727k, hvVar.f727k)) != 0) {
            return iA4;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(hvVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (r() && (iA3 = ir.a(this.f728l, hvVar.f728l)) != 0) {
            return iA3;
        }
        int iCompareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(hvVar.s()));
        if (iCompareTo19 != 0) {
            return iCompareTo19;
        }
        if (s() && (iA2 = ir.a(this.f708a, hvVar.f708a)) != 0) {
            return iA2;
        }
        int iCompareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(hvVar.t()));
        if (iCompareTo20 != 0) {
            return iCompareTo20;
        }
        if (!t() || (iA = ir.a(this.f714a, hvVar.f714a)) == 0) {
            return 0;
        }
        return iA;
    }

    public hv a(long j2) {
        this.f709a = j2;
        a(true);
        return this;
    }

    public hv a(String str) {
        this.f717b = str;
        return this;
    }

    public hv a(short s2) {
        this.f715a = s2;
        c(true);
        return this;
    }

    public void a() throws jc {
        if (this.f717b == null) {
            throw new jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f719c != null) {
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
                    a();
                    return;
                }
                throw new jc("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            switch (iyVarMo658a.f953a) {
                case 1:
                    if (b2 == 11) {
                        this.f712a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        hu huVar = new hu();
                        this.f710a = huVar;
                        huVar.a(jbVar);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f717b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f719c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 5:
                    if (b2 == 10) {
                        this.f709a = jbVar.mo657a();
                        a(true);
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f720d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f721e = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 12) {
                        ii iiVar = new ii();
                        this.f711a = iiVar;
                        iiVar.a(jbVar);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f722f = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f723g = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 11:
                    if (b2 == 2) {
                        this.f716a = jbVar.mo668a();
                        b(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f724h = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 13:
                    if (b2 == 11) {
                        this.f725i = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 14:
                    if (b2 == 11) {
                        this.f726j = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 15:
                    if (b2 == 6) {
                        this.f715a = jbVar.mo665a();
                        c(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 16:
                    if (b2 == 6) {
                        this.f718b = jbVar.mo665a();
                        d(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 20:
                    if (b2 == 11) {
                        this.f727k = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 21:
                    if (b2 == 11) {
                        this.f728l = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 22:
                    if (b2 == 8) {
                        this.f708a = jbVar.mo656a();
                        e(true);
                    }
                    jbVar.g();
                    break;
                case 23:
                    if (b2 == 13) {
                        ja jaVarMo660a = jbVar.mo660a();
                        this.f714a = new HashMap(jaVarMo660a.f957a * 2);
                        for (int i2 = 0; i2 < jaVarMo660a.f957a; i2++) {
                            this.f714a.put(jbVar.mo663a(), jbVar.mo663a());
                        }
                        jbVar.h();
                    }
                    jbVar.g();
                    break;
            }
            je.a(jbVar, b2);
            jbVar.g();
        }
    }

    public void a(boolean z) {
        this.f713a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m558a() {
        return this.f712a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m559a(hv hvVar) {
        if (hvVar == null) {
            return false;
        }
        boolean zM558a = m558a();
        boolean zM558a2 = hvVar.m558a();
        if ((zM558a || zM558a2) && !(zM558a && zM558a2 && this.f712a.equals(hvVar.f712a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = hvVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f710a.m557a(hvVar.f710a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = hvVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f717b.equals(hvVar.f717b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = hvVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f719c.equals(hvVar.f719c))) || this.f709a != hvVar.f709a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = hvVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f720d.equals(hvVar.f720d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = hvVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f721e.equals(hvVar.f721e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = hvVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f711a.m627a(hvVar.f711a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = hvVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f722f.equals(hvVar.f722f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = hvVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f723g.equals(hvVar.f723g))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = hvVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f716a == hvVar.f716a)) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = hvVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f724h.equals(hvVar.f724h))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = hvVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f725i.equals(hvVar.f725i))) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = hvVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f726j.equals(hvVar.f726j))) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = hvVar.o();
        if ((zO || zO2) && !(zO && zO2 && this.f715a == hvVar.f715a)) {
            return false;
        }
        boolean zP = p();
        boolean zP2 = hvVar.p();
        if ((zP || zP2) && !(zP && zP2 && this.f718b == hvVar.f718b)) {
            return false;
        }
        boolean zQ = q();
        boolean zQ2 = hvVar.q();
        if ((zQ || zQ2) && !(zQ && zQ2 && this.f727k.equals(hvVar.f727k))) {
            return false;
        }
        boolean zR = r();
        boolean zR2 = hvVar.r();
        if ((zR || zR2) && !(zR && zR2 && this.f728l.equals(hvVar.f728l))) {
            return false;
        }
        boolean zS = s();
        boolean zS2 = hvVar.s();
        if ((zS || zS2) && !(zS && zS2 && this.f708a == hvVar.f708a)) {
            return false;
        }
        boolean zT = t();
        boolean zT2 = hvVar.t();
        if (zT || zT2) {
            return zT && zT2 && this.f714a.equals(hvVar.f714a);
        }
        return true;
    }

    public hv b(String str) {
        this.f719c = str;
        return this;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        a();
        jbVar.a(f707a);
        if (this.f712a != null && m558a()) {
            jbVar.a(f19606a);
            jbVar.a(this.f712a);
            jbVar.b();
        }
        if (this.f710a != null && b()) {
            jbVar.a(f19607b);
            this.f710a.b(jbVar);
            jbVar.b();
        }
        if (this.f717b != null) {
            jbVar.a(f19608c);
            jbVar.a(this.f717b);
            jbVar.b();
        }
        if (this.f719c != null) {
            jbVar.a(d);
            jbVar.a(this.f719c);
            jbVar.b();
        }
        jbVar.a(e);
        jbVar.a(this.f709a);
        jbVar.b();
        if (this.f720d != null && f()) {
            jbVar.a(f);
            jbVar.a(this.f720d);
            jbVar.b();
        }
        if (this.f721e != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f721e);
            jbVar.b();
        }
        if (this.f711a != null && h()) {
            jbVar.a(h);
            this.f711a.b(jbVar);
            jbVar.b();
        }
        if (this.f722f != null && i()) {
            jbVar.a(i);
            jbVar.a(this.f722f);
            jbVar.b();
        }
        if (this.f723g != null && j()) {
            jbVar.a(j);
            jbVar.a(this.f723g);
            jbVar.b();
        }
        if (k()) {
            jbVar.a(k);
            jbVar.a(this.f716a);
            jbVar.b();
        }
        if (this.f724h != null && l()) {
            jbVar.a(l);
            jbVar.a(this.f724h);
            jbVar.b();
        }
        if (this.f725i != null && m()) {
            jbVar.a(m);
            jbVar.a(this.f725i);
            jbVar.b();
        }
        if (this.f726j != null && n()) {
            jbVar.a(n);
            jbVar.a(this.f726j);
            jbVar.b();
        }
        if (o()) {
            jbVar.a(o);
            jbVar.a(this.f715a);
            jbVar.b();
        }
        if (p()) {
            jbVar.a(p);
            jbVar.a(this.f718b);
            jbVar.b();
        }
        if (this.f727k != null && q()) {
            jbVar.a(q);
            jbVar.a(this.f727k);
            jbVar.b();
        }
        if (this.f728l != null && r()) {
            jbVar.a(r);
            jbVar.a(this.f728l);
            jbVar.b();
        }
        if (s()) {
            jbVar.a(s);
            jbVar.mo667a(this.f708a);
            jbVar.b();
        }
        if (this.f714a != null && t()) {
            jbVar.a(t);
            jbVar.a(new ja((byte) 11, (byte) 11, this.f714a.size()));
            for (Map.Entry<String, String> entry : this.f714a.entrySet()) {
                jbVar.a(entry.getKey());
                jbVar.a(entry.getValue());
            }
            jbVar.d();
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public void b(boolean z) {
        this.f713a.set(1, z);
    }

    public boolean b() {
        return this.f710a != null;
    }

    public hv c(String str) {
        this.f720d = str;
        return this;
    }

    public void c(boolean z) {
        this.f713a.set(2, z);
    }

    public boolean c() {
        return this.f717b != null;
    }

    public hv d(String str) {
        this.f721e = str;
        return this;
    }

    public void d(boolean z) {
        this.f713a.set(3, z);
    }

    public boolean d() {
        return this.f719c != null;
    }

    public void e(boolean z) {
        this.f713a.set(4, z);
    }

    public boolean e() {
        return this.f713a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hv)) {
            return m559a((hv) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f720d != null;
    }

    public boolean g() {
        return this.f721e != null;
    }

    public boolean h() {
        return this.f711a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f722f != null;
    }

    public boolean j() {
        return this.f723g != null;
    }

    public boolean k() {
        return this.f713a.get(1);
    }

    public boolean l() {
        return this.f724h != null;
    }

    public boolean m() {
        return this.f725i != null;
    }

    public boolean n() {
        return this.f726j != null;
    }

    public boolean o() {
        return this.f713a.get(2);
    }

    public boolean p() {
        return this.f713a.get(3);
    }

    public boolean q() {
        return this.f727k != null;
    }

    public boolean r() {
        return this.f728l != null;
    }

    public boolean s() {
        return this.f713a.get(4);
    }

    public boolean t() {
        return this.f714a != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckMessage(");
        boolean z2 = false;
        if (m558a()) {
            sb.append("debug:");
            String str = this.f712a;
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
            hu huVar = this.f710a;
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
        String str2 = this.f717b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f719c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f709a);
        if (f()) {
            sb.append(", ");
            sb.append("topic:");
            String str4 = this.f720d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str5 = this.f721e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("request:");
            ii iiVar = this.f711a;
            if (iiVar == null) {
                sb.append("null");
            } else {
                sb.append(iiVar);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f722f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f723g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f716a);
        }
        if (l()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f724h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("callbackUrl:");
            String str9 = this.f725i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f726j;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (o()) {
            sb.append(", ");
            sb.append("deviceStatus:");
            sb.append((int) this.f715a);
        }
        if (p()) {
            sb.append(", ");
            sb.append("geoMsgStatus:");
            sb.append((int) this.f718b);
        }
        if (q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f727k;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f728l;
            if (str12 == null) {
                sb.append("null");
            } else {
                sb.append(str12);
            }
        }
        if (s()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f708a);
        }
        if (t()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f714a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
