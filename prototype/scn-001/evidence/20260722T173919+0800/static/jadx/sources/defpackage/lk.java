package defpackage;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.k0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class lk extends x0<lk, l66> implements s26 {
    private static final lk zzb;
    private int zzd;
    private int zzf;
    private byte zzi = 2;
    private r06 zze = x0.t();
    private String zzg = "";
    private zzdf zzh = zzdf.zzb;

    static {
        lk lkVar = new lk();
        zzb = lkVar;
        x0.z(lk.class, lkVar);
    }

    private lk() {
    }

    public static lk H(byte[] bArr, k0 k0Var) throws zzer {
        return (lk) x0.p(zzb, bArr, k0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    @NonNull
    protected final Object F(int i, @NonNull Object obj, @NonNull Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0002\u0001Л\u0002ᴌ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzd", "zze", zv5.class, "zzf", lr5.f24005a, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new lk();
        }
        op5 op5Var = null;
        if (i2 == 4) {
            return new l66(op5Var);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzi = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    @NonNull
    public final List I() {
        return this.zze;
    }
}
