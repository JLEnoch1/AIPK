package defpackage;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes3.dex */
public final class mk extends x0<mk, wc6> implements s26 {
    private static final mk zzb;
    private int zzd;
    private q86 zze;
    private lq5 zzf;
    private ln6 zzg;

    static {
        mk mkVar = new mk();
        zzb = mkVar;
        x0.z(mk.class, mkVar);
    }

    private mk() {
    }

    public static wc6 G() {
        return (wc6) zzb.k();
    }

    static /* synthetic */ void I(mk mkVar, q86 q86Var) {
        q86Var.getClass();
        mkVar.zze = q86Var;
        mkVar.zzd |= 1;
    }

    static /* synthetic */ void J(mk mkVar, lq5 lq5Var) {
        lq5Var.getClass();
        mkVar.zzf = lq5Var;
        mkVar.zzd |= 2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    @NonNull
    protected final Object F(int i, @NonNull Object obj, @NonNull Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new mk();
        }
        ra6 ra6Var = null;
        if (i2 == 4) {
            return new wc6(ra6Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
