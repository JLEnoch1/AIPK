package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.o;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.q;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.t;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class fm6 extends x0 implements s26 {
    private static final fm6 zzb;
    private int zzd;
    private q zze;
    private byte zzm = 2;
    private String zzf = "";
    private String zzg = "";
    private r06 zzh = x0.t();
    private r06 zzi = x0.t();
    private r06 zzj = x0.t();
    private r06 zzk = x0.t();
    private String zzl = "";

    static {
        fm6 fm6Var = new fm6();
        zzb = fm6Var;
        x0.z(fm6.class, fm6Var);
    }

    private fm6() {
    }

    public static fm6 I() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0004\u0001\u0001ဉ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004\u001b\u0005\u001b\u0006\u001a\u0007Л\bဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", t.class, "zzi", fu6.class, "zzj", "zzk", o.class, "zzl"});
        }
        if (i2 == 3) {
            return new fm6();
        }
        op5 op5Var = null;
        if (i2 == 4) {
            return new vk6(op5Var);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzm = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final q G() {
        q qVar = this.zze;
        return qVar == null ? q.H() : qVar;
    }

    public final String J() {
        return this.zzf;
    }

    public final String K() {
        return this.zzg;
    }

    public final List L() {
        return this.zzk;
    }

    public final List M() {
        return this.zzi;
    }

    public final List N() {
        return this.zzh;
    }

    public final List O() {
        return this.zzj;
    }
}
