package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes4.dex */
public final class by6 extends x0 implements s26 {
    private static final by6 zzb;
    private int zzd;
    private double zze;
    private double zzf;
    private byte zzg = 2;

    static {
        by6 by6Var = new by6();
        zzb = by6Var;
        x0.z(by6.class, by6Var);
    }

    private by6() {
    }

    public static by6 J() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔀ\u0000\u0002ᔀ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new by6();
        }
        op5 op5Var = null;
        if (i2 == 4) {
            return new dx6(op5Var);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final double G() {
        return this.zze;
    }

    public final double H() {
        return this.zzf;
    }
}
