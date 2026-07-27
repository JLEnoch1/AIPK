package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.r06;
import defpackage.s26;
import defpackage.ww5;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends x0 implements s26 {
    private static final o zzb;
    private int zzd;
    private int zze;
    private e1 zzg;
    private byte zzh = 2;
    private r06 zzf = x0.t();

    static {
        o oVar = new o();
        zzb = oVar;
        x0.z(o.class, oVar);
    }

    private o() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001᠌\u0000\u0002\u001a\u0003ᐉ\u0001", new Object[]{"zzd", "zze", n.f10828a, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new o();
        }
        l lVar = null;
        if (i2 == 4) {
            return new m(lVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final List H() {
        return this.zzf;
    }

    public final int I() {
        int iA = ww5.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
