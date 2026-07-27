package com.xiaomi.push;

import java.io.Serializable;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.xiaomi.push.jb r5) throws com.xiaomi.push.jc {
        /*
            r4 = this;
            r5.mo662a()
        L3:
            com.xiaomi.push.iy r0 = r5.mo658a()
            byte r1 = r0.f19670a
            if (r1 != 0) goto L12
            r5.f()
            r4.a()
            return
        L12:
            short r0 = r0.f953a
            r2 = 11
            r3 = 1
            if (r0 == r3) goto L56
            r3 = 2
            if (r0 == r3) goto L4d
            r2 = 3
            if (r0 == r2) goto L23
        L1f:
            com.xiaomi.push.je.a(r5, r1)
            goto L5e
        L23:
            r0 = 15
            if (r1 != r0) goto L1f
            com.xiaomi.push.iz r0 = r5.mo659a()
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.f954a
            r1.<init>(r2)
            r4.f500a = r1
            r1 = 0
        L35:
            int r2 = r0.f954a
            if (r1 >= r2) goto L49
            com.xiaomi.push.ex r2 = new com.xiaomi.push.ex
            r2.<init>()
            r2.a(r5)
            java.util.List<com.xiaomi.push.ex> r3 = r4.f500a
            r3.add(r2)
            int r1 = r1 + 1
            goto L35
        L49:
            r5.i()
            goto L5e
        L4d:
            if (r1 != r2) goto L1f
            java.lang.String r0 = r5.mo663a()
            r4.f501b = r0
            goto L5e
        L56:
            if (r1 != r2) goto L1f
            java.lang.String r0 = r5.mo663a()
            r4.f499a = r0
        L5e:
            r5.g()
            goto L3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.ey.a(com.xiaomi.push.jb):void");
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
