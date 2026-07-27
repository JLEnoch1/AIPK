package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ey implements iq<ey, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f499a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<ex> f500a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f501b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f498a = new jg("StatsEvents");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19460a = new iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19461b = new iy("", (byte) 11, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19462c = new iy("", com.umeng.analytics.pro.ei.m, 3);

    public ey() {
    }

    public ey(String str, List<ex> list) {
        this();
        this.f499a = str;
        this.f500a = list;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ey eyVar) {
        int iA;
        int iA2;
        int iA3;
        if (!getClass().equals(eyVar.getClass())) {
            return getClass().getName().compareTo(eyVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m433a()).compareTo(Boolean.valueOf(eyVar.m433a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m433a() && (iA3 = ir.a(this.f499a, eyVar.f499a)) != 0) {
            return iA3;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(eyVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA2 = ir.a(this.f501b, eyVar.f501b)) != 0) {
            return iA2;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(eyVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!c() || (iA = ir.a(this.f500a, eyVar.f500a)) == 0) {
            return 0;
        }
        return iA;
    }

    public ey a(String str) {
        this.f501b = str;
        return this;
    }

    public void a() throws jc {
        if (this.f499a == null) {
            throw new jc("Required field 'uuid' was not present! Struct: " + toString());
        }
        if (this.f500a != null) {
            return;
        }
        throw new jc("Required field 'events' was not present! Struct: " + toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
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
                jbVar.f();
                a();
                return;
            }
            short s = iyVarMo658a.f953a;
            if (s != 1) {
                if (s != 2) {
                    if (s == 3 && b2 == 15) {
                        iz izVarMo659a = jbVar.mo659a();
                        this.f500a = new ArrayList(izVarMo659a.f954a);
                        for (int i = 0; i < izVarMo659a.f954a; i++) {
                            ex exVar = new ex();
                            exVar.a(jbVar);
                            this.f500a.add(exVar);
                        }
                        jbVar.i();
                    } else {
                        je.a(jbVar, b2);
                    }
                } else if (b2 == 11) {
                    this.f501b = jbVar.mo663a();
                }
            } else if (b2 == 11) {
                this.f499a = jbVar.mo663a();
            }
            jbVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m433a() {
        return this.f499a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m434a(ey eyVar) {
        if (eyVar == null) {
            return false;
        }
        boolean zM433a = m433a();
        boolean zM433a2 = eyVar.m433a();
        if ((zM433a || zM433a2) && !(zM433a && zM433a2 && this.f499a.equals(eyVar.f499a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = eyVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f501b.equals(eyVar.f501b))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = eyVar.c();
        if (zC || zC2) {
            return zC && zC2 && this.f500a.equals(eyVar.f500a);
        }
        return true;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) {
        a();
        jbVar.a(f498a);
        if (this.f499a != null) {
            jbVar.a(f19460a);
            jbVar.a(this.f499a);
            jbVar.b();
        }
        if (this.f501b != null && b()) {
            jbVar.a(f19461b);
            jbVar.a(this.f501b);
            jbVar.b();
        }
        if (this.f500a != null) {
            jbVar.a(f19462c);
            jbVar.a(new iz((byte) 12, this.f500a.size()));
            Iterator<ex> it = this.f500a.iterator();
            while (it.hasNext()) {
                it.next().b(jbVar);
            }
            jbVar.e();
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public boolean b() {
        return this.f501b != null;
    }

    public boolean c() {
        return this.f500a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ey)) {
            return m434a((ey) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvents(");
        sb.append("uuid:");
        String str = this.f499a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (b()) {
            sb.append(", ");
            sb.append("operator:");
            String str2 = this.f501b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("events:");
        List<ex> list = this.f500a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
