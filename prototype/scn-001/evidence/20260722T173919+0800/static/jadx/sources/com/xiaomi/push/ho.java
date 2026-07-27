package com.xiaomi.push;

import java.io.Serializable;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.xiaomi.push.jb r5) throws com.xiaomi.push.jc {
        /*
            r4 = this;
            r5.mo662a()
        L3:
            com.xiaomi.push.iy r0 = r5.mo658a()
            byte r1 = r0.f19670a
            if (r1 != 0) goto L33
            r5.f()
            boolean r5 = r4.m528a()
            if (r5 == 0) goto L18
            r4.m527a()
            return
        L18:
            com.xiaomi.push.jc r5 = new com.xiaomi.push.jc
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Required field 'version' was not found in serialized data! Struct: "
            r0.append(r1)
            java.lang.String r1 = r4.toString()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L33:
            short r0 = r0.f953a
            r2 = 8
            r3 = 1
            if (r0 == r3) goto L7b
            r3 = 2
            if (r0 == r3) goto L51
            r3 = 3
            if (r0 == r3) goto L44
        L40:
            com.xiaomi.push.je.a(r5, r1)
            goto L86
        L44:
            if (r1 != r2) goto L40
            int r0 = r5.mo656a()
            com.xiaomi.push.hl r0 = com.xiaomi.push.hl.a(r0)
            r4.f648a = r0
            goto L86
        L51:
            r0 = 15
            if (r1 != r0) goto L40
            com.xiaomi.push.iz r0 = r5.mo659a()
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.f954a
            r1.<init>(r2)
            r4.f650a = r1
            r1 = 0
        L63:
            int r2 = r0.f954a
            if (r1 >= r2) goto L77
            com.xiaomi.push.hq r2 = new com.xiaomi.push.hq
            r2.<init>()
            r2.a(r5)
            java.util.List<com.xiaomi.push.hq> r3 = r4.f650a
            r3.add(r2)
            int r1 = r1 + 1
            goto L63
        L77:
            r5.i()
            goto L86
        L7b:
            if (r1 != r2) goto L40
            int r0 = r5.mo656a()
            r4.f647a = r0
            r4.a(r3)
        L86:
            r5.g()
            goto L3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.ho.a(com.xiaomi.push.jb):void");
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
