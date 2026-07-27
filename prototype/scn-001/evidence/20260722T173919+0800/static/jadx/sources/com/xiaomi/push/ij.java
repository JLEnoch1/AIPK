package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ij implements iq<ij, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f879a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f880a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f881a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f882b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f883c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f884d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f885e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f886f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f878a = new jg("XmPushActionSubscription");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19644a = new iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19645b = new iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19646c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 11, 5);
    private static final iy f = new iy("", (byte) 11, 6);
    private static final iy g = new iy("", (byte) 11, 7);
    private static final iy h = new iy("", com.umeng.analytics.pro.ei.m, 8);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ij ijVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (!getClass().equals(ijVar.getClass())) {
            return getClass().getName().compareTo(ijVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m633a()).compareTo(Boolean.valueOf(ijVar.m633a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m633a() && (iA8 = ir.a(this.f880a, ijVar.f880a)) != 0) {
            return iA8;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(ijVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA7 = ir.a(this.f879a, ijVar.f879a)) != 0) {
            return iA7;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ijVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA6 = ir.a(this.f882b, ijVar.f882b)) != 0) {
            return iA6;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ijVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA5 = ir.a(this.f883c, ijVar.f883c)) != 0) {
            return iA5;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ijVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA4 = ir.a(this.f884d, ijVar.f884d)) != 0) {
            return iA4;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ijVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA3 = ir.a(this.f885e, ijVar.f885e)) != 0) {
            return iA3;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ijVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA2 = ir.a(this.f886f, ijVar.f886f)) != 0) {
            return iA2;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ijVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!h() || (iA = ir.a(this.f881a, ijVar.f881a)) == 0) {
            return 0;
        }
        return iA;
    }

    public ij a(String str) {
        this.f882b = str;
        return this;
    }

    public void a() throws jc {
        if (this.f882b == null) {
            throw new jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f883c == null) {
            throw new jc("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f884d != null) {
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
                        this.f880a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        hu huVar = new hu();
                        this.f879a = huVar;
                        huVar.a(jbVar);
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f882b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f883c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f884d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f885e = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f886f = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 15) {
                        iz izVarMo659a = jbVar.mo659a();
                        this.f881a = new ArrayList(izVarMo659a.f954a);
                        for (int i = 0; i < izVarMo659a.f954a; i++) {
                            this.f881a.add(jbVar.mo663a());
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
    public boolean m633a() {
        return this.f880a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m634a(ij ijVar) {
        if (ijVar == null) {
            return false;
        }
        boolean zM633a = m633a();
        boolean zM633a2 = ijVar.m633a();
        if ((zM633a || zM633a2) && !(zM633a && zM633a2 && this.f880a.equals(ijVar.f880a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = ijVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f879a.m557a(ijVar.f879a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = ijVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f882b.equals(ijVar.f882b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ijVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f883c.equals(ijVar.f883c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ijVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f884d.equals(ijVar.f884d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ijVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f885e.equals(ijVar.f885e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ijVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f886f.equals(ijVar.f886f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ijVar.h();
        if (zH || zH2) {
            return zH && zH2 && this.f881a.equals(ijVar.f881a);
        }
        return true;
    }

    public ij b(String str) {
        this.f883c = str;
        return this;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        a();
        jbVar.a(f878a);
        if (this.f880a != null && m633a()) {
            jbVar.a(f19644a);
            jbVar.a(this.f880a);
            jbVar.b();
        }
        if (this.f879a != null && b()) {
            jbVar.a(f19645b);
            this.f879a.b(jbVar);
            jbVar.b();
        }
        if (this.f882b != null) {
            jbVar.a(f19646c);
            jbVar.a(this.f882b);
            jbVar.b();
        }
        if (this.f883c != null) {
            jbVar.a(d);
            jbVar.a(this.f883c);
            jbVar.b();
        }
        if (this.f884d != null) {
            jbVar.a(e);
            jbVar.a(this.f884d);
            jbVar.b();
        }
        if (this.f885e != null && f()) {
            jbVar.a(f);
            jbVar.a(this.f885e);
            jbVar.b();
        }
        if (this.f886f != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f886f);
            jbVar.b();
        }
        if (this.f881a != null && h()) {
            jbVar.a(h);
            jbVar.a(new iz((byte) 11, this.f881a.size()));
            Iterator<String> it = this.f881a.iterator();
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
        return this.f879a != null;
    }

    public ij c(String str) {
        this.f884d = str;
        return this;
    }

    public boolean c() {
        return this.f882b != null;
    }

    public ij d(String str) {
        this.f885e = str;
        return this;
    }

    public boolean d() {
        return this.f883c != null;
    }

    public ij e(String str) {
        this.f886f = str;
        return this;
    }

    public boolean e() {
        return this.f884d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ij)) {
            return m634a((ij) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f885e != null;
    }

    public boolean g() {
        return this.f886f != null;
    }

    public boolean h() {
        return this.f881a != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscription(");
        boolean z2 = false;
        if (m633a()) {
            sb.append("debug:");
            String str = this.f880a;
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
            hu huVar = this.f879a;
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
        String str2 = this.f882b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f883c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f884d;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f885e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f886f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f881a;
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
