package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes4.dex */
public final class js5 extends x0 implements s26 {
    private static final js5 zzb;
    private int zzd;
    private int zzf;
    private boolean zzh;
    private byte zzi = 2;
    private String zze = "";
    private String zzg = "";

    static {
        js5 js5Var = new js5();
        zzb = js5Var;
        x0.z(js5.class, js5Var);
    }

    private js5() {
    }

    public static js5 H() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ᔈ\u0000\u0002᠌\u0001\u0003ဈ\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", "zzf", ds5.f20268a, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new js5();
        }
        op5 op5Var = null;
        if (i2 == 4) {
            return new as5(op5Var);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzi = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final String I() {
        return this.zzg;
    }

    public final String J() {
        return this.zze;
    }

    public final int K() {
        int iA = fs5.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
