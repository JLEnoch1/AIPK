package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes5.dex */
public class hu implements iq<hu, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f701a;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f706d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jg f699a = new jg("Target");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f19603a = new iy("", (byte) 10, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iy f19604b = new iy("", (byte) 11, 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final iy f19605c = new iy("", (byte) 11, 3);
    private static final iy d = new iy("", (byte) 11, 4);
    private static final iy e = new iy("", (byte) 2, 5);
    private static final iy f = new iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f702a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f700a = 5;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f704b = "xiaomi.com";

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f705c = "";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f703a = false;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hu huVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        if (!getClass().equals(huVar.getClass())) {
            return getClass().getName().compareTo(huVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m556a()).compareTo(Boolean.valueOf(huVar.m556a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m556a() && (iA6 = ir.a(this.f700a, huVar.f700a)) != 0) {
            return iA6;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(huVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA5 = ir.a(this.f701a, huVar.f701a)) != 0) {
            return iA5;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(huVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA4 = ir.a(this.f704b, huVar.f704b)) != 0) {
            return iA4;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(huVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA3 = ir.a(this.f705c, huVar.f705c)) != 0) {
            return iA3;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(huVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA2 = ir.a(this.f703a, huVar.f703a)) != 0) {
            return iA2;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(huVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (!f() || (iA = ir.a(this.f706d, huVar.f706d)) == 0) {
            return 0;
        }
        return iA;
    }

    public void a() throws jc {
        if (this.f701a != null) {
            return;
        }
        throw new jc("Required field 'userId' was not present! Struct: " + toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    @Override // com.xiaomi.push.iq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.xiaomi.push.jb r7) {
        /*
            r6 = this;
            r7.mo662a()
        L3:
            com.xiaomi.push.iy r0 = r7.mo658a()
            byte r1 = r0.f19670a
            if (r1 != 0) goto L33
            r7.f()
            boolean r7 = r6.m556a()
            if (r7 == 0) goto L18
            r6.a()
            return
        L18:
            com.xiaomi.push.jc r7 = new com.xiaomi.push.jc
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Required field 'channelId' was not found in serialized data! Struct: "
            r0.append(r1)
            java.lang.String r1 = r6.toString()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        L33:
            short r0 = r0.f953a
            r2 = 1
            if (r0 == r2) goto L7d
            r3 = 2
            r4 = 11
            if (r0 == r3) goto L74
            r5 = 3
            if (r0 == r5) goto L6b
            r5 = 4
            if (r0 == r5) goto L62
            r5 = 5
            if (r0 == r5) goto L56
            r2 = 7
            if (r0 == r2) goto L4d
        L49:
            com.xiaomi.push.je.a(r7, r1)
            goto L8a
        L4d:
            if (r1 != r4) goto L49
            java.lang.String r0 = r7.mo663a()
            r6.f706d = r0
            goto L8a
        L56:
            if (r1 != r3) goto L49
            boolean r0 = r7.mo668a()
            r6.f703a = r0
            r6.b(r2)
            goto L8a
        L62:
            if (r1 != r4) goto L49
            java.lang.String r0 = r7.mo663a()
            r6.f705c = r0
            goto L8a
        L6b:
            if (r1 != r4) goto L49
            java.lang.String r0 = r7.mo663a()
            r6.f704b = r0
            goto L8a
        L74:
            if (r1 != r4) goto L49
            java.lang.String r0 = r7.mo663a()
            r6.f701a = r0
            goto L8a
        L7d:
            r0 = 10
            if (r1 != r0) goto L49
            long r0 = r7.mo657a()
            r6.f700a = r0
            r6.a(r2)
        L8a:
            r7.g()
            goto L3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.hu.a(com.xiaomi.push.jb):void");
    }

    public void a(boolean z) {
        this.f702a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m556a() {
        return this.f702a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m557a(hu huVar) {
        if (huVar == null || this.f700a != huVar.f700a) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = huVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f701a.equals(huVar.f701a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = huVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f704b.equals(huVar.f704b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = huVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f705c.equals(huVar.f705c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = huVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f703a == huVar.f703a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = huVar.f();
        if (zF || zF2) {
            return zF && zF2 && this.f706d.equals(huVar.f706d);
        }
        return true;
    }

    @Override // com.xiaomi.push.iq
    public void b(jb jbVar) {
        a();
        jbVar.a(f699a);
        jbVar.a(f19603a);
        jbVar.a(this.f700a);
        jbVar.b();
        if (this.f701a != null) {
            jbVar.a(f19604b);
            jbVar.a(this.f701a);
            jbVar.b();
        }
        if (this.f704b != null && c()) {
            jbVar.a(f19605c);
            jbVar.a(this.f704b);
            jbVar.b();
        }
        if (this.f705c != null && d()) {
            jbVar.a(d);
            jbVar.a(this.f705c);
            jbVar.b();
        }
        if (e()) {
            jbVar.a(e);
            jbVar.a(this.f703a);
            jbVar.b();
        }
        if (this.f706d != null && f()) {
            jbVar.a(f);
            jbVar.a(this.f706d);
            jbVar.b();
        }
        jbVar.c();
        jbVar.mo666a();
    }

    public void b(boolean z) {
        this.f702a.set(1, z);
    }

    public boolean b() {
        return this.f701a != null;
    }

    public boolean c() {
        return this.f704b != null;
    }

    public boolean d() {
        return this.f705c != null;
    }

    public boolean e() {
        return this.f702a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hu)) {
            return m557a((hu) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f706d != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Target(");
        sb.append("channelId:");
        sb.append(this.f700a);
        sb.append(", ");
        sb.append("userId:");
        String str = this.f701a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (c()) {
            sb.append(", ");
            sb.append("server:");
            String str2 = this.f704b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (d()) {
            sb.append(", ");
            sb.append("resource:");
            String str3 = this.f705c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("isPreview:");
            sb.append(this.f703a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("token:");
            String str4 = this.f706d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
