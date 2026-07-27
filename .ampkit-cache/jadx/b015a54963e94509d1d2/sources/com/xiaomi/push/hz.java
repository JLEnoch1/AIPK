package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class hz implements iq<hz, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f748a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f749a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f750a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f752a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f754b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f756c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f757d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f758e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f747a = new jg("XmPushActionCommand");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19615a = new iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19616b = new iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19617c = new iy("", (byte) 11, 4);
    private static final iy d = new iy("", (byte) 11, 5);
    private static final iy e = new iy("", com.umeng.analytics.pro.ei.m, 6);
    private static final iy f = new iy("", (byte) 11, 7);
    private static final iy g = new iy("", (byte) 11, 9);
    private static final iy h = new iy("", (byte) 2, 10);
    private static final iy i = new iy("", (byte) 2, 11);
    private static final iy j = new iy("", (byte) 10, 12);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f751a = new BitSet(3);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f753a = false;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f755b = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hz hzVar) {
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
        if (!getClass().equals(hzVar.getClass())) {
            return getClass().getName().compareTo(hzVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m571a()).compareTo(Boolean.valueOf(hzVar.m571a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m571a() && (iA10 = ir.a(this.f749a, hzVar.f749a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hzVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA9 = ir.a(this.f750a, hzVar.f750a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hzVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA8 = ir.a(this.f754b, hzVar.f754b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hzVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = ir.a(this.f756c, hzVar.f756c)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hzVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = ir.a(this.f752a, hzVar.f752a)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hzVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = ir.a(this.f757d, hzVar.f757d)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hzVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = ir.a(this.f758e, hzVar.f758e)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hzVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = ir.a(this.f753a, hzVar.f753a)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hzVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = ir.a(this.f755b, hzVar.f755b)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hzVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!j() || (iA = ir.a(this.f748a, hzVar.f748a)) == 0) {
            return 0;
        }
        return iA;
    }

    public hz a(String str) {
        this.f750a = str;
        return this;
    }

    public hz a(List<String> list) {
        this.f752a = list;
        return this;
    }

    public String a() {
        return this.f756c;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m569a() throws jc {
        if (this.f750a == null) {
            throw new jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f754b == null) {
            throw new jc("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f756c != null) {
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
                m569a();
                return;
            }
            switch (iyVarMo658a.f953a) {
                case 2:
                    if (b2 == 12) {
                        hu huVar = new hu();
                        this.f749a = huVar;
                        huVar.a(jbVar);
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f750a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f754b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f756c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 15) {
                        iz izVarMo659a = jbVar.mo659a();
                        this.f752a = new ArrayList(izVarMo659a.f954a);
                        for (int i2 = 0; i2 < izVarMo659a.f954a; i2++) {
                            this.f752a.add(jbVar.mo663a());
                        }
                        jbVar.i();
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f757d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f758e = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 10:
                    if (b2 == 2) {
                        this.f753a = jbVar.mo668a();
                        a(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 11:
                    if (b2 == 2) {
                        this.f755b = jbVar.mo668a();
                        b(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 12:
                    if (b2 == 10) {
                        this.f748a = jbVar.mo657a();
                        c(true);
                    }
                    jbVar.g();
                    break;
            }
            je.a(jbVar, b2);
            jbVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m570a(String str) {
        if (this.f752a == null) {
            this.f752a = new ArrayList();
        }
        this.f752a.add(str);
    }

    public void a(boolean z) {
        this.f751a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m571a() {
        return this.f749a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m572a(hz hzVar) {
        if (hzVar == null) {
            return false;
        }
        boolean zM571a = m571a();
        boolean zM571a2 = hzVar.m571a();
        if ((zM571a || zM571a2) && !(zM571a && zM571a2 && this.f749a.m557a(hzVar.f749a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = hzVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f750a.equals(hzVar.f750a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = hzVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f754b.equals(hzVar.f754b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = hzVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f756c.equals(hzVar.f756c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = hzVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f752a.equals(hzVar.f752a))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = hzVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f757d.equals(hzVar.f757d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = hzVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f758e.equals(hzVar.f758e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = hzVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f753a == hzVar.f753a)) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = hzVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f755b == hzVar.f755b)) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = hzVar.j();
        if (zJ || zJ2) {
            return zJ && zJ2 && this.f748a == hzVar.f748a;
        }
        return true;
    }

    public hz b(String str) {
        this.f754b = str;
        return this;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m569a();
        jbVar.a(f747a);
        if (this.f749a != null && m571a()) {
            jbVar.a(f19615a);
            this.f749a.b(jbVar);
            jbVar.b();
        }
        if (this.f750a != null) {
            jbVar.a(f19616b);
            jbVar.a(this.f750a);
            jbVar.b();
        }
        if (this.f754b != null) {
            jbVar.a(f19617c);
            jbVar.a(this.f754b);
            jbVar.b();
        }
        if (this.f756c != null) {
            jbVar.a(d);
            jbVar.a(this.f756c);
            jbVar.b();
        }
        if (this.f752a != null && e()) {
            jbVar.a(e);
            jbVar.a(new iz((byte) 11, this.f752a.size()));
            Iterator<String> it = this.f752a.iterator();
            while (it.hasNext()) {
                jbVar.a(it.next());
            }
            jbVar.e();
            jbVar.b();
        }
        if (this.f757d != null && f()) {
            jbVar.a(f);
            jbVar.a(this.f757d);
            jbVar.b();
        }
        if (this.f758e != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f758e);
            jbVar.b();
        }
        if (h()) {
            jbVar.a(h);
            jbVar.a(this.f753a);
            jbVar.b();
        }
        if (i()) {
            jbVar.a(i);
            jbVar.a(this.f755b);
            jbVar.b();
        }
        if (j()) {
            jbVar.a(j);
            jbVar.a(this.f748a);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public void b(boolean z) {
        this.f751a.set(1, z);
    }

    public boolean b() {
        return this.f750a != null;
    }

    public hz c(String str) {
        this.f756c = str;
        return this;
    }

    public void c(boolean z) {
        this.f751a.set(2, z);
    }

    public boolean c() {
        return this.f754b != null;
    }

    public hz d(String str) {
        this.f757d = str;
        return this;
    }

    public boolean d() {
        return this.f756c != null;
    }

    public hz e(String str) {
        this.f758e = str;
        return this;
    }

    public boolean e() {
        return this.f752a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hz)) {
            return m572a((hz) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f757d != null;
    }

    public boolean g() {
        return this.f758e != null;
    }

    public boolean h() {
        return this.f751a.get(0);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f751a.get(1);
    }

    public boolean j() {
        return this.f751a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionCommand(");
        if (m571a()) {
            sb.append("target:");
            hu huVar = this.f749a;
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
        String str = this.f750a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f754b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f756c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f752a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f757d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f758e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("updateCache:");
            sb.append(this.f753a);
        }
        if (i()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f755b);
        }
        if (j()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f748a);
        }
        sb.append(")");
        return sb.toString();
    }
}
