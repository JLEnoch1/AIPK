package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.dx5;
import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends x0 implements s26 {
    private static final t zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        t tVar = new t();
        zzb = tVar;
        x0.z(t.class, tVar);
    }

    private t() {
    }

    public static t H() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", s.f10850a, "zzf"});
        }
        if (i2 == 3) {
            return new t();
        }
        l lVar = null;
        if (i2 == 4) {
            return new r(lVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String I() {
        return this.zzf;
    }

    public final int J() {
        int iA = dx5.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
