package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;

/* JADX INFO: loaded from: classes3.dex */
public final class lq5 extends x0 implements s26 {
    private static final lq5 zzb;
    private int zzd;
    private String zze = "";
    private zzdf zzf;
    private String zzg;
    private zzdf zzh;
    private float zzi;
    private float zzj;
    private float zzk;
    private float zzl;
    private int zzm;

    static {
        lq5 lq5Var = new lq5();
        zzb = lq5Var;
        x0.z(lq5.class, lq5Var);
    }

    private lq5() {
        zzdf zzdfVar = zzdf.zzb;
        this.zzf = zzdfVar;
        this.zzg = "";
        this.zzh = zzdfVar;
        this.zzi = 0.25f;
        this.zzj = 0.25f;
        this.zzk = 0.5f;
        this.zzl = 0.85f;
        this.zzm = 1;
    }

    public static eq5 G() {
        return (eq5) zzb.k();
    }

    static /* synthetic */ void I(lq5 lq5Var, zzdf zzdfVar) {
        zzdfVar.getClass();
        lq5Var.zzd |= 2;
        lq5Var.zzf = zzdfVar;
    }

    static /* synthetic */ void J(lq5 lq5Var, zzdf zzdfVar) {
        zzdfVar.getClass();
        lq5Var.zzd |= 8;
        lq5Var.zzh = zzdfVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ည\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ခ\u0006\bခ\u0007\tင\b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new lq5();
        }
        aq5 aq5Var = null;
        if (i2 == 4) {
            return new eq5(aq5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
