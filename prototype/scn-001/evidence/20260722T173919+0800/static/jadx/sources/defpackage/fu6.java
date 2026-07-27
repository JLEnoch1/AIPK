package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes4.dex */
public final class fu6 extends x0 implements s26 {
    private static final fu6 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        fu6 fu6Var = new fu6();
        zzb = fu6Var;
        x0.z(fu6.class, fu6Var);
    }

    private fu6() {
    }

    public static fu6 H() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"zzd", "zze", yr6.f28492a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new fu6();
        }
        op5 op5Var = null;
        if (i2 == 4) {
            return new bq6(op5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String I() {
        return this.zzf;
    }

    public final String J() {
        return this.zzh;
    }

    public final String K() {
        return this.zzg;
    }

    public final int L() {
        int iA = et6.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
