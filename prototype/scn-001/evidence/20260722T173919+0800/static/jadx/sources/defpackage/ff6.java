package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes4.dex */
public final class ff6 extends x0 implements s26 {
    private static final ff6 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    static {
        ff6 ff6Var = new ff6();
        zzb = ff6Var;
        x0.z(ff6.class, ff6Var);
    }

    private ff6() {
    }

    public static ff6 N() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new ff6();
        }
        op5 op5Var = null;
        if (i2 == 4) {
            return new yc6(op5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int G() {
        return this.zzg;
    }

    public final int H() {
        return this.zzh;
    }

    public final int I() {
        return this.zzi;
    }

    public final int J() {
        return this.zzf;
    }

    public final int K() {
        return this.zzj;
    }

    public final int L() {
        return this.zze;
    }

    public final boolean O() {
        return this.zzk;
    }
}
