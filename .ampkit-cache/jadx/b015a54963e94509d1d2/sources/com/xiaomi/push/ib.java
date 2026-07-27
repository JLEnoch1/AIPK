package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;

/* JADX INFO: loaded from: classes5.dex */
public class ib implements iq<ib, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hf f774a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hs f775a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hu f776a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f777a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ByteBuffer f778a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f781b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f773a = new jg("XmPushActionContainer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19624a = new iy("", (byte) 8, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19625b = new iy("", (byte) 2, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19626c = new iy("", (byte) 2, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 11, 5);
    private static final iy f = new iy("", (byte) 11, 6);
    private static final iy g = new iy("", (byte) 12, 7);
    private static final iy h = new iy("", (byte) 12, 8);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f779a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f780a = true;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f782b = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ib ibVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (!getClass().equals(ibVar.getClass())) {
            return getClass().getName().compareTo(ibVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m592a()).compareTo(Boolean.valueOf(ibVar.m592a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m592a() && (iA8 = ir.a(this.f774a, ibVar.f774a)) != 0) {
            return iA8;
        }
        int iCompareTo2 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ibVar.c()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (c() && (iA7 = ir.a(this.f780a, ibVar.f780a)) != 0) {
            return iA7;
        }
        int iCompareTo3 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ibVar.d()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (d() && (iA6 = ir.a(this.f782b, ibVar.f782b)) != 0) {
            return iA6;
        }
        int iCompareTo4 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ibVar.e()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (e() && (iA5 = ir.a(this.f778a, ibVar.f778a)) != 0) {
            return iA5;
        }
        int iCompareTo5 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ibVar.f()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (f() && (iA4 = ir.a(this.f777a, ibVar.f777a)) != 0) {
            return iA4;
        }
        int iCompareTo6 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ibVar.g()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (g() && (iA3 = ir.a(this.f781b, ibVar.f781b)) != 0) {
            return iA3;
        }
        int iCompareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ibVar.h()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (h() && (iA2 = ir.a(this.f776a, ibVar.f776a)) != 0) {
            return iA2;
        }
        int iCompareTo8 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ibVar.i()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!i() || (iA = ir.a(this.f775a, ibVar.f775a)) == 0) {
            return 0;
        }
        return iA;
    }

    public hf a() {
        return this.f774a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public hs m588a() {
        return this.f775a;
    }

    public ib a(hf hfVar) {
        this.f774a = hfVar;
        return this;
    }

    public ib a(hs hsVar) {
        this.f775a = hsVar;
        return this;
    }

    public ib a(hu huVar) {
        this.f776a = huVar;
        return this;
    }

    public ib a(String str) {
        this.f777a = str;
        return this;
    }

    public ib a(ByteBuffer byteBuffer) {
        this.f778a = byteBuffer;
        return this;
    }

    public ib a(boolean z) {
        this.f780a = z;
        m591a(true);
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m589a() {
        return this.f777a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m590a() throws jc {
        if (this.f774a == null) {
            throw new jc("Required field 'action' was not present! Struct: " + toString());
        }
        if (this.f778a == null) {
            throw new jc("Required field 'pushAction' was not present! Struct: " + toString());
        }
        if (this.f776a != null) {
            return;
        }
        throw new jc("Required field 'target' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.iq
    public void a(jb jbVar) throws jc {
        jbVar.mo662a();
        while (true) {
            iy iyVarMo658a = jbVar.mo658a();
            byte b2 = iyVarMo658a.f19670a;
            if (b2 == 0) {
                jbVar.f();
                if (!c()) {
                    throw new jc("Required field 'encryptAction' was not found in serialized data! Struct: " + toString());
                }
                if (d()) {
                    m590a();
                    return;
                }
                throw new jc("Required field 'isRequest' was not found in serialized data! Struct: " + toString());
            }
            switch (iyVarMo658a.f953a) {
                case 1:
                    if (b2 == 8) {
                        this.f774a = hf.a(jbVar.mo656a());
                    }
                    jbVar.g();
                    break;
                case 2:
                    if (b2 == 2) {
                        this.f780a = jbVar.mo668a();
                        m591a(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 3:
                    if (b2 == 2) {
                        this.f782b = jbVar.mo668a();
                        m595b(true);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f778a = jbVar.mo664a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f777a = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f781b = jbVar.mo663a();
                        continue;
                    }
                    jbVar.g();
                    break;
                case 7:
                    if (b2 == 12) {
                        hu huVar = new hu();
                        this.f776a = huVar;
                        huVar.a(jbVar);
                        continue;
                    }
                    jbVar.g();
                    break;
                case 8:
                    if (b2 == 12) {
                        hs hsVar = new hs();
                        this.f775a = hsVar;
                        hsVar.a(jbVar);
                        continue;
                    }
                    jbVar.g();
                    break;
            }
            je.a(jbVar, b2);
            jbVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m591a(boolean z) {
        this.f779a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m592a() {
        return this.f774a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m593a(ib ibVar) {
        if (ibVar == null) {
            return false;
        }
        boolean zM592a = m592a();
        boolean zM592a2 = ibVar.m592a();
        if (((zM592a || zM592a2) && (!zM592a || !zM592a2 || !this.f774a.equals(ibVar.f774a))) || this.f780a != ibVar.f780a || this.f782b != ibVar.f782b) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ibVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f778a.equals(ibVar.f778a))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ibVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f777a.equals(ibVar.f777a))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ibVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f781b.equals(ibVar.f781b))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ibVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f776a.m557a(ibVar.f776a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ibVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f775a.m549a(ibVar.f775a);
        }
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m594a() {
        a(ir.a(this.f778a));
        return this.f778a.array();
    }

    public ib b(String str) {
        this.f781b = str;
        return this;
    }

    public ib b(boolean z) {
        this.f782b = z;
        m595b(true);
        return this;
    }

    public String b() {
        return this.f781b;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m590a();
        jbVar.a(f773a);
        if (this.f774a != null) {
            jbVar.a(f19624a);
            jbVar.mo667a(this.f774a.a());
            jbVar.b();
        }
        jbVar.a(f19625b);
        jbVar.a(this.f780a);
        jbVar.b();
        jbVar.a(f19626c);
        jbVar.a(this.f782b);
        jbVar.b();
        if (this.f778a != null) {
            jbVar.a(d);
            jbVar.a(this.f778a);
            jbVar.b();
        }
        if (this.f777a != null && f()) {
            jbVar.a(e);
            jbVar.a(this.f777a);
            jbVar.b();
        }
        if (this.f781b != null && g()) {
            jbVar.a(f);
            jbVar.a(this.f781b);
            jbVar.b();
        }
        if (this.f776a != null) {
            jbVar.a(g);
            this.f776a.b(jbVar);
            jbVar.b();
        }
        if (this.f775a != null && i()) {
            jbVar.a(h);
            this.f775a.b(jbVar);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m595b(boolean z) {
        this.f779a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m596b() {
        return this.f780a;
    }

    public boolean c() {
        return this.f779a.get(0);
    }

    public boolean d() {
        return this.f779a.get(1);
    }

    public boolean e() {
        return this.f778a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ib)) {
            return m593a((ib) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f777a != null;
    }

    public boolean g() {
        return this.f781b != null;
    }

    public boolean h() {
        return this.f776a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f775a != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionContainer(");
        sb.append("action:");
        hf hfVar = this.f774a;
        if (hfVar == null) {
            sb.append("null");
        } else {
            sb.append(hfVar);
        }
        sb.append(", ");
        sb.append("encryptAction:");
        sb.append(this.f780a);
        sb.append(", ");
        sb.append("isRequest:");
        sb.append(this.f782b);
        sb.append(", ");
        sb.append("pushAction:");
        ByteBuffer byteBuffer = this.f778a;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            ir.a(byteBuffer, sb);
        }
        if (f()) {
            sb.append(", ");
            sb.append("appid:");
            String str = this.f777a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str2 = this.f781b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("target:");
        hu huVar = this.f776a;
        if (huVar == null) {
            sb.append("null");
        } else {
            sb.append(huVar);
        }
        if (i()) {
            sb.append(", ");
            sb.append("metaInfo:");
            hs hsVar = this.f775a;
            if (hsVar == null) {
                sb.append("null");
            } else {
                sb.append(hsVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
