package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class b5 extends x0 implements s26 {
    private static final b5 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private int zzh;
    private int zzi;
    private c4 zzj;
    private boolean zzk;
    private int zzl;
    private boolean zzm;
    private boolean zzn;
    private boolean zzo;
    private long zzp;

    static {
        b5 b5Var = new b5();
        zzb = b5Var;
        x0.z(b5.class, b5Var);
    }

    private b5() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004᠌\u0003\u0005င\u0004\u0006ဉ\u0005\u0007ဇ\u0006\b᠌\u0007\tဇ\b\nဇ\t\u000bဇ\n\fဂ\u000b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", c5.f10783a, "zzi", "zzj", "zzk", "zzl", d5.f10787a, "zzm", "zzn", "zzo", "zzp"});
        }
        if (i2 == 3) {
            return new b5();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new a5(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
