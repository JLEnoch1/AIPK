package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.r06;
import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 extends x0 implements s26 {
    private static final e1 zzb;
    private int zzd;
    private n5 zzi;
    private e1 zzj;
    private a6 zzk;
    private byte zzl = 2;
    private String zze = "";
    private r06 zzf = x0.t();
    private r06 zzg = x0.t();
    private r06 zzh = x0.t();

    static {
        e1 e1Var = new e1();
        zzb = e1Var;
        x0.z(e1.class, e1Var);
        x0.m(n5.I(), e1Var, e1Var, null, 12208774, zzhf.zzk, e1.class);
    }

    private e1() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0007\u0000\u0001\u0002Ǵ\u0007\u0000\u0003\u0004\u0002Л\u0005Л\u0006\u001b\bᐉ\u0001\nဈ\u0000\u000bᐉ\u0002Ǵဉ\u0003", new Object[]{"zzd", "zzf", r4.class, "zzh", r4.class, "zzg", q5.class, "zzi", "zze", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new e1();
        }
        c0 c0Var = null;
        if (i2 == 4) {
            return new q0(c0Var);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzl = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
