package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes5.dex */
public class io implements iq<io, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f933a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f934a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f935a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f936a = new BitSet(1);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f937b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f938c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f939d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f940e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f941f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f942g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f932a = new jg("XmPushActionUnSubscriptionResult");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19659a = new iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19660b = new iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19661c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 10, 6);
    private static final iy f = new iy("", (byte) 11, 7);
    private static final iy g = new iy("", (byte) 11, 8);
    private static final iy h = new iy("", (byte) 11, 9);
    private static final iy i = new iy("", (byte) 11, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(io ioVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        if (!getClass().equals(ioVar.getClass())) {
            return getClass().getName().compareTo(ioVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m648a()).compareTo(Boolean.valueOf(ioVar.m648a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m648a() && (iA9 = ir.a(this.f935a, ioVar.f935a)) != 0) {
            return iA9;
        }
        int iCompareTo2 = Boolean.valueOf(m650b()).compareTo(Boolean.valueOf(ioVar.m650b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m650b() && (iA8 = ir.a(this.f934a, ioVar.f934a)) != 0) {
            return iA8;
        }
        int iCompareTo3 = Boolean.valueOf(m651c()).compareTo(Boolean.valueOf(ioVar.m651c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m651c() && (iA7 = ir.a(this.f937b, ioVar.f937b)) != 0) {
            return iA7;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ioVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA6 = ir.a(this.f938c, ioVar.f938c)) != 0) {
            return iA6;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ioVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA5 = ir.a(this.f933a, ioVar.f933a)) != 0) {
            return iA5;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ioVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA4 = ir.a(this.f939d, ioVar.f939d)) != 0) {
            return iA4;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ioVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA3 = ir.a(this.f940e, ioVar.f940e)) != 0) {
            return iA3;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ioVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA2 = ir.a(this.f941f, ioVar.f941f)) != 0) {
            return iA2;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ioVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!i() || (iA = ir.a(this.f942g, ioVar.f942g)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f937b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m647a() throws jc {
        if (this.f937b != null) {
            return;
        }
        throw new jc("Required field 'id' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.iq
    public void a(jb jbVar) throws jc {
        jbVar.mo662a();
        while (true) {
            iy iyVarMo658a = jbVar.mo658a();
            byte b2 = iyVarMo658a.f19670a;
            if (b2 == 0) {
                jbVar.f();
                m647a();
                return;
            }
            switch (iyVarMo658a.f953a) {
                case 1:
                    if (b2 == 11) {
                        this.f935a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        hu huVar = new hu();
                        this.f934a = huVar;
                        huVar.a(jbVar);
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f937b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f938c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f933a = jbVar.mo657a();
                        a(true);
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f939d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f940e = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f941f = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f942g = jbVar.mo663a();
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
        this.f936a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m648a() {
        return this.f935a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m649a(io ioVar) {
        if (ioVar == null) {
            return false;
        }
        boolean zM648a = m648a();
        boolean zM648a2 = ioVar.m648a();
        if ((zM648a || zM648a2) && !(zM648a && zM648a2 && this.f935a.equals(ioVar.f935a))) {
            return false;
        }
        boolean zM650b = m650b();
        boolean zM650b2 = ioVar.m650b();
        if ((zM650b || zM650b2) && !(zM650b && zM650b2 && this.f934a.m557a(ioVar.f934a))) {
            return false;
        }
        boolean zM651c = m651c();
        boolean zM651c2 = ioVar.m651c();
        if ((zM651c || zM651c2) && !(zM651c && zM651c2 && this.f937b.equals(ioVar.f937b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ioVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f938c.equals(ioVar.f938c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ioVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f933a == ioVar.f933a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ioVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f939d.equals(ioVar.f939d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ioVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f940e.equals(ioVar.f940e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ioVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f941f.equals(ioVar.f941f))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ioVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f942g.equals(ioVar.f942g);
        }
        return true;
    }

    public String b() {
        return this.f940e;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m647a();
        jbVar.a(f932a);
        if (this.f935a != null && m648a()) {
            jbVar.a(f19659a);
            jbVar.a(this.f935a);
            jbVar.b();
        }
        if (this.f934a != null && m650b()) {
            jbVar.a(f19660b);
            this.f934a.b(jbVar);
            jbVar.b();
        }
        if (this.f937b != null) {
            jbVar.a(f19661c);
            jbVar.a(this.f937b);
            jbVar.b();
        }
        if (this.f938c != null && d()) {
            jbVar.a(d);
            jbVar.a(this.f938c);
            jbVar.b();
        }
        if (e()) {
            jbVar.a(e);
            jbVar.a(this.f933a);
            jbVar.b();
        }
        if (this.f939d != null && f()) {
            jbVar.a(f);
            jbVar.a(this.f939d);
            jbVar.b();
        }
        if (this.f940e != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f940e);
            jbVar.b();
        }
        if (this.f941f != null && h()) {
            jbVar.a(h);
            jbVar.a(this.f941f);
            jbVar.b();
        }
        if (this.f942g != null && i()) {
            jbVar.a(i);
            jbVar.a(this.f942g);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m650b() {
        return this.f934a != null;
    }

    public String c() {
        return this.f942g;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m651c() {
        return this.f937b != null;
    }

    public boolean d() {
        return this.f938c != null;
    }

    public boolean e() {
        return this.f936a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof io)) {
            return m649a((io) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f939d != null;
    }

    public boolean g() {
        return this.f940e != null;
    }

    public boolean h() {
        return this.f941f != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f942g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscriptionResult(");
        boolean z2 = false;
        if (m648a()) {
            sb.append("debug:");
            String str = this.f935a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m650b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            hu huVar = this.f934a;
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
        String str2 = this.f937b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f938c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f933a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f939d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f940e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f941f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f942g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
