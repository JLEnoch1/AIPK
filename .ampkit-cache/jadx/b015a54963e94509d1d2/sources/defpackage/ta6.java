package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes4.dex */
public final class ta6 extends x0 implements s26 {
    private static final ta6 zzb;
    private int zzd;
    private String zze = "";
    private r06 zzf = x0.t();

    static {
        ta6 ta6Var = new ta6();
        zzb = ta6Var;
        x0.z(ta6.class, ta6Var);
    }

    private ta6() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzd", "zze", "zzf", qw6.class});
        }
        if (i2 == 3) {
            return new ta6();
        }
        op5 op5Var = null;
        if (i2 == 4) {
            return new s86(op5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
