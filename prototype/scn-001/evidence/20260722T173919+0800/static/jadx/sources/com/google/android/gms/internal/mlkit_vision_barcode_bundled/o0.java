package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.b36;
import defpackage.d16;
import defpackage.f06;
import defpackage.jx5;
import defpackage.jz5;
import defpackage.p26;
import defpackage.s26;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class o0 {
    private static final o0 d = new o0(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final h2 f10831a = new d2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10833c;

    private o0() {
    }

    public static int a(jz5 jz5Var, Object obj) {
        int iZzd;
        int iA;
        zzhf zzhfVarD = jz5Var.D();
        int iZza = jz5Var.zza();
        jz5Var.G();
        int iA2 = g0.a(iZza << 3);
        if (zzhfVarD == zzhf.zzj) {
            p26 p26Var = (p26) obj;
            byte[] bArr = z0.f10889b;
            if (p26Var instanceof jx5) {
                throw null;
            }
            iA2 += iA2;
        }
        zzhg zzhgVar = zzhg.INT;
        int iB = 4;
        switch (zzhfVarD.ordinal()) {
            case 0:
                ((Double) obj).doubleValue();
                iB = 8;
                return iA2 + iB;
            case 1:
                ((Float) obj).floatValue();
                return iA2 + iB;
            case 2:
                iB = g0.b(((Long) obj).longValue());
                return iA2 + iB;
            case 3:
                iB = g0.b(((Long) obj).longValue());
                return iA2 + iB;
            case 4:
                iB = g0.b(((Integer) obj).intValue());
                return iA2 + iB;
            case 5:
                ((Long) obj).longValue();
                iB = 8;
                return iA2 + iB;
            case 6:
                ((Integer) obj).intValue();
                return iA2 + iB;
            case 7:
                ((Boolean) obj).booleanValue();
                iB = 1;
                return iA2 + iB;
            case 8:
                if (!(obj instanceof zzdf)) {
                    iB = g0.C((String) obj);
                    return iA2 + iB;
                }
                iZzd = ((zzdf) obj).zzd();
                iA = g0.a(iZzd);
                iB = iA + iZzd;
                return iA2 + iB;
            case 9:
                iB = ((p26) obj).a();
                return iA2 + iB;
            case 10:
                if (!(obj instanceof d16)) {
                    iB = g0.A((p26) obj);
                    return iA2 + iB;
                }
                iZzd = ((d16) obj).a();
                iA = g0.a(iZzd);
                iB = iA + iZzd;
                return iA2 + iB;
            case 11:
                if (obj instanceof zzdf) {
                    iZzd = ((zzdf) obj).zzd();
                    iA = g0.a(iZzd);
                } else {
                    iZzd = ((byte[]) obj).length;
                    iA = g0.a(iZzd);
                }
                iB = iA + iZzd;
                return iA2 + iB;
            case 12:
                iB = g0.a(((Integer) obj).intValue());
                return iA2 + iB;
            case 13:
                iB = obj instanceof f06 ? g0.b(((f06) obj).zza()) : g0.b(((Integer) obj).intValue());
                return iA2 + iB;
            case 14:
                ((Integer) obj).intValue();
                return iA2 + iB;
            case 15:
                ((Long) obj).longValue();
                iB = 8;
                return iA2 + iB;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iB = g0.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iA2 + iB;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iB = g0.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iA2 + iB;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static o0 d() {
        return d;
    }

    private static Object l(Object obj) {
        if (obj instanceof b36) {
            return ((b36) obj).S();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private final void m(Map.Entry entry) {
        jz5 jz5Var = (jz5) entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof d16;
        jz5Var.G();
        if (jz5Var.F() != zzhg.MESSAGE) {
            if (z) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.f10831a.put(jz5Var, l(value));
            return;
        }
        Object objE = e(jz5Var);
        if (objE == null) {
            this.f10831a.put(jz5Var, l(value));
            if (z) {
                this.f10833c = true;
                return;
            }
            return;
        }
        if (z) {
            throw null;
        }
        this.f10831a.put(jz5Var, objE instanceof b36 ? jz5Var.K((b36) objE, (b36) value) : jz5Var.H(((p26) objE).g(), (p26) value).U());
    }

    private static boolean n(Map.Entry entry) {
        jz5 jz5Var = (jz5) entry.getKey();
        if (jz5Var.F() != zzhg.MESSAGE) {
            return true;
        }
        jz5Var.G();
        Object value = entry.getValue();
        if (value instanceof s26) {
            return ((s26) value).e();
        }
        if (value instanceof d16) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int o(Map.Entry entry) {
        int i;
        int iA;
        int iA2;
        jz5 jz5Var = (jz5) entry.getKey();
        Object value = entry.getValue();
        if (jz5Var.F() != zzhg.MESSAGE) {
            return a(jz5Var, value);
        }
        jz5Var.G();
        jz5Var.E();
        if (value instanceof d16) {
            int iZza = ((jz5) entry.getKey()).zza();
            int iA3 = g0.a(8);
            i = iA3 + iA3;
            iA = g0.a(16) + g0.a(iZza);
            int iA4 = g0.a(24);
            int iA5 = ((d16) value).a();
            iA2 = iA4 + g0.a(iA5) + iA5;
        } else {
            int iZza2 = ((jz5) entry.getKey()).zza();
            int iA6 = g0.a(8);
            i = iA6 + iA6;
            iA = g0.a(16) + g0.a(iZza2);
            iA2 = g0.a(24) + g0.A((p26) value);
        }
        return i + iA + iA2;
    }

    public final int b() {
        int iC = this.f10831a.c();
        int iO = 0;
        for (int i = 0; i < iC; i++) {
            iO += o(this.f10831a.g(i));
        }
        Iterator it = this.f10831a.d().iterator();
        while (it.hasNext()) {
            iO += o((Map.Entry) it.next());
        }
        return iO;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final o0 clone() {
        o0 o0Var = new o0();
        int iC = this.f10831a.c();
        for (int i = 0; i < iC; i++) {
            Map.Entry entryG = this.f10831a.g(i);
            o0Var.i((jz5) ((e2) entryG).a(), entryG.getValue());
        }
        for (Map.Entry entry : this.f10831a.d()) {
            o0Var.i((jz5) entry.getKey(), entry.getValue());
        }
        o0Var.f10833c = this.f10833c;
        return o0Var;
    }

    public final Object e(jz5 jz5Var) {
        Object obj = this.f10831a.get(jz5Var);
        if (!(obj instanceof d16)) {
            return obj;
        }
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o0) {
            return this.f10831a.equals(((o0) obj).f10831a);
        }
        return false;
    }

    public final Iterator f() {
        return this.f10831a.isEmpty() ? Collections.emptyIterator() : this.f10833c ? new b1(this.f10831a.entrySet().iterator()) : this.f10831a.entrySet().iterator();
    }

    public final void g() {
        if (this.f10832b) {
            return;
        }
        int iC = this.f10831a.c();
        for (int i = 0; i < iC; i++) {
            Map.Entry entryG = this.f10831a.g(i);
            if (entryG.getValue() instanceof x0) {
                ((x0) entryG.getValue()).x();
            }
        }
        this.f10831a.a();
        this.f10832b = true;
    }

    public final void h(o0 o0Var) {
        int iC = o0Var.f10831a.c();
        for (int i = 0; i < iC; i++) {
            m(o0Var.f10831a.g(i));
        }
        Iterator it = o0Var.f10831a.d().iterator();
        while (it.hasNext()) {
            m((Map.Entry) it.next());
        }
    }

    public final int hashCode() {
        return this.f10831a.hashCode();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        if ((r7 instanceof defpackage.f06) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        if ((r7 instanceof byte[]) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0049, code lost:
    
        if (r0 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
    
        if ((r7 instanceof defpackage.d16) == false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(defpackage.jz5 r6, java.lang.Object r7) {
        /*
            r5 = this;
            r6.G()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhf r0 = r6.D()
            byte[] r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.z0.f10889b
            r7.getClass()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhf r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhf.zza
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhg r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhg.INT
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhg r0 = r0.zza()
            int r0 = r0.ordinal()
            r1 = 1
            switch(r0) {
                case 0: goto L47;
                case 1: goto L44;
                case 2: goto L41;
                case 3: goto L3e;
                case 4: goto L3b;
                case 5: goto L38;
                case 6: goto L2f;
                case 7: goto L26;
                case 8: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L57
        L1d:
            boolean r0 = r7 instanceof defpackage.p26
            if (r0 != 0) goto L4b
            boolean r0 = r7 instanceof defpackage.d16
            if (r0 == 0) goto L57
            goto L4b
        L26:
            boolean r0 = r7 instanceof java.lang.Integer
            if (r0 != 0) goto L4b
            boolean r0 = r7 instanceof defpackage.f06
            if (r0 == 0) goto L57
            goto L4b
        L2f:
            boolean r0 = r7 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf
            if (r0 != 0) goto L4b
            boolean r0 = r7 instanceof byte[]
            if (r0 == 0) goto L57
            goto L4b
        L38:
            boolean r0 = r7 instanceof java.lang.String
            goto L49
        L3b:
            boolean r0 = r7 instanceof java.lang.Boolean
            goto L49
        L3e:
            boolean r0 = r7 instanceof java.lang.Double
            goto L49
        L41:
            boolean r0 = r7 instanceof java.lang.Float
            goto L49
        L44:
            boolean r0 = r7 instanceof java.lang.Long
            goto L49
        L47:
            boolean r0 = r7 instanceof java.lang.Integer
        L49:
            if (r0 == 0) goto L57
        L4b:
            boolean r0 = r7 instanceof defpackage.d16
            if (r0 == 0) goto L51
            r5.f10833c = r1
        L51:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.h2 r0 = r5.f10831a
            r0.put(r6, r7)
            return
        L57:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r2 = 3
            java.lang.Object[] r2 = new java.lang.Object[r2]
            int r3 = r6.zza()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = 0
            r2[r4] = r3
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhf r6 = r6.D()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhg r6 = r6.zza()
            r2[r1] = r6
            java.lang.Class r6 = r7.getClass()
            java.lang.String r6 = r6.getName()
            r7 = 2
            r2[r7] = r6
            java.lang.String r6 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r6 = java.lang.String.format(r6, r2)
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.o0.i(jz5, java.lang.Object):void");
    }

    public final boolean j() {
        return this.f10832b;
    }

    public final boolean k() {
        int iC = this.f10831a.c();
        for (int i = 0; i < iC; i++) {
            if (!n(this.f10831a.g(i))) {
                return false;
            }
        }
        Iterator it = this.f10831a.d().iterator();
        while (it.hasNext()) {
            if (!n((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private o0(boolean z) {
        g();
        g();
    }
}
