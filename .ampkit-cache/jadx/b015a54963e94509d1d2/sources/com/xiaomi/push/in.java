package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class in implements iq<in, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f924a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f925a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f926a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f927b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f928c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f929d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f930e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f931f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f923a = new jg("XmPushActionUnSubscription");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19656a = new iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19657b = new iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19658c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 11, 5);
    private static final iy f = new iy("", (byte) 11, 6);
    private static final iy g = new iy("", (byte) 11, 7);
    private static final iy h = new iy("", com.umeng.analytics.pro.ei.m, 8);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(in inVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (!getClass().equals(inVar.getClass())) {
            return getClass().getName().compareTo(inVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m645a()).compareTo(Boolean.valueOf(inVar.m645a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m645a() && (iA8 = ir.a(this.f925a, inVar.f925a)) != 0) {
            return iA8;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(inVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA7 = ir.a(this.f924a, inVar.f924a)) != 0) {
            return iA7;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(inVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA6 = ir.a(this.f927b, inVar.f927b)) != 0) {
            return iA6;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(inVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA5 = ir.a(this.f928c, inVar.f928c)) != 0) {
            return iA5;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(inVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA4 = ir.a(this.f929d, inVar.f929d)) != 0) {
            return iA4;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(inVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA3 = ir.a(this.f930e, inVar.f930e)) != 0) {
            return iA3;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(inVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA2 = ir.a(this.f931f, inVar.f931f)) != 0) {
            return iA2;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(inVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!h() || (iA = ir.a(this.f926a, inVar.f926a)) == 0) {
            return 0;
        }
        return iA;
    }

    public in a(String str) {
        this.f927b = str;
        return this;
    }

    public void a() throws jc {
        if (this.f927b == null) {
            throw new jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f928c == null) {
            throw new jc("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f929d != null) {
            return;
        }
        throw new jc("Required field 'topic' was not present! Struct: " + toString());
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
                        this.f925a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        hu huVar = new hu();
                        this.f924a = huVar;
                        huVar.a(jbVar);
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f927b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f928c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f929d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f930e = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f931f = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 15) {
                        iz izVarMo659a = jbVar.mo659a();
                        this.f926a = new ArrayList(izVarMo659a.f954a);
                        for (int i = 0; i < izVarMo659a.f954a; i++) {
                            this.f926a.add(jbVar.mo663a());
                        }
                        jbVar.i();
                    }
                    jbVar.g();
                    break;
            }
            je.a(jbVar, b2);
            jbVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m645a() {
        return this.f925a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m646a(in inVar) {
        if (inVar == null) {
            return false;
        }
        boolean zM645a = m645a();
        boolean zM645a2 = inVar.m645a();
        if ((zM645a || zM645a2) && !(zM645a && zM645a2 && this.f925a.equals(inVar.f925a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = inVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f924a.m557a(inVar.f924a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = inVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f927b.equals(inVar.f927b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = inVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f928c.equals(inVar.f928c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = inVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f929d.equals(inVar.f929d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = inVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f930e.equals(inVar.f930e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = inVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f931f.equals(inVar.f931f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = inVar.h();
        if (zH || zH2) {
            return zH && zH2 && this.f926a.equals(inVar.f926a);
        }
        return true;
    }

    public in b(String str) {
        this.f928c = str;
        return this;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        a();
        jbVar.a(f923a);
        if (this.f925a != null && m645a()) {
            jbVar.a(f19656a);
            jbVar.a(this.f925a);
            jbVar.b();
        }
        if (this.f924a != null && b()) {
            jbVar.a(f19657b);
            this.f924a.b(jbVar);
            jbVar.b();
        }
        if (this.f927b != null) {
            jbVar.a(f19658c);
            jbVar.a(this.f927b);
            jbVar.b();
        }
        if (this.f928c != null) {
            jbVar.a(d);
            jbVar.a(this.f928c);
            jbVar.b();
        }
        if (this.f929d != null) {
            jbVar.a(e);
            jbVar.a(this.f929d);
            jbVar.b();
        }
        if (this.f930e != null && f()) {
            jbVar.a(f);
            jbVar.a(this.f930e);
            jbVar.b();
        }
        if (this.f931f != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f931f);
            jbVar.b();
        }
        if (this.f926a != null && h()) {
            jbVar.a(h);
            jbVar.a(new iz((byte) 11, this.f926a.size()));
            Iterator<String> it = this.f926a.iterator();
            while (it.hasNext()) {
                jbVar.a(it.next());
            }
            jbVar.e();
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public boolean b() {
        return this.f924a != null;
    }

    public in c(String str) {
        this.f929d = str;
        return this;
    }

    public boolean c() {
        return this.f927b != null;
    }

    public in d(String str) {
        this.f930e = str;
        return this;
    }

    public boolean d() {
        return this.f928c != null;
    }

    public in e(String str) {
        this.f931f = str;
        return this;
    }

    public boolean e() {
        return this.f929d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof in)) {
            return m646a((in) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f930e != null;
    }

    public boolean g() {
        return this.f931f != null;
    }

    public boolean h() {
        return this.f926a != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscription(");
        boolean z2 = false;
        if (m645a()) {
            sb.append("debug:");
            String str = this.f925a;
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
            hu huVar = this.f924a;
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
        String str2 = this.f927b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f928c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f929d;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f930e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f931f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f926a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
