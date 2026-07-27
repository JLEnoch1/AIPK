package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.n06;
import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends x0 implements s26 {
    private static final h zzb;
    private int zzd;
    private a6 zzj;
    private n5 zzk;
    private byte zzl = 2;
    private String zze = "";
    private String zzf = "";
    private n06 zzg = x0.s();
    private String zzh = "";
    private String zzi = "";

    static {
        h hVar = new h();
        zzb = hVar;
        x0.z(h.class, hVar);
        x0.m(n5.I(), hVar, hVar, null, 308676116, zzhf.zzk, h.class);
    }

    private h() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0007\u0000\u0001\u0001Ǵ\u0007\u0000\u0001\u0002\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ࠞ\u0005ဈ\u0002\u0006ဈ\u0003\u000fᐉ\u0005Ǵဉ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", g.f10796a, "zzh", "zzi", "zzk", "zzj"});
        }
        if (i2 == 3) {
            return new h();
        }
        e eVar = null;
        if (i2 == 4) {
            return new f(eVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzl = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
