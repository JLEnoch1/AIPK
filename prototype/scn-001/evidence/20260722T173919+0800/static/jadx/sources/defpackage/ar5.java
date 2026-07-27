package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes4.dex */
public final class ar5 extends x0 implements s26 {
    private static final ar5 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg = 2;

    static {
        ar5 ar5Var = new ar5();
        zzb = ar5Var;
        x0.z(ar5.class, ar5Var);
    }

    private ar5() {
    }

    public static wq5 I() {
        return (wq5) zzb.k();
    }

    static /* synthetic */ void K(ar5 ar5Var, int i) {
        ar5Var.zzd |= 1;
        ar5Var.zze = i;
    }

    static /* synthetic */ void L(ar5 ar5Var, int i) {
        ar5Var.zzd |= 2;
        ar5Var.zzf = i;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new ar5();
        }
        op5 op5Var = null;
        if (i2 == 4) {
            return new wq5(op5Var);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int G() {
        return this.zze;
    }

    public final int H() {
        return this.zzf;
    }
}
