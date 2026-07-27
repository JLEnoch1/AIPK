package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes4.dex */
public final class to6 extends x0 implements s26 {
    private static final to6 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";
    private String zzm = "";
    private String zzn = "";
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";

    static {
        to6 to6Var = new to6();
        zzb = to6Var;
        x0.z(to6.class, to6Var);
    }

    private to6() {
    }

    public static to6 H() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဈ\u0007\tဈ\b\nဈ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr"});
        }
        if (i2 == 3) {
            return new to6();
        }
        op5 op5Var = null;
        if (i2 == 4) {
            return new nn6(op5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String I() {
        return this.zzk;
    }

    public final String J() {
        return this.zzl;
    }

    public final String K() {
        return this.zzj;
    }

    public final String L() {
        return this.zzm;
    }

    public final String M() {
        return this.zzq;
    }

    public final String N() {
        return this.zze;
    }

    public final String O() {
        return this.zzp;
    }

    public final String P() {
        return this.zzf;
    }

    public final String Q() {
        return this.zzi;
    }

    public final String R() {
        return this.zzo;
    }

    public final String T() {
        return this.zzr;
    }

    public final String W() {
        return this.zzh;
    }

    public final String X() {
        return this.zzn;
    }

    public final String Y() {
        return this.zzg;
    }
}
