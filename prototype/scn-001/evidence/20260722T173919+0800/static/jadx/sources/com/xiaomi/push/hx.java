package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes5.dex */
public class hx implements iq<hx, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f742a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f743a = new BitSet(2);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f744b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f741a = new jg("XmPushActionCheckClientInfo");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19612a = new iy("", (byte) 8, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19613b = new iy("", (byte) 8, 2);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hx hxVar) {
        int iA;
        int iA2;
        if (!getClass().equals(hxVar.getClass())) {
            return getClass().getName().compareTo(hxVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m565a()).compareTo(Boolean.valueOf(hxVar.m565a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m565a() && (iA2 = ir.a(this.f742a, hxVar.f742a)) != 0) {
            return iA2;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hxVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (!b() || (iA = ir.a(this.f744b, hxVar.f744b)) == 0) {
            return 0;
        }
        return iA;
    }

    public hx a(int i) {
        this.f742a = i;
        a(true);
        return this;
    }

    public void a() {
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    @Override // com.xiaomi.push.iq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.xiaomi.push.jb r6) throws com.xiaomi.push.jc {
        /*
            r5 = this;
            r6.mo662a()
        L3:
            com.xiaomi.push.iy r0 = r6.mo658a()
            byte r1 = r0.f19670a
            if (r1 != 0) goto L54
            r6.f()
            boolean r6 = r5.m565a()
            if (r6 == 0) goto L39
            boolean r6 = r5.b()
            if (r6 == 0) goto L1e
            r5.a()
            return
        L1e:
            com.xiaomi.push.jc r6 = new com.xiaomi.push.jc
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Required field 'pluginConfigVersion' was not found in serialized data! Struct: "
            r0.append(r1)
            java.lang.String r1 = r5.toString()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        L39:
            com.xiaomi.push.jc r6 = new com.xiaomi.push.jc
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Required field 'miscConfigVersion' was not found in serialized data! Struct: "
            r0.append(r1)
            java.lang.String r1 = r5.toString()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        L54:
            short r0 = r0.f953a
            r2 = 8
            r3 = 1
            if (r0 == r3) goto L6e
            r4 = 2
            if (r0 == r4) goto L62
        L5e:
            com.xiaomi.push.je.a(r6, r1)
            goto L79
        L62:
            if (r1 != r2) goto L5e
            int r0 = r6.mo656a()
            r5.f744b = r0
            r5.b(r3)
            goto L79
        L6e:
            if (r1 != r2) goto L5e
            int r0 = r6.mo656a()
            r5.f742a = r0
            r5.a(r3)
        L79:
            r6.g()
            goto L3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hx.a(com.xiaomi.push.jb):void");
    }

    public void a(boolean z) {
        this.f743a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m565a() {
        return this.f743a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m566a(hx hxVar) {
        return hxVar != null && this.f742a == hxVar.f742a && this.f744b == hxVar.f744b;
    }

    public hx b(int i) {
        this.f744b = i;
        b(true);
        return this;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) {
        a();
        jbVar.a(f741a);
        jbVar.a(f19612a);
        jbVar.mo667a(this.f742a);
        jbVar.b();
        jbVar.a(f19613b);
        jbVar.mo667a(this.f744b);
        jbVar.b();
        jbVar.c();
        jbVar.mo666a();
    }

    public void b(boolean z) {
        this.f743a.set(1, z);
    }

    public boolean b() {
        return this.f743a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hx)) {
            return m566a((hx) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "XmPushActionCheckClientInfo(miscConfigVersion:" + this.f742a + ", pluginConfigVersion:" + this.f744b + ")";
    }
}
