package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.jz5;
import defpackage.p26;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class q1 implements a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p26 f10841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k2 f10842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10843c;
    private final l0 d;

    private q1(k2 k2Var, l0 l0Var, p26 p26Var) {
        this.f10842b = k2Var;
        this.f10843c = p26Var instanceof u0;
        this.d = l0Var;
        this.f10841a = p26Var;
    }

    static q1 a(k2 k2Var, l0 l0Var, p26 p26Var) {
        return new q1(k2Var, l0Var, p26Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    public final Object F() {
        p26 p26Var = this.f10841a;
        return p26Var instanceof x0 ? ((x0) p26Var).o() : p26Var.c().V();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    public final void G(Object obj) {
        this.f10842b.a(obj);
        this.d.a(obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    public final void H(Object obj, x2 x2Var) throws IOException {
        Iterator itF = ((u0) obj).zzb.f();
        while (itF.hasNext()) {
            Map.Entry entry = (Map.Entry) itF.next();
            jz5 jz5Var = (jz5) entry.getKey();
            if (jz5Var.F() != zzhg.MESSAGE) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            jz5Var.G();
            jz5Var.E();
            if (entry instanceof a1) {
                x2Var.F(jz5Var.zza(), ((a1) entry).a().b());
            } else {
                x2Var.F(jz5Var.zza(), entry.getValue());
            }
        }
        ((x0) obj).zzc.k(x2Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    public final int I(Object obj) {
        int iHashCode = ((x0) obj).zzc.hashCode();
        return this.f10843c ? (iHashCode * 53) + ((u0) obj).zzb.f10831a.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    public final int J(Object obj) {
        int iB = ((x0) obj).zzc.b();
        return this.f10843c ? iB + ((u0) obj).zzb.b() : iB;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    public final void K(Object obj, Object obj2) {
        c2.u(this.f10842b, obj, obj2);
        if (this.f10843c) {
            c2.t(this.d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    public final boolean L(Object obj, Object obj2) {
        if (!((x0) obj).zzc.equals(((x0) obj2).zzc)) {
            return false;
        }
        if (this.f10843c) {
            return ((u0) obj).zzb.equals(((u0) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b5 A[EDGE_INSN: B:57:0x00b5->B:33:0x00b5 BREAK  A[LOOP:1: B:18:0x0062->B:60:0x0062], SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M(java.lang.Object r11, byte[] r12, int r13, int r14, com.google.android.gms.internal.mlkit_vision_barcode_bundled.x r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.q1.M(java.lang.Object, byte[], int, int, com.google.android.gms.internal.mlkit_vision_barcode_bundled.x):void");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    public final boolean N(Object obj) {
        return ((u0) obj).zzb.k();
    }
}
