package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.n06;
import defpackage.r06;
import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class z3 extends x0 implements s26 {
    private static final z3 zzb;
    private int zzd;
    private int zze;
    private r3 zzh;
    private int zzj;
    private int zzk;
    private int zzn;
    private r06 zzf = x0.t();
    private int zzg = -1;
    private String zzi = "";
    private n06 zzl = x0.s();
    private String zzm = "";

    static {
        z3 z3Var = new z3();
        zzb = z3Var;
        x0.z(z3.class, z3Var);
    }

    private z3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003င\u0001\u0004ဉ\u0002\u0005ဈ\u0003\u0006᠌\u0004\u0007᠌\u0005\b'\tဈ\u0006\n᠌\u0007", new Object[]{"zzd", "zze", u3.f10859a, "zzf", t3.class, "zzg", "zzh", "zzi", "zzj", w3.f10875a, "zzk", x3.f10880a, "zzl", "zzm", "zzn", y3.f10885a});
        }
        if (i2 == 3) {
            return new z3();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new v3(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
