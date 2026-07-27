package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ie implements iq<ie, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f788a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f789a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f790a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ByteBuffer f791a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f792a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f793a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f794a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f795b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f796b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f797c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f798d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f799e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f800f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f801g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f802h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f803i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f787a = new jg("XmPushActionNotification");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19629a = new iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19630b = new iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19631c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 11, 5);
    private static final iy f = new iy("", (byte) 2, 6);
    private static final iy g = new iy("", (byte) 11, 7);
    private static final iy h = new iy("", com.umeng.analytics.pro.ei.k, 8);
    private static final iy i = new iy("", (byte) 11, 9);
    private static final iy j = new iy("", (byte) 11, 10);
    private static final iy k = new iy("", (byte) 11, 12);
    private static final iy l = new iy("", (byte) 11, 13);
    private static final iy m = new iy("", (byte) 11, 14);
    private static final iy n = new iy("", (byte) 10, 15);
    private static final iy o = new iy("", (byte) 2, 20);

    public ie() {
        this.f792a = new BitSet(3);
        this.f794a = true;
        this.f796b = false;
    }

    public ie(String str, boolean z) {
        this();
        this.f795b = str;
        this.f794a = z;
        m606a(true);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ie ieVar) {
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
        if (!getClass().equals(ieVar.getClass())) {
            return getClass().getName().compareTo(ieVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m607a()).compareTo(Boolean.valueOf(ieVar.m607a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m607a() && (iA15 = ir.a(this.f790a, ieVar.f790a)) != 0) {
            return iA15;
        }
        int iCompareTo2 = Boolean.valueOf(m610b()).compareTo(Boolean.valueOf(ieVar.m610b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m610b() && (iA14 = ir.a(this.f789a, ieVar.f789a)) != 0) {
            return iA14;
        }
        int iCompareTo3 = Boolean.valueOf(m611c()).compareTo(Boolean.valueOf(ieVar.m611c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m611c() && (iA13 = ir.a(this.f795b, ieVar.f795b)) != 0) {
            return iA13;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ieVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA12 = ir.a(this.f797c, ieVar.f797c)) != 0) {
            return iA12;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ieVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA11 = ir.a(this.f798d, ieVar.f798d)) != 0) {
            return iA11;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ieVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA10 = ir.a(this.f794a, ieVar.f794a)) != 0) {
            return iA10;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ieVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA9 = ir.a(this.f799e, ieVar.f799e)) != 0) {
            return iA9;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ieVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA8 = ir.a(this.f793a, ieVar.f793a)) != 0) {
            return iA8;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ieVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA7 = ir.a(this.f800f, ieVar.f800f)) != 0) {
            return iA7;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(ieVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA6 = ir.a(this.f801g, ieVar.f801g)) != 0) {
            return iA6;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(ieVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA5 = ir.a(this.f802h, ieVar.f802h)) != 0) {
            return iA5;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(ieVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA4 = ir.a(this.f803i, ieVar.f803i)) != 0) {
            return iA4;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(ieVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA3 = ir.a(this.f791a, ieVar.f791a)) != 0) {
            return iA3;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(ieVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA2 = ir.a(this.f788a, ieVar.f788a)) != 0) {
            return iA2;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(ieVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (!o() || (iA = ir.a(this.f796b, ieVar.f796b)) == 0) {
            return 0;
        }
        return iA;
    }

    public hu a() {
        return this.f789a;
    }

    public ie a(String str) {
        this.f795b = str;
        return this;
    }

    public ie a(ByteBuffer byteBuffer) {
        this.f791a = byteBuffer;
        return this;
    }

    public ie a(Map<String, String> map) {
        this.f793a = map;
        return this;
    }

    public ie a(boolean z) {
        this.f794a = z;
        m606a(true);
        return this;
    }

    public ie a(byte[] bArr) {
        a(ByteBuffer.wrap(bArr));
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m603a() {
        return this.f795b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m604a() {
        return this.f793a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m605a() throws jc {
        if (this.f795b != null) {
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
                if (f()) {
                    m605a();
                    return;
                }
                throw new jc("Required field 'requireAck' was not found in serialized data! Struct: " + toString());
            }
            switch (iyVarMo658a.f953a) {
                case 1:
                    if (b2 == 11) {
                        this.f790a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        hu huVar = new hu();
                        this.f789a = huVar;
                        huVar.a(jbVar);
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f795b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f797c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f798d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 2) {
                        this.f794a = jbVar.mo668a();
                        m606a(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f799e = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 13) {
                        ja jaVarMo660a = jbVar.mo660a();
                        this.f793a = new HashMap(jaVarMo660a.f957a * 2);
                        for (int i2 = 0; i2 < jaVarMo660a.f957a; i2++) {
                            this.f793a.put(jbVar.mo663a(), jbVar.mo663a());
                        }
                        jbVar.h();
                    }
                    jbVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f800f = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f801g = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f802h = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 13:
                    if (b2 == 11) {
                        this.f803i = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 14:
                    if (b2 == 11) {
                        this.f791a = jbVar.mo664a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 15:
                    if (b2 == 10) {
                        this.f788a = jbVar.mo657a();
                        b(true);
                    }
                    jbVar.g();
                    break;
                case 20:
                    if (b2 == 2) {
                        this.f796b = jbVar.mo668a();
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

    public void a(String str, String str2) {
        if (this.f793a == null) {
            this.f793a = new HashMap();
        }
        this.f793a.put(str, str2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m606a(boolean z) {
        this.f792a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m607a() {
        return this.f790a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m608a(ie ieVar) {
        if (ieVar == null) {
            return false;
        }
        boolean zM607a = m607a();
        boolean zM607a2 = ieVar.m607a();
        if ((zM607a || zM607a2) && !(zM607a && zM607a2 && this.f790a.equals(ieVar.f790a))) {
            return false;
        }
        boolean zM610b = m610b();
        boolean zM610b2 = ieVar.m610b();
        if ((zM610b || zM610b2) && !(zM610b && zM610b2 && this.f789a.m557a(ieVar.f789a))) {
            return false;
        }
        boolean zM611c = m611c();
        boolean zM611c2 = ieVar.m611c();
        if ((zM611c || zM611c2) && !(zM611c && zM611c2 && this.f795b.equals(ieVar.f795b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ieVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f797c.equals(ieVar.f797c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ieVar.e();
        if (((zE || zE2) && !(zE && zE2 && this.f798d.equals(ieVar.f798d))) || this.f794a != ieVar.f794a) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ieVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f799e.equals(ieVar.f799e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ieVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f793a.equals(ieVar.f793a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ieVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f800f.equals(ieVar.f800f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = ieVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f801g.equals(ieVar.f801g))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = ieVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f802h.equals(ieVar.f802h))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = ieVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f803i.equals(ieVar.f803i))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = ieVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f791a.equals(ieVar.f791a))) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = ieVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f788a == ieVar.f788a)) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = ieVar.o();
        if (zO || zO2) {
            return zO && zO2 && this.f796b == ieVar.f796b;
        }
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m609a() {
        a(ir.a(this.f791a));
        return this.f791a.array();
    }

    public ie b(String str) {
        this.f797c = str;
        return this;
    }

    public String b() {
        return this.f797c;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m605a();
        jbVar.a(f787a);
        if (this.f790a != null && m607a()) {
            jbVar.a(f19629a);
            jbVar.a(this.f790a);
            jbVar.b();
        }
        if (this.f789a != null && m610b()) {
            jbVar.a(f19630b);
            this.f789a.b(jbVar);
            jbVar.b();
        }
        if (this.f795b != null) {
            jbVar.a(f19631c);
            jbVar.a(this.f795b);
            jbVar.b();
        }
        if (this.f797c != null && d()) {
            jbVar.a(d);
            jbVar.a(this.f797c);
            jbVar.b();
        }
        if (this.f798d != null && e()) {
            jbVar.a(e);
            jbVar.a(this.f798d);
            jbVar.b();
        }
        jbVar.a(f);
        jbVar.a(this.f794a);
        jbVar.b();
        if (this.f799e != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f799e);
            jbVar.b();
        }
        if (this.f793a != null && h()) {
            jbVar.a(h);
            jbVar.a(new ja((byte) 11, (byte) 11, this.f793a.size()));
            for (Map.Entry<String, String> entry : this.f793a.entrySet()) {
                jbVar.a(entry.getKey());
                jbVar.a(entry.getValue());
            }
            jbVar.d();
            jbVar.b();
        }
        if (this.f800f != null && i()) {
            jbVar.a(i);
            jbVar.a(this.f800f);
            jbVar.b();
        }
        if (this.f801g != null && j()) {
            jbVar.a(j);
            jbVar.a(this.f801g);
            jbVar.b();
        }
        if (this.f802h != null && k()) {
            jbVar.a(k);
            jbVar.a(this.f802h);
            jbVar.b();
        }
        if (this.f803i != null && l()) {
            jbVar.a(l);
            jbVar.a(this.f803i);
            jbVar.b();
        }
        if (this.f791a != null && m()) {
            jbVar.a(m);
            jbVar.a(this.f791a);
            jbVar.b();
        }
        if (n()) {
            jbVar.a(n);
            jbVar.a(this.f788a);
            jbVar.b();
        }
        if (o()) {
            jbVar.a(o);
            jbVar.a(this.f796b);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public void b(boolean z) {
        this.f792a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m610b() {
        return this.f789a != null;
    }

    public ie c(String str) {
        this.f798d = str;
        return this;
    }

    public String c() {
        return this.f800f;
    }

    public void c(boolean z) {
        this.f792a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m611c() {
        return this.f795b != null;
    }

    public ie d(String str) {
        this.f800f = str;
        return this;
    }

    public boolean d() {
        return this.f797c != null;
    }

    public boolean e() {
        return this.f798d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ie)) {
            return m608a((ie) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f792a.get(0);
    }

    public boolean g() {
        return this.f799e != null;
    }

    public boolean h() {
        return this.f793a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f800f != null;
    }

    public boolean j() {
        return this.f801g != null;
    }

    public boolean k() {
        return this.f802h != null;
    }

    public boolean l() {
        return this.f803i != null;
    }

    public boolean m() {
        return this.f791a != null;
    }

    public boolean n() {
        return this.f792a.get(1);
    }

    public boolean o() {
        return this.f792a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionNotification(");
        boolean z2 = false;
        if (m607a()) {
            sb.append("debug:");
            String str = this.f790a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m610b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            hu huVar = this.f789a;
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
        String str2 = this.f795b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f797c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f798d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        sb.append(", ");
        sb.append("requireAck:");
        sb.append(this.f794a);
        if (g()) {
            sb.append(", ");
            sb.append("payload:");
            String str5 = this.f799e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f793a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f800f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f801g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f802h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f803i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("binaryExtra:");
            ByteBuffer byteBuffer = this.f791a;
            if (byteBuffer == null) {
                sb.append("null");
            } else {
                ir.a(byteBuffer, sb);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f788a);
        }
        if (o()) {
            sb.append(", ");
            sb.append("alreadyLogClickInXmq:");
            sb.append(this.f796b);
        }
        sb.append(")");
        return sb.toString();
    }
}
