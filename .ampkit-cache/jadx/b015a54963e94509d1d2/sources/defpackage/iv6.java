package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.a3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;

/* JADX INFO: loaded from: classes3.dex */
public final class iv6 extends x0 implements s26 {
    private static final iv6 zzb;
    private int zzd;
    private a3 zzf;
    private zzdf zze = zzdf.zzb;
    private int zzg = 1;
    private float zzh = 0.75f;
    private boolean zzi = true;

    static {
        iv6 iv6Var = new iv6();
        zzb = iv6Var;
        x0.z(iv6.class, iv6Var);
    }

    private iv6() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ည\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ခ\u0003\u0005ဇ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new iv6();
        }
        ct6 ct6Var = null;
        if (i2 == 4) {
            return new du6(ct6Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
