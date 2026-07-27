package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes5.dex */
public class ih implements iq<ih, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f856a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f857a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f858a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f859a = new BitSet(1);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f860b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f861c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f862d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f863e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f855a = new jg("XmPushActionSendFeedbackResult");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19638a = new iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19639b = new iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19640c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 10, 6);
    private static final iy f = new iy("", (byte) 11, 7);
    private static final iy g = new iy("", (byte) 11, 8);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ih ihVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        if (!getClass().equals(ihVar.getClass())) {
            return getClass().getName().compareTo(ihVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m622a()).compareTo(Boolean.valueOf(ihVar.m622a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m622a() && (iA7 = ir.a(this.f858a, ihVar.f858a)) != 0) {
            return iA7;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(ihVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA6 = ir.a(this.f857a, ihVar.f857a)) != 0) {
            return iA6;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ihVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA5 = ir.a(this.f860b, ihVar.f860b)) != 0) {
            return iA5;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ihVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA4 = ir.a(this.f861c, ihVar.f861c)) != 0) {
            return iA4;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ihVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA3 = ir.a(this.f856a, ihVar.f856a)) != 0) {
            return iA3;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ihVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA2 = ir.a(this.f862d, ihVar.f862d)) != 0) {
            return iA2;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ihVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (!g() || (iA = ir.a(this.f863e, ihVar.f863e)) == 0) {
            return 0;
        }
        return iA;
    }

    public void a() throws jc {
        if (this.f860b == null) {
            throw new jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f861c != null) {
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
                throw new jc("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (iyVarMo658a.f953a) {
                case 1:
                    if (b2 == 11) {
                        this.f858a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        hu huVar = new hu();
                        this.f857a = huVar;
                        huVar.a(jbVar);
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f860b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f861c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f856a = jbVar.mo657a();
                        a(true);
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f862d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f863e = jbVar.mo663a();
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
        this.f859a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m622a() {
        return this.f858a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m623a(ih ihVar) {
        if (ihVar == null) {
            return false;
        }
        boolean zM622a = m622a();
        boolean zM622a2 = ihVar.m622a();
        if ((zM622a || zM622a2) && !(zM622a && zM622a2 && this.f858a.equals(ihVar.f858a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = ihVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f857a.m557a(ihVar.f857a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = ihVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f860b.equals(ihVar.f860b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ihVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f861c.equals(ihVar.f861c))) || this.f856a != ihVar.f856a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ihVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f862d.equals(ihVar.f862d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ihVar.g();
        if (zG || zG2) {
            return zG && zG2 && this.f863e.equals(ihVar.f863e);
        }
        return true;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        a();
        jbVar.a(f855a);
        if (this.f858a != null && m622a()) {
            jbVar.a(f19638a);
            jbVar.a(this.f858a);
            jbVar.b();
        }
        if (this.f857a != null && b()) {
            jbVar.a(f19639b);
            this.f857a.b(jbVar);
            jbVar.b();
        }
        if (this.f860b != null) {
            jbVar.a(f19640c);
            jbVar.a(this.f860b);
            jbVar.b();
        }
        if (this.f861c != null) {
            jbVar.a(d);
            jbVar.a(this.f861c);
            jbVar.b();
        }
        jbVar.a(e);
        jbVar.a(this.f856a);
        jbVar.b();
        if (this.f862d != null && f()) {
            jbVar.a(f);
            jbVar.a(this.f862d);
            jbVar.b();
        }
        if (this.f863e != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f863e);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public boolean b() {
        return this.f857a != null;
    }

    public boolean c() {
        return this.f860b != null;
    }

    public boolean d() {
        return this.f861c != null;
    }

    public boolean e() {
        return this.f859a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ih)) {
            return m623a((ih) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f862d != null;
    }

    public boolean g() {
        return this.f863e != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendFeedbackResult(");
        boolean z2 = false;
        if (m622a()) {
            sb.append("debug:");
            String str = this.f858a;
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
            hu huVar = this.f857a;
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
        String str2 = this.f860b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f861c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f856a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f862d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f863e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
