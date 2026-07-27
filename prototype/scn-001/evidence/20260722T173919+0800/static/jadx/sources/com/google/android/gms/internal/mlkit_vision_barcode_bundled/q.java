package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends x0 implements s26 {
    private static final q zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";

    static {
        q qVar = new q();
        zzb = qVar;
        x0.z(q.class, qVar);
    }

    private q() {
    }

    public static q H() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new q();
        }
        l lVar = null;
        if (i2 == 4) {
            return new p(lVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String I() {
        return this.zzh;
    }

    public final String J() {
        return this.zze;
    }

    public final String K() {
        return this.zzj;
    }

    public final String L() {
        return this.zzi;
    }

    public final String M() {
        return this.zzg;
    }

    public final String N() {
        return this.zzf;
    }

    public final String O() {
        return this.zzk;
    }
}
