package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes4.dex */
public final class oj6 extends x0 implements s26 {
    private static final oj6 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private ff6 zzj;
    private ff6 zzk;

    static {
        oj6 oj6Var = new oj6();
        zzb = oj6Var;
        x0.z(oj6.class, oj6Var);
    }

    private oj6() {
    }

    public static oj6 J() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new oj6();
        }
        op5 op5Var = null;
        if (i2 == 4) {
            return new lh6(op5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final ff6 G() {
        ff6 ff6Var = this.zzk;
        return ff6Var == null ? ff6.N() : ff6Var;
    }

    public final ff6 H() {
        ff6 ff6Var = this.zzj;
        return ff6Var == null ? ff6.N() : ff6Var;
    }

    public final String K() {
        return this.zzf;
    }

    public final String L() {
        return this.zzg;
    }

    public final String M() {
        return this.zzh;
    }

    public final String N() {
        return this.zzi;
    }

    public final String O() {
        return this.zze;
    }
}
