package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes3.dex */
public final class gw5 extends x0 implements s26 {
    private static final gw5 zzb;
    private int zzd;
    private m06 zze = x0.q();
    private m06 zzf = x0.q();
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        gw5 gw5Var = new gw5();
        zzb = gw5Var;
        x0.z(gw5.class, gw5Var);
    }

    private gw5() {
    }

    public static it5 G() {
        return (it5) zzb.k();
    }

    static /* synthetic */ void I(gw5 gw5Var, int i) {
        gw5Var.zzd |= 2;
        gw5Var.zzh = i;
    }

    static /* synthetic */ void J(gw5 gw5Var, float f) {
        m06 m06Var = gw5Var.zze;
        if (!m06Var.S()) {
            gw5Var.zze = x0.r(m06Var);
        }
        gw5Var.zze.E(f);
    }

    static /* synthetic */ void K(gw5 gw5Var, float f) {
        m06 m06Var = gw5Var.zzf;
        if (!m06Var.S()) {
            gw5Var.zzf = x0.r(m06Var);
        }
        gw5Var.zzf.E(f);
    }

    static /* synthetic */ void L(gw5 gw5Var, int i) {
        gw5Var.zzd |= 1;
        gw5Var.zzg = i;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0013\u0002\u0013\u0003ဋ\u0000\u0004ဋ\u0001\u0005ဋ\u0002\u0006ဋ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new gw5();
        }
        kp5 kp5Var = null;
        if (i2 == 4) {
            return new it5(kp5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
