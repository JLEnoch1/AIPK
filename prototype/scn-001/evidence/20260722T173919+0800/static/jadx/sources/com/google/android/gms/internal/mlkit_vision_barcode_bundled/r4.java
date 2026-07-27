package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.r06;
import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class r4 extends x0 implements s26 {
    private static final r4 zzb;
    private int zzd;
    private int zzg;
    private x5 zzh;
    private t5 zzi;
    private n5 zzj;
    private int zzk;
    private byte zzm = 2;
    private int zze = 17;
    private r06 zzf = x0.t();
    private r06 zzl = x0.t();

    static {
        r4 r4Var = new r4();
        zzb = r4Var;
        x0.z(r4.class, r4Var);
    }

    private r4() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\b\u0000\u0001\u0001\u000f\b\u0000\u0002\u0004\u0001᠌\u0000\u0003Л\u0004င\u0001\u0005ᐉ\u0002\u0006ᐉ\u0003\u0007င\u0005\b\u001b\u000fᐉ\u0004", new Object[]{"zzd", "zze", q3.f10845a, "zzf", h.class, "zzg", "zzh", "zzi", "zzk", "zzl", k.class, "zzj"});
        }
        if (i2 == 3) {
            return new r4();
        }
        y1 y1Var = null;
        if (i2 == 4) {
            return new s2(y1Var);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzm = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
