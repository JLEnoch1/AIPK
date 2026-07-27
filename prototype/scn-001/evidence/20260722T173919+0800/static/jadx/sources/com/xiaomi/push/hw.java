package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class hw implements iq<hw, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f731a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f732a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f734a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f735b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f736c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f737d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f738e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f739f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f740g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f729a = new jg("XmPushActionAckNotification");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19609a = new iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19610b = new iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19611c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 11, 5);
    private static final iy f = new iy("", (byte) 10, 7);
    private static final iy g = new iy("", (byte) 11, 8);
    private static final iy h = new iy("", com.umeng.analytics.pro.ei.k, 9);
    private static final iy i = new iy("", (byte) 11, 10);
    private static final iy j = new iy("", (byte) 11, 11);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f733a = new BitSet(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f730a = 0;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hw hwVar) {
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
        if (!getClass().equals(hwVar.getClass())) {
            return getClass().getName().compareTo(hwVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m562a()).compareTo(Boolean.valueOf(hwVar.m562a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m562a() && (iA10 = ir.a(this.f732a, hwVar.f732a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(m564b()).compareTo(Boolean.valueOf(hwVar.m564b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m564b() && (iA9 = ir.a(this.f731a, hwVar.f731a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hwVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA8 = ir.a(this.f735b, hwVar.f735b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(hwVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = ir.a(this.f736c, hwVar.f736c)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(hwVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = ir.a(this.f737d, hwVar.f737d)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(hwVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = ir.a(this.f730a, hwVar.f730a)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(hwVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = ir.a(this.f738e, hwVar.f738e)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(hwVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = ir.a(this.f734a, hwVar.f734a)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(hwVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = ir.a(this.f739f, hwVar.f739f)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(hwVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!j() || (iA = ir.a(this.f740g, hwVar.f740g)) == 0) {
            return 0;
        }
        return iA;
    }

    public hw a(long j2) {
        this.f730a = j2;
        a(true);
        return this;
    }

    public hw a(hu huVar) {
        this.f731a = huVar;
        return this;
    }

    public hw a(String str) {
        this.f735b = str;
        return this;
    }

    public String a() {
        return this.f735b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m560a() {
        return this.f734a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m561a() throws jc {
        if (this.f735b != null) {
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
                m561a();
                return;
            }
            switch (iyVarMo658a.f953a) {
                case 1:
                    if (b2 == 11) {
                        this.f732a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        hu huVar = new hu();
                        this.f731a = huVar;
                        huVar.a(jbVar);
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f735b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f736c = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f737d = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 10) {
                        this.f730a = jbVar.mo657a();
                        a(true);
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f738e = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 9:
                    if (b2 == 13) {
                        ja jaVarMo660a = jbVar.mo660a();
                        this.f734a = new HashMap(jaVarMo660a.f957a * 2);
                        for (int i2 = 0; i2 < jaVarMo660a.f957a; i2++) {
                            this.f734a.put(jbVar.mo663a(), jbVar.mo663a());
                        }
                        jbVar.h();
                    }
                    jbVar.g();
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f739f = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 11:
                    if (b2 == 11) {
                        this.f740g = jbVar.mo663a();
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
        this.f733a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m562a() {
        return this.f732a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m563a(hw hwVar) {
        if (hwVar == null) {
            return false;
        }
        boolean zM562a = m562a();
        boolean zM562a2 = hwVar.m562a();
        if ((zM562a || zM562a2) && !(zM562a && zM562a2 && this.f732a.equals(hwVar.f732a))) {
            return false;
        }
        boolean zM564b = m564b();
        boolean zM564b2 = hwVar.m564b();
        if ((zM564b || zM564b2) && !(zM564b && zM564b2 && this.f731a.m557a(hwVar.f731a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = hwVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f735b.equals(hwVar.f735b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = hwVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f736c.equals(hwVar.f736c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = hwVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f737d.equals(hwVar.f737d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = hwVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f730a == hwVar.f730a)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = hwVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f738e.equals(hwVar.f738e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = hwVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f734a.equals(hwVar.f734a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = hwVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f739f.equals(hwVar.f739f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = hwVar.j();
        if (zJ || zJ2) {
            return zJ && zJ2 && this.f740g.equals(hwVar.f740g);
        }
        return true;
    }

    public hw b(String str) {
        this.f736c = str;
        return this;
    }

    public String b() {
        return this.f737d;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m561a();
        jbVar.a(f729a);
        if (this.f732a != null && m562a()) {
            jbVar.a(f19609a);
            jbVar.a(this.f732a);
            jbVar.b();
        }
        if (this.f731a != null && m564b()) {
            jbVar.a(f19610b);
            this.f731a.b(jbVar);
            jbVar.b();
        }
        if (this.f735b != null) {
            jbVar.a(f19611c);
            jbVar.a(this.f735b);
            jbVar.b();
        }
        if (this.f736c != null && d()) {
            jbVar.a(d);
            jbVar.a(this.f736c);
            jbVar.b();
        }
        if (this.f737d != null && e()) {
            jbVar.a(e);
            jbVar.a(this.f737d);
            jbVar.b();
        }
        if (f()) {
            jbVar.a(f);
            jbVar.a(this.f730a);
            jbVar.b();
        }
        if (this.f738e != null && g()) {
            jbVar.a(g);
            jbVar.a(this.f738e);
            jbVar.b();
        }
        if (this.f734a != null && h()) {
            jbVar.a(h);
            jbVar.a(new ja((byte) 11, (byte) 11, this.f734a.size()));
            for (Map.Entry<String, String> entry : this.f734a.entrySet()) {
                jbVar.a(entry.getKey());
                jbVar.a(entry.getValue());
            }
            jbVar.d();
            jbVar.b();
        }
        if (this.f739f != null && i()) {
            jbVar.a(i);
            jbVar.a(this.f739f);
            jbVar.b();
        }
        if (this.f740g != null && j()) {
            jbVar.a(j);
            jbVar.a(this.f740g);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m564b() {
        return this.f731a != null;
    }

    public hw c(String str) {
        this.f737d = str;
        return this;
    }

    public boolean c() {
        return this.f735b != null;
    }

    public hw d(String str) {
        this.f738e = str;
        return this;
    }

    public boolean d() {
        return this.f736c != null;
    }

    public hw e(String str) {
        this.f739f = str;
        return this;
    }

    public boolean e() {
        return this.f737d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hw)) {
            return m563a((hw) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f733a.get(0);
    }

    public boolean g() {
        return this.f738e != null;
    }

    public boolean h() {
        return this.f734a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f739f != null;
    }

    public boolean j() {
        return this.f740g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckNotification(");
        boolean z2 = false;
        if (m562a()) {
            sb.append("debug:");
            String str = this.f732a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m564b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            hu huVar = this.f731a;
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
        String str2 = this.f735b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f736c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f737d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f730a);
        }
        if (g()) {
            sb.append(", ");
            sb.append("reason:");
            String str5 = this.f738e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f734a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f739f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f740g;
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
