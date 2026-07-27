package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes5.dex */
public class hn implements iq<hn, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f642a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public hh f643a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f644a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f645a = new BitSet(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f641a = new jg("DataCollectionItem");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19582a = new iy("", (byte) 10, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19583b = new iy("", (byte) 8, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19584c = new iy("", (byte) 11, 3);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hn hnVar) {
        int iA;
        int iA2;
        int iA3;
        if (!getClass().equals(hnVar.getClass())) {
            return getClass().getName().compareTo(hnVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m524a()).compareTo(Boolean.valueOf(hnVar.m524a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m524a() && (iA3 = ir.a(this.f642a, hnVar.f642a)) != 0) {
            return iA3;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hnVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA2 = ir.a(this.f643a, hnVar.f643a)) != 0) {
            return iA2;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(hnVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!c() || (iA = ir.a(this.f644a, hnVar.f644a)) == 0) {
            return 0;
        }
        return iA;
    }

    public hn a(long j) {
        this.f642a = j;
        a(true);
        return this;
    }

    public hn a(hh hhVar) {
        this.f643a = hhVar;
        return this;
    }

    public hn a(String str) {
        this.f644a = str;
        return this;
    }

    public String a() {
        return this.f644a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m523a() throws jc {
        if (this.f643a == null) {
            throw new jc("Required field 'collectionType' was not present! Struct: " + toString());
        }
        if (this.f644a != null) {
            return;
        }
        throw new jc("Required field 'content' was not present! Struct: " + toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    @Override // com.xiaomi.push.iq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.xiaomi.push.jb r4) throws com.xiaomi.push.jc {
        /*
            r3 = this;
            r4.mo662a()
        L3:
            com.xiaomi.push.iy r0 = r4.mo658a()
            byte r1 = r0.f19670a
            if (r1 != 0) goto L33
            r4.f()
            boolean r4 = r3.m524a()
            if (r4 == 0) goto L18
            r3.m523a()
            return
        L18:
            com.xiaomi.push.jc r4 = new com.xiaomi.push.jc
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Required field 'collectedAt' was not found in serialized data! Struct: "
            r0.append(r1)
            java.lang.String r1 = r3.toString()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L33:
            short r0 = r0.f953a
            r2 = 1
            if (r0 == r2) goto L5c
            r2 = 2
            if (r0 == r2) goto L4d
            r2 = 3
            if (r0 == r2) goto L42
        L3e:
            com.xiaomi.push.je.a(r4, r1)
            goto L69
        L42:
            r0 = 11
            if (r1 != r0) goto L3e
            java.lang.String r0 = r4.mo663a()
            r3.f644a = r0
            goto L69
        L4d:
            r0 = 8
            if (r1 != r0) goto L3e
            int r0 = r4.mo656a()
            com.xiaomi.push.hh r0 = com.xiaomi.push.hh.a(r0)
            r3.f643a = r0
            goto L69
        L5c:
            r0 = 10
            if (r1 != r0) goto L3e
            long r0 = r4.mo657a()
            r3.f642a = r0
            r3.a(r2)
        L69:
            r4.g()
            goto L3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hn.a(com.xiaomi.push.jb):void");
    }

    public void a(boolean z) {
        this.f645a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m524a() {
        return this.f645a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m525a(hn hnVar) {
        if (hnVar == null || this.f642a != hnVar.f642a) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = hnVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f643a.equals(hnVar.f643a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = hnVar.c();
        if (zC || zC2) {
            return zC && zC2 && this.f644a.equals(hnVar.f644a);
        }
        return true;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) throws jc {
        m523a();
        jbVar.a(f641a);
        jbVar.a(f19582a);
        jbVar.a(this.f642a);
        jbVar.b();
        if (this.f643a != null) {
            jbVar.a(f19583b);
            jbVar.mo667a(this.f643a.a());
            jbVar.b();
        }
        if (this.f644a != null) {
            jbVar.a(f19584c);
            jbVar.a(this.f644a);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public boolean b() {
        return this.f643a != null;
    }

    public boolean c() {
        return this.f644a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hn)) {
            return m525a((hn) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DataCollectionItem(");
        sb.append("collectedAt:");
        sb.append(this.f642a);
        sb.append(", ");
        sb.append("collectionType:");
        hh hhVar = this.f643a;
        if (hhVar == null) {
            sb.append("null");
        } else {
            sb.append(hhVar);
        }
        sb.append(", ");
        sb.append("content:");
        String str = this.f644a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }
}
