package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ho implements iq<ho, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f647a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hl f648a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f649a = new BitSet(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<hq> f650a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f646a = new jg("NormalConfig");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19585a = new iy("", (byte) 8, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19586b = new iy("", com.umeng.analytics.pro.ei.m, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19587c = new iy("", (byte) 8, 3);

    public int a() {
        return this.f647a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ho hoVar) {
        int iA;
        int iA2;
        int iA3;
        if (!getClass().equals(hoVar.getClass())) {
            return getClass().getName().compareTo(hoVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m528a()).compareTo(Boolean.valueOf(hoVar.m528a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m528a() && (iA3 = ir.a(this.f647a, hoVar.f647a)) != 0) {
            return iA3;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hoVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA2 = ir.a(this.f650a, hoVar.f650a)) != 0) {
            return iA2;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hoVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!c() || (iA = ir.a(this.f648a, hoVar.f648a)) == 0) {
            return 0;
        }
        return iA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public hl m526a() {
        return this.f648a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m527a() throws jc {
        if (this.f650a != null) {
            return;
        }
        throw new jc("Required field 'configItems' was not present! Struct: " + toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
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
                break;
            }
            short s = iyVarMo658a.f953a;
            if (s != 1) {
                if (s != 2) {
                    if (s == 3 && b2 == 8) {
                        this.f648a = hl.a(jbVar.mo656a());
                    } else {
                        je.a(jbVar, b2);
                    }
                } else if (b2 == 15) {
                    iz izVarMo659a = jbVar.mo659a();
                    this.f650a = new ArrayList(izVarMo659a.f954a);
                    for (int i = 0; i < izVarMo659a.f954a; i++) {
                        hq hqVar = new hq();
                        hqVar.a(jbVar);
                        this.f650a.add(hqVar);
                    }
                    jbVar.i();
                }
            } else if (b2 == 8) {
                this.f647a = jbVar.mo656a();
                a(true);
            }
            jbVar.g();
        }
        jbVar.f();
        if (m528a()) {
            m527a();
            return;
        }
        throw new jc("Required field 'version' was not found in serialized data! Struct: " + toString());
    }

    public void a(boolean z) {
        this.f649a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m528a() {
        return this.f649a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m529a(ho hoVar) {
        if (hoVar == null || this.f647a != hoVar.f647a) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = hoVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f650a.equals(hoVar.f650a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = hoVar.c();
        if (zC || zC2) {
            return zC && zC2 && this.f648a.equals(hoVar.f648a);
        }
        return true;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m527a();
        jbVar.a(f646a);
        jbVar.a(f19585a);
        jbVar.mo667a(this.f647a);
        jbVar.b();
        if (this.f650a != null) {
            jbVar.a(f19586b);
            jbVar.a(new iz((byte) 12, this.f650a.size()));
            Iterator<hq> it = this.f650a.iterator();
            while (it.hasNext()) {
                it.next().b(jbVar);
            }
            jbVar.e();
            jbVar.b();
        }
        if (this.f648a != null && c()) {
            jbVar.a(f19587c);
            jbVar.mo667a(this.f648a.a());
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public boolean b() {
        return this.f650a != null;
    }

    public boolean c() {
        return this.f648a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ho)) {
            return m529a((ho) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NormalConfig(");
        sb.append("version:");
        sb.append(this.f647a);
        sb.append(", ");
        sb.append("configItems:");
        List<hq> list = this.f650a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        if (c()) {
            sb.append(", ");
            sb.append("type:");
            hl hlVar = this.f648a;
            if (hlVar == null) {
                sb.append("null");
            } else {
                sb.append(hlVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
