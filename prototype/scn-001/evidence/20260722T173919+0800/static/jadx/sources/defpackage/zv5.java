package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.t;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zv5 extends x0 implements s26 {
    private static final zv5 zzb;
    private byte zzA = 2;
    private int zzd;
    private int zze;
    private zzdf zzf;
    private String zzg;
    private rq5 zzh;
    private int zzi;
    private fm6 zzj;
    private fu6 zzk;
    private t zzl;
    private gr5 zzm;
    private js5 zzn;
    private wr5 zzo;
    private by6 zzp;
    private oj6 zzq;
    private to6 zzr;
    private ta6 zzs;
    private r06 zzt;
    private n06 zzu;
    private String zzv;
    private r06 zzw;
    private boolean zzx;
    private double zzy;
    private zzdf zzz;

    static {
        zv5 zv5Var = new zv5();
        zzb = zv5Var;
        x0.z(zv5.class, zv5Var);
    }

    private zv5() {
        zzdf zzdfVar = zzdf.zzb;
        this.zzf = zzdfVar;
        this.zzg = "";
        this.zzt = x0.t();
        this.zzu = x0.s();
        this.zzv = "";
        this.zzw = x0.t();
        this.zzx = true;
        this.zzz = zzdfVar;
    }

    static /* synthetic */ void Y(zv5 zv5Var, int i, ar5 ar5Var) {
        ar5Var.getClass();
        r06 r06Var = zv5Var.zzt;
        if (!r06Var.S()) {
            zv5Var.zzt = x0.u(r06Var);
        }
        zv5Var.zzt.set(i, ar5Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzA);
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u0016\u0000\u0001\u0001\u0017\u0016\u0000\u0003\u000b\u0001ᴌ\u0000\u0002ᔊ\u0001\u0003ᔈ\u0002\u0004ᴌ\u0004\u0005ᐉ\u0005\u0006ဉ\u0006\u0007ဉ\u0007\bᐉ\b\tᐉ\t\nᐉ\n\u000bЛ\fဈ\u000f\rЛ\u000eည\u0012\u000fᐉ\u000b\u0010ဉ\f\u0011ဉ\r\u0012\u0016\u0013ဉ\u000e\u0014ဇ\u0010\u0015က\u0011\u0017ဉ\u0003", new Object[]{"zzd", "zze", by5.f2313a, "zzf", "zzg", "zzi", o16.f24706a, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzt", ar5.class, "zzv", "zzw", ar5.class, "zzz", "zzp", "zzq", "zzr", "zzu", "zzs", "zzx", "zzy", "zzh"});
        }
        if (i2 == 3) {
            return new zv5();
        }
        op5 op5Var = null;
        if (i2 == 4) {
            return new mt5(op5Var);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzA = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int G() {
        int iA = b46.a(this.zzi);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final int H() {
        return this.zzt.size();
    }

    public final t I() {
        t tVar = this.zzl;
        return tVar == null ? t.H() : tVar;
    }

    public final oj6 K() {
        oj6 oj6Var = this.zzq;
        return oj6Var == null ? oj6.J() : oj6Var;
    }

    public final fm6 L() {
        fm6 fm6Var = this.zzj;
        return fm6Var == null ? fm6.I() : fm6Var;
    }

    public final to6 M() {
        to6 to6Var = this.zzr;
        return to6Var == null ? to6.H() : to6Var;
    }

    public final fu6 N() {
        fu6 fu6Var = this.zzk;
        return fu6Var == null ? fu6.H() : fu6Var;
    }

    public final by6 O() {
        by6 by6Var = this.zzp;
        return by6Var == null ? by6.J() : by6Var;
    }

    public final gr5 P() {
        gr5 gr5Var = this.zzm;
        return gr5Var == null ? gr5.H() : gr5Var;
    }

    public final wr5 Q() {
        wr5 wr5Var = this.zzo;
        return wr5Var == null ? wr5.H() : wr5Var;
    }

    public final js5 R() {
        js5 js5Var = this.zzn;
        return js5Var == null ? js5.H() : js5Var;
    }

    public final zzdf T() {
        return this.zzf;
    }

    public final String W() {
        return this.zzg;
    }

    public final List X() {
        return this.zzt;
    }

    public final boolean Z() {
        return (this.zzd & 4096) != 0;
    }

    public final boolean a0() {
        return (this.zzd & 32) != 0;
    }

    public final boolean b0() {
        return (this.zzd & 8192) != 0;
    }

    public final boolean c0() {
        return (this.zzd & 64) != 0;
    }

    public final boolean d0() {
        return (this.zzd & 2048) != 0;
    }

    public final boolean e0() {
        return (this.zzd & 128) != 0;
    }

    public final boolean f0() {
        return (this.zzd & 256) != 0;
    }

    public final boolean g0() {
        return (this.zzd & 1024) != 0;
    }

    public final boolean h0() {
        return (this.zzd & 512) != 0;
    }

    public final int i0() {
        int iA = sz5.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
