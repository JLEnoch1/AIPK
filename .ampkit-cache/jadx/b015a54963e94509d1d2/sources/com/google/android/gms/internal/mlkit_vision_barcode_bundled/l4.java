package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.k06;
import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class l4 extends x0 implements s26 {
    private static final l4 zzb;
    private int zzd;
    private boolean zzf;
    private int zzg;
    private boolean zzj;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zze = -1;
    private zzdf zzh = zzdf.zzb;
    private String zzi = "";
    private boolean zzk = true;
    private boolean zzl = true;

    static {
        l4 l4Var = new l4();
        zzb = l4Var;
        x0.z(l4.class, l4Var);
    }

    private l4() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            k06 k06Var = k4.f10821a;
            return x0.w(zzb, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ည\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\t᠌\b\n᠌\t\u000bဇ\n", new Object[]{"zzd", "zze", "zzf", "zzg", j4.f10818a, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", k06Var, "zzn", k06Var, "zzo"});
        }
        if (i2 == 3) {
            return new l4();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new i4(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
